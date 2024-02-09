package com.example.domain.entity;


import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

/**
 * (空预器结构参数)表实体类
 *
 * @author WANGKANG
 * @since 2024-02-09 11:00:34
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("空预器结构参数")
public class 空预器结构参数  {

    @TableId
    private Integer id;


    private Double 型号;

    private Double 仓格数;

    private Double 中心筒半径;

    private Double 隔板厚度;

    private Double 转子半径;

    private Double 上抽流通面积;

    private Double 侧抽流通面积;
}
