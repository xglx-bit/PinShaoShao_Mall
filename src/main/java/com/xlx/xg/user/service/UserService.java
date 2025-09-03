package com.xlx.xg.user.service;


import com.xlx.xg.user.dto.UserLoginDTO;
import com.xlx.xg.user.dto.UserRegisterDTO;
import org.springframework.stereotype.Service;


public interface UserService {
    void register(UserRegisterDTO userRegisterDTO);
    String login(UserLoginDTO userLoginDTO);
}
