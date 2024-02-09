package com.example.domain.entity;


import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

/**
 * (计算任务)表实体类
 *
 * @author WANGKANG
 * @since 2024-02-09 10:58:59
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("输入_计算任务")
public class 计算任务  {

    @TableId
    private Integer id;


    private String 工程名称;

    private Integer 预热器台数;

    private Double 预热器型号;

    private Double 转子转速;

    private Integer 分仓个数;

    private Integer 元件层数;

    private Double 计算精度;

    private Double 当地海拔;

    private Double 热冷段积灰比例;

    private Double 积灰计算步长;

    private Integer 积灰计算步数;

    private Double 积灰密度;

    private Double 积灰导热系数;

    private Double 积灰比热容;
}
