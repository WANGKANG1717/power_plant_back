package com.example.controller;

import com.example.domain.ResponseResult;
import com.example.domain.entity.分仓参数;
import com.example.service.分仓参数Service;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * (分仓参数)表控制层
 *
 * @author WANGKANG
 * @since 2024-01-27 14:10:16
 */
@RestController
@RequestMapping("/fencangcanshu")
public class 分仓参数Controller {
    @Autowired
    private 分仓参数Service 分仓参数Service;

    @GetMapping
    public ResponseResult getAllData() {
        List<分仓参数> list = 分仓参数Service.list();
        return ResponseResult.okResult(list);
    }
}

