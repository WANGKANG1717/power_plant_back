package com.example.domain.entity;


import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

/**
 * (温度场二维数组)表实体类
 *
 * @author WANGKANG
 * @since 2024-01-30 10:45:22
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("输出_温度场二维数组")
public class 温度场二维数组  {

    @TableId
    private Integer id;


    private String 时间;

    private String 流体烟气仓热段;

    private String 流体烟气仓冷段;

    private String 流体一次风仓热段;

    private String 流体一次风仓冷段;

    private String 流体二次风仓热段;

    private String 流体二次风仓冷段;

    private String 金属烟气仓热段;

    private String 金属烟气仓冷段;

    private String 金属一次风仓热段;

    private String 金属一次风仓冷段;

    private String 金属二次风仓热段;

    private String 金属二次风仓冷段;

    private String 积灰烟气仓热段;

    private String 积灰烟气仓冷段;

    private String 积灰一次风仓热段;

    private String 积灰一次风仓冷段;

    private String 积灰二次风仓热段;

    private String 积灰二次风仓冷段;
}
