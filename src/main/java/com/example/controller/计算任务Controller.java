package com.example.controller;


import com.example.domain.ResponseResult;
import com.example.domain.entity.计算任务;
import com.example.service.计算任务Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * (计算任务)表控制层
 *
 * @author WANGKANG
 * @since 2024-01-27 14:33:20
 */
@RestController
@RequestMapping("jisuanrenwu")
public class 计算任务Controller {
    @Autowired
    private 计算任务Service 计算任务Service;

    @GetMapping
    public ResponseResult getAllData() {
        List<计算任务> list = 计算任务Service.list();
        return ResponseResult.okResult(list);
    }
}

