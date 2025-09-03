package com.xlx.xg.config.securityConfig.JWT;

import io.jsonwebtoken.*;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import java.time.Duration;
import java.util.Date;

@Component
@Data
@ConfigurationProperties(prefix = "jwt")
public class JwtTokenProvider {
    private String secret;

    private Duration expiration;


    //    generate jwt token
    public String generateToken(String uerUUID, String email) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + expiration.toMillis());

        return Jwts.builder()
                .setSubject(uerUUID)
                .claim("email", email)
                .setIssuedAt(now)
                .setExpiration(expiryDate)
                .signWith(SignatureAlgorithm.HS256, secret)
                .compact();

    }


    //    parse token
    public Claims parseToken(String token) throws ExpiredJwtException, UnsupportedJwtException, MalformedJwtException {
        return Jwts.parser()
                .setSigningKey(secret)
                .parseClaimsJws(token)
                .getBody();
    }
}
