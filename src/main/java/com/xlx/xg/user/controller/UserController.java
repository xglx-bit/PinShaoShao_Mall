package com.xlx.xg.user.controller;

import com.xlx.xg.common.result.CommonResult;
import com.xlx.xg.user.dto.UserLoginDTO;
import com.xlx.xg.user.dto.UserRegisterDTO;
import com.xlx.xg.user.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService ){
        this.userService = userService;
    }

    /**
     * User register
     * @param userRegisterDTO user upload data
     * @return result
     */
    @PostMapping("/register")
    public CommonResult<Void> register(@Valid @RequestBody UserRegisterDTO userRegisterDTO ){
        userService.register(userRegisterDTO);
        return CommonResult.success();
    }

    @PostMapping("/login")
    public CommonResult<?> login(@Valid @RequestBody UserLoginDTO userLoginDTO){
        String token = userService.login(userLoginDTO);
        return CommonResult.success("Login successfully.",token);
    }

    @GetMapping("/WAN")
    public CommonResult<?> login(){
        return CommonResult.success("successful");
    }
}
