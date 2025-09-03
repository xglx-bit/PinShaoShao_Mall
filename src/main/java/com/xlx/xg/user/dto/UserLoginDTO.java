package com.xlx.xg.user.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserLoginDTO {
    @NotBlank(message = "Account cannot be empty.")
    private String email;

    @NotBlank(message = "Password cannot be empty.")
    private String password;

    private String token;
}
