package com.example.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Datetime : 2023/12/5 12:13
 * @Author : WANGKANG
 * @Email : 1686617586@qq.com
 * @File : UserLoginDto.java
 * @Brief :
 * Copyright 2023 WANGKANG, All Rights Reserved.
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserLoginDto {
    private String username;
    private String password;
    private String validCode;
}
