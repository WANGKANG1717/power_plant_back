package com.example.controller;



import com.example.service.蓄热元件水力直径Service;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * (蓄热元件水力直径)表控制层
 *
 * @author WANGKANG
 * @since 2024-02-09 11:00:35
 */
@RestController
@RequestMapping("蓄热元件水力直径")
public class 蓄热元件水力直径Controller {
    @Autowired
    private 蓄热元件水力直径Service 蓄热元件水力直径Service;
}

