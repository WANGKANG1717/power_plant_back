package com.example.domain.entity;


import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

/**
 * (分层参数)表实体类
 *
 * @author WANGKANG
 * @since 2024-01-27 14:33:19
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("输入_分层参数")
public class 分层参数  {

    @TableId
    private Integer id;


    private String 元件板型;

    private Double 元件厚度;

    private String 镀搪瓷;

    private Double 搪瓷厚度;

    private String 元件盒子拆装方式;

    private Double 元件高度;

    private String 网格设置方式;

    private Integer 层网格数;
}
