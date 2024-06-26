package com.example.controller;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.domain.ResponseResult;
import com.example.domain.dto.History;
import com.example.domain.entity.分层压降参数;
import com.example.domain.entity.分层温度参数;
import com.example.service.分层压降参数Service;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

/**
 * (分层压降参数)表控制层
 *
 * @author WANGKANG
 * @since 2024-01-27 14:38:04
 */
@RestController
@RequestMapping("fencengyajiangcanshu")
public class 分层压降参数Controller {
    @Autowired
    private 分层压降参数Service 分层压降参数Service;

    @GetMapping
    public ResponseResult getData() {
        LambdaQueryWrapper<分层压降参数> wrapper = new LambdaQueryWrapper<分层压降参数>().orderByDesc(分层压降参数::getId).last("LIMIT 1");
        BaseMapper<分层压降参数> baseMapper = 分层压降参数Service.getBaseMapper();
        分层压降参数 data = baseMapper.selectOne(wrapper);
        return ResponseResult.okResult(data);
    }

    @PostMapping("/history")
    public ResponseResult getHistoryData(@RequestBody History history) {
        LambdaQueryWrapper<分层压降参数> wrapper = new LambdaQueryWrapper<分层压降参数>().between(分层压降参数::get时间, history.getStartTime(), history.getEndTime());
        BaseMapper<分层压降参数> baseMapper = 分层压降参数Service.getBaseMapper();
        List<分层压降参数> list = baseMapper.selectList(wrapper);

        return ResponseResult.okResult(list);
    }
}

