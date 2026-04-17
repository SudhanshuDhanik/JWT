package com.jwt.demo.dto;

import lombok.Data;

@Data
public class LoginRequestDto {

    private String userName;
    private String password;
}
