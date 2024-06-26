package com.example.controller;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.domain.ResponseResult;
import com.example.domain.dto.History;
import com.example.domain.entity.分层积灰厚度;
import com.example.domain.entity.易沉积区域高度上限;
import com.example.service.易沉积区域高度上限Service;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Collections;
import java.util.List;

/**
 * (易沉积区域高度上限)表控制层
 *
 * @author WANGKANG
 * @since 2024-04-08 11:04:22
 */
@RestController
@RequestMapping("yichenjiquyugaodushangxian")
public class 易沉积区域高度上限Controller {
    @Autowired
    private 易沉积区域高度上限Service 易沉积区域高度上限Service;

    @GetMapping
    public ResponseResult getData() {
        LambdaQueryWrapper<易沉积区域高度上限> wrapper = new LambdaQueryWrapper<易沉积区域高度上限>().orderByDesc(易沉积区域高度上限::getId)
                .last("LIMIT 15");
        BaseMapper<易沉积区域高度上限> baseMapper = 易沉积区域高度上限Service.getBaseMapper();
        List<易沉积区域高度上限> list = baseMapper.selectList(wrapper);
        Collections.reverse(list);

        return ResponseResult.okResult(list);
    }

    @PostMapping("/history")
    public ResponseResult getHistoryData(@RequestBody History history) {
        LambdaQueryWrapper<易沉积区域高度上限> wrapper = new LambdaQueryWrapper<易沉积区域高度上限>().between(易沉积区域高度上限::get时间, history.getStartTime(), history.getEndTime());
        BaseMapper<易沉积区域高度上限> baseMapper = 易沉积区域高度上限Service.getBaseMapper();
        List<易沉积区域高度上限> list = baseMapper.selectList(wrapper);

        return ResponseResult.okResult(list);
    }
}

