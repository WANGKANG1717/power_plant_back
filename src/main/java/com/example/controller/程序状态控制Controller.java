package com.example.controller;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.domain.ResponseResult;
import com.example.domain.entity.程序状态控制;
import com.example.service.程序状态控制Service;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * (程序状态控制)表控制层
 *
 * @author WANGKANG
 * @since 2024-01-27 14:50:29
 */
@RestController
@RequestMapping("paramstatus")
public class 程序状态控制Controller {
    @Autowired
    private 程序状态控制Service 程序状态控制Service;

    @GetMapping
    public ResponseResult getStatus() {
        LambdaQueryWrapper<程序状态控制> wrapper = new LambdaQueryWrapper<程序状态控制>().orderByDesc(程序状态控制::getId).last("LIMIT 1");
        BaseMapper<程序状态控制> baseMapper = 程序状态控制Service.getBaseMapper();
        程序状态控制 data = baseMapper.selectOne(wrapper);
        return ResponseResult.okResult(data);
    }

    @PutMapping
    public ResponseResult updateStatus(@RequestParam("status") Integer status) {
        return 程序状态控制Service.updateStatus(status);
    }
}

