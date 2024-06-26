package com.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.domain.ResponseResult;
import com.example.domain.dto.History;
import com.example.domain.entity.分层压降参数;
import com.example.domain.entity.分层温度参数;
import com.example.domain.entity.分层积灰厚度;
import com.example.domain.entity.易沉积区域高度上限;
import com.example.service.分层积灰厚度Service;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Collections;
import java.util.List;

/**
 * (分层积灰厚度)表控制层
 *
 * @author WANGKANG
 * @since 2024-01-27 14:38:05
 */
@RestController
@RequestMapping("fencengjihuihoudu")
public class 分层积灰厚度Controller {
    @Autowired
    private 分层积灰厚度Service 分层积灰厚度Service;

    @GetMapping
    public ResponseResult getData() {
        LambdaQueryWrapper<分层积灰厚度> wrapper = new LambdaQueryWrapper<分层积灰厚度>().orderByDesc(分层积灰厚度::getId)
                .last("LIMIT 15");
        BaseMapper<分层积灰厚度> baseMapper = 分层积灰厚度Service.getBaseMapper();
        List<分层积灰厚度> list = baseMapper.selectList(wrapper);
        Collections.reverse(list);

        return ResponseResult.okResult(list);
    }

    @PostMapping("/history")
    public ResponseResult getHistoryData(@RequestBody History history) {
        LambdaQueryWrapper<分层积灰厚度> wrapper = new LambdaQueryWrapper<分层积灰厚度>().between(分层积灰厚度::get时间, history.getStartTime(), history.getEndTime());
        BaseMapper<分层积灰厚度> baseMapper = 分层积灰厚度Service.getBaseMapper();
        List<分层积灰厚度> list = baseMapper.selectList(wrapper);

        return ResponseResult.okResult(list);
    }
}
