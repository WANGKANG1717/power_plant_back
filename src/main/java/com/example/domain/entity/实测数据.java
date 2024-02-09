package com.example.domain.entity;


import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

/**
 * (实测数据)表实体类
 *
 * @author WANGKANG
 * @since 2024-02-09 10:56:30
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("输入_实测数据")
public class 实测数据  {

    @TableId
    private Integer id;


    private Double 时间;

    private Double 烟气入口温度;

    private Double 一次风入口温度;

    private Double 二次风入口温度;

    private Double 烟气入口流量;

    private Double 一次风入口流量;

    private Double 二次风入口流量;

    private Double 烟气出口温度;

    private Double 一次风出口温度;

    private Double 二次风出口温度;
}
