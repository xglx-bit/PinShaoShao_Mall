package com.xlx.xg.config.securityConfig.JWT;

import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;

import java.io.IOException;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private static final Logger logger = LoggerFactory.getLogger(JwtAuthenticationFilter.class);

    private static final String AUTH_HEADER = "Authorization";
    private static final String TOKEN_PREFIX = "Bearer ";
    private static final String REDIS_KEY_PREFIX = "auth:token:";

    private final JwtTokenProvider jwtTokenProvider;
    private final StringRedisTemplate redisTemplate;

    public JwtAuthenticationFilter(JwtTokenProvider jwtTokenProvider, StringRedisTemplate redisTemplate) {
        this.jwtTokenProvider = jwtTokenProvider;
        this.redisTemplate = redisTemplate;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        logger.debug("JwtAuthenticationFilter executing for URI: {}", request.getRequestURI());

        // 1. 跳过 OPTIONS 预检请求
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            filterChain.doFilter(request, response);
            return;
        }

        // 2. 从请求头获取 Token
        String token = resolveToken(request);
        if (token == null) {
            filterChain.doFilter(request, response);
            return;
        }

        Claims claims;
        try {
            // 3. 校验并解析 Token
            claims = jwtTokenProvider.parseToken(token);
        } catch (ExpiredJwtException e) {
            logger.warn("Expired JWT token: {}", token);
            sendErrorResponse(response, HttpServletResponse.SC_UNAUTHORIZED, "Token expired");
            return;
        } catch (SignatureException e) {
            logger.warn("Invalid JWT signature: {}", token);
            sendErrorResponse(response, HttpServletResponse.SC_UNAUTHORIZED, "Invalid token signature");
            return;
        } catch (MalformedJwtException e) {
            logger.warn("Malformed JWT token: {}", token);
            sendErrorResponse(response, HttpServletResponse.SC_UNAUTHORIZED, "Malformed token");
            return;
        } catch (Exception e) {
            logger.warn("Invalid JWT token: {}", token, e);
            sendErrorResponse(response, HttpServletResponse.SC_UNAUTHORIZED, "Invalid token");
            return;
        }

        // 4. 校验 Redis 是否存活
        String redisKey = REDIS_KEY_PREFIX + token;
        String currentUserToken = redisTemplate.opsForValue().get(redisKey);
        if (currentUserToken == null) {
            logger.warn("Token not found in Redis (maybe expired/blacklisted): {}", token);
            sendErrorResponse(response, HttpServletResponse.SC_UNAUTHORIZED, "Token revoked or expired");
            return;
        }

        // 5. Token 快过期 -> 续期
        if (isTokenNearingExpiration(claims)) {
            redisTemplate.expire(redisKey, jwtTokenProvider.getExpiration().toMillis(), TimeUnit.MILLISECONDS);
            logger.debug("Token nearing expiration, auto-renewed in Redis for userId: {}", currentUserToken);
        }

        // 6. 构建 Spring Security 的 Authentication
        String userUUID = claims.getSubject();
        UsernamePasswordAuthenticationToken authentication =
                new UsernamePasswordAuthenticationToken(userUUID, null, Collections.emptyList());
        authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

        // 放入上下文，后续 @PreAuthorize 可直接取到
        SecurityContextHolder.getContext().setAuthentication(authentication);

        filterChain.doFilter(request, response);
    }

    /**
     * 提取请求头中的 Token
     */
    private String resolveToken(HttpServletRequest request) {
        String header = request.getHeader(AUTH_HEADER);
        if (header != null && header.startsWith(TOKEN_PREFIX)) {
            return header.substring(TOKEN_PREFIX.length());
        }
        return null;
    }

    /**
     * 判断 Token 是否快过期（5分钟内）
     */
    private boolean isTokenNearingExpiration(Claims claims) {
        long expirationTime = claims.getExpiration().getTime();
        long currentTime = System.currentTimeMillis();
        return expirationTime - currentTime > 0 && expirationTime - currentTime < TimeUnit.MINUTES.toMillis(5);
    }

    /**
     * 返回统一 JSON 错误响应
     */
    private void sendErrorResponse(HttpServletResponse response, int status, String message) throws IOException {
        response.setStatus(status);
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        String jsonResponse = String.format("{\"code\": %d, \"message\": \"%s\"}", status, message);
        response.getWriter().write(jsonResponse);
    }
}
