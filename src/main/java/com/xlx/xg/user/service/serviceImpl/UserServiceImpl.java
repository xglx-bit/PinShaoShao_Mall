package com.xlx.xg.user.service.serviceImpl;

import com.xlx.xg.config.securityConfig.Exception.BusinessException;
import com.xlx.xg.config.securityConfig.JWT.JwtTokenProvider;
import com.xlx.xg.user.dto.UserLoginDTO;
import com.xlx.xg.user.dto.UserRegisterDTO;
import com.xlx.xg.user.entity.UserEntity;
import com.xlx.xg.user.mapper.UserMapper;
import com.xlx.xg.user.service.UserService;
import com.xlx.xg.utils.passwordEncoder.PasswordUtils;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;
    private final JwtTokenProvider jwtTokenProvider;
    private final StringRedisTemplate redisTemplate;

    public UserServiceImpl(UserMapper userMapper, JwtTokenProvider jwtTokenProvider, StringRedisTemplate redisTemplate) {
        this.userMapper = userMapper;
        this.jwtTokenProvider = jwtTokenProvider;
        this.redisTemplate = redisTemplate;
    }

    //    register
    @Override
    public void register(UserRegisterDTO userRegisterDTO) {
        if (userRegisterDTO.getEmail() == null || userRegisterDTO.getPassword() == null) {
            throw new BusinessException(4000, "Email or Password cannot be empty!");
        }

        UserEntity existingUser = userMapper.findByEmail(userRegisterDTO.getEmail());
        if (existingUser != null) {
            throw new BusinessException(4001, "The account already registered, please login in.");
        }

        String userName = generateRandomUserName(userRegisterDTO.getUserName());




//        encode rawPassword
        String hashedPassword = PasswordUtils.encrypt(userRegisterDTO.getPassword());

//        write in database
        UserEntity user = new UserEntity();
        user.setUserName(userName);
        user.setEmail(userRegisterDTO.getEmail());
        user.setPassword(hashedPassword);
        user.setUserUuid(UUID.randomUUID().toString().replace("-", ""));

        userMapper.register(user);

    }

    public static String generateRandomUserName(String rawUsrName) {
        Random random = new Random();
        int number = 100000 + random.nextInt(900000);
        return rawUsrName + number;
    }

    // login
    @Override
    public String login(UserLoginDTO userLoginDTO) {

        if (userLoginDTO.getEmail() == null || userLoginDTO.getPassword() == null) {
            throw new BusinessException(4000, "Email or Password cannot be empty!");
        }

        UserEntity user = userMapper.findByEmail(userLoginDTO.getEmail());

        if (user == null) {
            throw new BusinessException(4001, "Account or Password error,Please check your account and password.");
        }


        String rawPassword = userLoginDTO.getPassword().trim();
        if (!PasswordUtils.matches(rawPassword, user.getPassword())) {
            throw new BusinessException(4001, "Account or Password error,Please check your account and password.");
        }

//        generate jwt token
        String token = jwtTokenProvider.generateToken(user.getUserUuid(), user.getEmail());

//      write in redis to manger user token
        String redisKey = "auth:token:" + token;
        redisTemplate.opsForValue().set(redisKey,token,jwtTokenProvider.getExpiration().toMillis(),TimeUnit.MILLISECONDS);

        return token;
    }
}
