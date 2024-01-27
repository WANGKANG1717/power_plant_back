package com.example.domain.entity;


import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

/**
 * (分层压降参数)表实体类
 *
 * @author WANGKANG
 * @since 2024-01-27 14:38:04
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("输出_分层压降参数")
public class 分层压降参数  {

    @TableId
    private Integer id;


    private String 时间;

    private Double 热段烟气仓;

    private Double 热段一次风仓;

    private Double 热段二次风仓;

    private Double 冷段烟气仓;

    private Double 冷段一次风仓;

    private Double 冷段二次风仓;
}
