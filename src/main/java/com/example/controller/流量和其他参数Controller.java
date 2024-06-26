package com.example.controller;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.domain.ResponseResult;
import com.example.domain.dto.History;
import com.example.domain.entity.分层压降参数;
import com.example.domain.entity.分层温度参数;
import com.example.domain.entity.流量和其他参数;
import com.example.service.流量和其他参数Service;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

/**
 * (流量和其他参数)表控制层
 *
 * @author WANGKANG
 * @since 2024-01-27 14:38:05
 */
@RestController
@RequestMapping("liuliangheother")
public class 流量和其他参数Controller {
    @Autowired
    private 流量和其他参数Service 流量和其他参数Service;

    @GetMapping
    public ResponseResult getData() {
        LambdaQueryWrapper<流量和其他参数> wrapper = new LambdaQueryWrapper<流量和其他参数>().orderByDesc(流量和其他参数::getId).last("LIMIT 1");
        BaseMapper<流量和其他参数> baseMapper = 流量和其他参数Service.getBaseMapper();
        流量和其他参数 data = baseMapper.selectOne(wrapper);
        return ResponseResult.okResult(data);
    }

    @PostMapping("/history")
    public ResponseResult getHistoryData(@RequestBody History history) {
        LambdaQueryWrapper<流量和其他参数> wrapper = new LambdaQueryWrapper<流量和其他参数>().between(流量和其他参数::get时间, history.getStartTime(), history.getEndTime());
        BaseMapper<流量和其他参数> baseMapper = 流量和其他参数Service.getBaseMapper();
        List<流量和其他参数> list = baseMapper.selectList(wrapper);

        return ResponseResult.okResult(list);
    }
}

