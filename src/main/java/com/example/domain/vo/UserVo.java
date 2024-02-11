package com.example.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Datetime : 2023/12/5 12:13
 * @Author : WANGKANG
 * @Email : 1686617586@qq.com
 * @File : UserLoginVo.java
 * @Brief :
 * Copyright 2023 WANGKANG, All Rights Reserved.
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserVo {
    private Integer id;
    private String username;
    private String sex;
    private String phone;
    private String address;
    private String updateTime;
    private String createTime;
    private Integer createBy;
    private Integer updateBy;
}
