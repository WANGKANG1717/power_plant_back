package com.example.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.domain.entity.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * (User)表数据库访问层
 *
 * @author WANGKANG
 * @since 2024-02-11 09:33:08
 */

@Mapper
public interface UserMapper extends BaseMapper<User> {
}
