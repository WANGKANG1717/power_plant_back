package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.domain.ResponseResult;
import com.example.domain.entity.程序状态控制;

/**
 * (程序状态控制)表服务接口
 *
 * @author WANGKANG
 * @since 2024-01-27 14:50:30
 */
public interface 程序状态控制Service extends IService<程序状态控制> {
    public ResponseResult updateStatus(Integer status);
}

