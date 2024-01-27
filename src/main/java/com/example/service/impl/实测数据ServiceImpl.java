package com.example.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.domain.entity.实测数据;
import com.example.mapper.实测数据Mapper;
import com.example.service.实测数据Service;
import org.springframework.stereotype.Service;

/**
 * (实测数据)表服务实现类
 *
 * @author WANGKANG
 * @since 2024-01-27 14:33:20
 */

@Service("实测数据Service")
public class 实测数据ServiceImpl extends ServiceImpl<实测数据Mapper, 实测数据> implements 实测数据Service {
}
