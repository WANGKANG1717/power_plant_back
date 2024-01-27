package com.example.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.domain.entity.计算任务;
import com.example.mapper.计算任务Mapper;
import com.example.service.计算任务Service;
import org.springframework.stereotype.Service;

/**
 * (计算任务)表服务实现类
 *
 * @author WANGKANG
 * @since 2024-01-27 14:33:20
 */

@Service("计算任务Service")
public class 计算任务ServiceImpl extends ServiceImpl<计算任务Mapper, 计算任务> implements 计算任务Service {
}
