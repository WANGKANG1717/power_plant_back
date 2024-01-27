package com.example.controller;


import com.example.domain.ResponseResult;
import com.example.domain.entity.分层参数;
import com.example.service.分层参数Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * (分层参数)表控制层
 *
 * @author WANGKANG
 * @since 2024-01-27 14:33:19
 */
@RestController
@RequestMapping("fencengcanshu")
public class 分层参数Controller {
    @Autowired
    private 分层参数Service 分层参数Service;

    @GetMapping
    public ResponseResult getData() {
        List<分层参数> list = 分层参数Service.list();
        return ResponseResult.okResult(list);
    }
}

