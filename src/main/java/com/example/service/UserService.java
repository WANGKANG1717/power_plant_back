package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.domain.ResponseResult;
import com.example.domain.dto.UserLoginDto;
import com.example.domain.entity.User;

/**
 * (User)表服务接口
 *
 * @author WANGKANG
 * @since 2024-02-11 09:33:07
 */
public interface UserService extends IService<User> {
    ResponseResult login(UserLoginDto userLoginDto);
}

