package com.xlx.xg.common.result;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CommonResult<T> {
    private Integer code;
    private String message;
    private T data;

    // ===== Success =====
    public static CommonResult<Void> success() {
        return new CommonResult<>(0, "Operation successful", null);
    }

    public static <E> CommonResult<E> success(E data) {
        return new CommonResult<>(0, "Operation successful", data);
    }

    public static <E> CommonResult<E> success(String message) {
        return new CommonResult<>(0, message, null);
    }

    public static <E> CommonResult<E> success(String message, E data) {
        return new CommonResult<>(0, message, data);
    }

    // ===== Failure =====
    public static <E> CommonResult<E> failed() {
        return new CommonResult<>(500, "Operation failed", null);
    }

    public static <E> CommonResult<E> failed(String message) {
        return new CommonResult<>(500, message, null);
    }

    public static <E> CommonResult<E> failed(Integer code, String message) {
        return new CommonResult<>(code, message, null);
    }
}
