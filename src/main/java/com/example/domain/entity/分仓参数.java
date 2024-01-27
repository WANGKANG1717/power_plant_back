package com.example.domain.entity;


import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

/**
 * (分仓参数)表实体类
 *
 * @author WANGKANG
 * @since 2024-01-27 14:10:16
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("输入_分仓参数")
public class 分仓参数  {

    @TableId
    private Integer id;


    private String 分仓名称;

    private String 分仓类型;

    private String 气流方向;

    private Double 分仓角度;

    private String 密封仓计算方法;

    private Double 密封仓角度;

    private String 网格设置方式;

    private Integer 分仓网格数;

    private Double 入口温度;

    private Double 已知流量参数;

    private Double 热端相对压力;
}
