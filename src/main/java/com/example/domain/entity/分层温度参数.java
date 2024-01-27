package com.example.domain.entity;


import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

/**
 * (分层温度参数)表实体类
 *
 * @author WANGKANG
 * @since 2024-01-27 14:38:05
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("输出_分层温度参数")
public class 分层温度参数  {

    @TableId
    private Integer id;


    private String 时间;

    private Double 烟气仓入口;

    private Double 烟气仓层间;

    private Double 烟气仓出口;

    private Double 一次风仓出口;

    private Double 一次风仓层间;

    private Double 一次风仓入口;

    private Double 二次风仓出口;

    private Double 二次风仓层间;

    private Double 二次风仓入口;
}
