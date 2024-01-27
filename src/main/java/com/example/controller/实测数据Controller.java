package com.example.controller;



import com.example.domain.ResponseResult;
import com.example.domain.entity.实测数据;
import com.example.service.实测数据Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * (实测数据)表控制层
 *
 * @author WANGKANG
 * @since 2024-01-27 14:33:20
 */
@RestController
@RequestMapping("shiceshuju")
public class 实测数据Controller {
    @Autowired
    private 实测数据Service 实测数据Service;
        @GetMapping
    public ResponseResult getAllData() {
        List<实测数据> list = 实测数据Service.list();
        return ResponseResult.okResult(list);
    }
}

