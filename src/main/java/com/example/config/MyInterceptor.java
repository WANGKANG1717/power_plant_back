package com.example.config;

import com.example.domain.ResponseResult;
import com.example.enums.AppHttpCodeEnum;
import com.example.utils.TokenUtil;
import com.example.utils.WebUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;
import com.alibaba.fastjson2.JSON;

public class MyInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        System.out.println(request.getRequestURL());
        // 获取请求头中的token
        String token = request.getHeader("token");
        // 解析获取userid
        Claims claims = null;
        // 这里可以结合redis使用
        try {
            claims = TokenUtil.parsePayload(token);
        } catch (Exception e) {
            System.out.println(e.toString());
            // token超时  token非法
            // 响应告诉前端需要重新登录
            ResponseResult result = ResponseResult.errorResult(AppHttpCodeEnum.NEED_LOGIN);
            WebUtils.renderString(response, JSON.toJSONString(result));
            return false;
        }
        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) {
        // System.out.println("controller 执行完了");
    }


    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        // System.out.println("我获取到了一个返回的结果："+response);
        // System.out.println("请求结束了");
    }
}
