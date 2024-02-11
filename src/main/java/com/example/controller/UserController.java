package com.example.controller;



import com.example.domain.ResponseResult;
import com.example.domain.dto.UserLoginDto;
import com.example.service.UserService;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * (User)表控制层
 *
 * @author WANGKANG
 * @since 2024-02-11 09:33:06
 */
@RestController
@RequestMapping("user")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public ResponseResult login(@RequestBody UserLoginDto userLoginDto) {
        return userService.login(userLoginDto);
    }
}

