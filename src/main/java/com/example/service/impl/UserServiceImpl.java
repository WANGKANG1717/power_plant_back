package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.domain.ResponseResult;
import com.example.domain.dto.UserLoginDto;
import com.example.domain.vo.UserVo;
import com.example.enums.AppHttpCodeEnum;
import com.example.utils.BeanCopyUtils;
import com.example.utils.TokenUtil;
import org.springframework.stereotype.Service;
import com.example.domain.entity.User;
import com.example.mapper.UserMapper;
import com.example.service.UserService;
import org.springframework.util.StringUtils;

import java.util.HashMap;

/**
 * (User)表服务实现类
 *
 * @author WANGKANG
 * @since 2024-02-11 09:33:08
 */

@Service("userService")
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
    @Override
    public ResponseResult login(UserLoginDto userLoginDto) {
        // System.out.println(userLoginDto);
        User userLogin = BeanCopyUtils.copyBean(userLoginDto,User.class);
        if(!StringUtils.hasText(userLogin.getUsername())) {
            return ResponseResult.errorResult(AppHttpCodeEnum.USERNAME_NOT_NULL);
        }
        if(!StringUtils.hasText(userLogin.getPassword())) {
            return ResponseResult.errorResult(AppHttpCodeEnum.PASSWORD_NOT_NULL);
        }
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUsername, userLogin.getUsername());
        User user = getBaseMapper().selectOne(queryWrapper);
        if(user.getPassword().equals(userLogin.getPassword())) {
            String token = TokenUtil.genAccessToken(user.getId().toString());
            System.out.println("token:" + token);
            HashMap<String, Object> map = new HashMap();
            map.put("token", token);
            UserVo userVo = BeanCopyUtils.copyBean(user, UserVo.class);
            map.put("user", userVo);
            return ResponseResult.okResult(map);
        }
        else {
            return ResponseResult.errorResult(AppHttpCodeEnum.LOGIN_ERROR);
        }
    }
}
