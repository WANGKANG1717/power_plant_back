package com.example.domain.entity;


import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

/**
 * (User)表实体类
 *
 * @author WANGKANG
 * @since 2024-02-11 09:33:06
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("user")
public class User  {

    @TableId
    private Integer id;


    private String username;

    private String password;

    private String sex;

    private String phone;

    private String address;

    private Integer delFlag;

    private String updateTime;

    private String createTime;

    private Integer createBy;

    private Integer updateBy;
}
