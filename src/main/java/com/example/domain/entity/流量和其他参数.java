package com.example.domain.entity;


import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

/**
 * (流量和其他参数)表实体类
 *
 * @author WANGKANG
 * @since 2024-01-27 14:38:05
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("输出_流量和其他参数")
public class 流量和其他参数  {

    @TableId
    private Integer id;


    private String 时间;

    private Double 烟气仓入口流量;

    private Double 一次风仓入口流量;

    private Double 二次风仓入口流量;

    private Double 总体传热系数;

    private Double 换热量;

    private Double 烟气侧效率;

    private Double 空气侧效率;

    private Double 比热比;
}
