package com.example.domain.entity;


import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

/**
 * (蓄热元件整体密度)表实体类
 *
 * @author WANGKANG
 * @since 2024-02-09 11:00:35
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("蓄热元件整体密度")
public class 蓄热元件整体密度   {

    @TableId
    private Integer id;


    private String 代号;

    private Double 未镀搪瓷1_2;

    private Double 未镀搪瓷1_0;

    private Double 未镀搪瓷0_9;

    private Double 未镀搪瓷0_8;

    private Double 未镀搪瓷0_6;

    private Double 未镀搪瓷0_5;

    private Double 镀搪瓷1_2;

    private Double 镀搪瓷1_0;

    private Double 镀搪瓷0_9;

    private Double 镀搪瓷0_8;

    private Double 镀搪瓷0_6;

    private Double 镀搪瓷0_5;
}
