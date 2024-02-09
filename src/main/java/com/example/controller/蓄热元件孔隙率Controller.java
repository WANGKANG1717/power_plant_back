package com.example.controller;



import com.example.service.蓄热元件孔隙率Service;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * (蓄热元件孔隙率)表控制层
 *
 * @author WANGKANG
 * @since 2024-02-09 11:00:34
 */
@RestController
@RequestMapping("蓄热元件孔隙率")
public class 蓄热元件孔隙率Controller {
    @Autowired
    private 蓄热元件孔隙率Service 蓄热元件孔隙率Service;
}

