package com.xlx.xg.config.securityConfig.Exception;

import com.xlx.xg.common.result.CommonResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(BusinessException.class)
    public CommonResult<?> handleBusiness(BusinessException e){
            logger.warn("Business Exception,code = {},message = {}",e.getCode(),e.getMessage());
            return CommonResult.failed(e.getCode(),e.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public CommonResult<?> handleValidation(MethodArgumentNotValidException e){
        logger.warn("Parameter invalid ,message = {}",e.getMessage());
        String msg = e.getBindingResult().getAllErrors().get(0).getDefaultMessage();
        return CommonResult.failed(4000,msg);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public CommonResult<?> handleProductException(IllegalArgumentException e){
        logger.warn("分类不存在或不可用，请联系管理员！");
        return CommonResult.failed(400,e.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public CommonResult<?> handleOther(Exception e){
        logger.warn("Other error,message = {} ",e.getMessage());
        return CommonResult.failed(5000,"Server error,contact the server admin.");
    }
}
