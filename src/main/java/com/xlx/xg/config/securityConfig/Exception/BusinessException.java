package com.xlx.xg.config.securityConfig.Exception;

import lombok.Getter;

@Getter
public class BusinessException extends RuntimeException{
    private final int code;
    public BusinessException(int code , String message){
        super(message);
        this.code = code;
    }


}
