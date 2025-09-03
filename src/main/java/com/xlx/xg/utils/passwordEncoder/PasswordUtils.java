package com.xlx.xg.utils.passwordEncoder;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordUtils {
    private static final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public static String  encrypt(String rawPassword){
        return encoder.encode(rawPassword);
    }

    public static boolean matches (String rawPassword , String hashedPassword){
        return encoder.matches(rawPassword,hashedPassword);
    }
}
