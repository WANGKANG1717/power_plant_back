package com.example.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.domain.ResponseResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.domain.entity.程序状态控制;
import com.example.mapper.程序状态控制Mapper;
import com.example.service.程序状态控制Service;

/**
 * (程序状态控制)表服务实现类
 *
 * @author WANGKANG
 * @since 2024-01-27 14:50:30
 */

@Service("程序状态控制Service")
public class 程序状态控制ServiceImpl extends ServiceImpl<程序状态控制Mapper, 程序状态控制> implements 程序状态控制Service {

    @Override
    public ResponseResult updateStatus(Integer status) {
        程序状态控制 data = new 程序状态控制();
        data.setStatus(status);
//        data.setCreateTime(null);
//        data.setCreateTime();
        save(data);
        return ResponseResult.okResult();
    }
}
