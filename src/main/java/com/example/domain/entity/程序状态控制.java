package com.example.domain.entity;


import java.io.Serializable;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

/**
 * (程序状态控制)表实体类
 *
 * @author WANGKANG
 * @since 2024-01-27 14:50:29
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("程序状态控制")
public class 程序状态控制 {

    @TableId
    private Integer id;


    private Integer status;
    @TableField(fill = FieldFill.INSERT)
    //@TableField(fill = FieldFill.INSERT_UPDATE)
    private String createTime;
}
