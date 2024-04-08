package com.example.domain.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

/**
 * (易沉积区域高度上限)表实体类
 *
 * @author WANGKANG
 * @since 2024-04-08 11:04:22
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("输出_易沉积区域高度上限")
public class 易沉积区域高度上限  {

    @TableId
    private Integer id;


    private String 时间;

    private Double 高度数据;
}
