package com.example.domain.entity;


import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

/**
 * (蓄热元件阻力特性参数)表实体类
 *
 * @author WANGKANG
 * @since 2024-02-09 11:00:35
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("蓄热元件阻力特性参数")
public class 蓄热元件阻力特性参数  {

    @TableId
    private Integer id;


    private String 板型名称;

    private String 代号;

    private Integer 阻力关联式分段数;

    private Double 第1段re下限;

    private Double 第1段re上限;

    private Double 第1段系数a;

    private Double 第1段系数b;

    private Double 第1段系数c;

    private Double 第1段系数d;

    private Double 第2段re下限;

    private Double 第2段re上限;

    private Double 第2段系数a;

    private Double 第2段系数b;

    private Double 第2段系数c;

    private Double 第2段系数d;

    private Double 第3段系数a;

    private Double 第3段系数b;

    private Double 第3段系数c;

    private Double 第3段系数d;

    private Double 第3段re下限;

    private Double 第3段re上限;

    private Double 第4段系数a;

    private Double 第4段系数b;

    private Double 第4段系数c;

    private Double 第4段系数d;

    private Double 第4段re下限;

    private Double 第4段re上限;

    private Double 第5段re下限;

    private Double 第5段re上限;

    private Double 第5段系数a;

    private Double 第5段系数b;

    private Double 第5段系数c;

    private Double 第5段系数d;
}
