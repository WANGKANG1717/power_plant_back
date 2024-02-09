package com.example.controller;



import com.example.service.空预器结构参数Service;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * (空预器结构参数)表控制层
 *
 * @author WANGKANG
 * @since 2024-02-09 11:00:34
 */
@RestController
@RequestMapping("空预器结构参数")
public class 空预器结构参数Controller {
    @Autowired
    private 空预器结构参数Service 空预器结构参数Service;
}

