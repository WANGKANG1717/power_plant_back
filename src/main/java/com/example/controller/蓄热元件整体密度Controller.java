package com.example.controller;



import com.example.service.蓄热元件整体密度Service;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * (蓄热元件整体密度)表控制层
 *
 * @author WANGKANG
 * @since 2024-02-09 11:00:35
 */
@RestController
@RequestMapping("蓄热元件整体密度")
public class 蓄热元件整体密度Controller {
    @Autowired
    private 蓄热元件整体密度Service 蓄热元件整体密度Service;
}

