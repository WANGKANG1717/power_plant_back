package com.example.domain.entity;


import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

/**
 * (实测数据)表实体类
 *
 * @author WANGKANG
 * @since 2024-01-27 14:33:20
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("输入_实测数据")
public class 实测数据  {

    @TableId
    private Integer id;


    private Double time;

    private Double gasinlettemp;

    private Double priairinlettemp;

    private Double secairinlettemp;

    private Double gasinletflowrate;

    private Double priairinletflowrate;

    private Double secairinletflowrate;
}
