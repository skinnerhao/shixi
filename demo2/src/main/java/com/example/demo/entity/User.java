package com.example.demo.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.example.demo.Enum.UserStatus;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.persistence.*;
import java.util.Date;

@Data
//指定映射的数据库表名为user
@Table(name = "user")
public class User {
    @TableId(value = "id", type =IdType.AUTO)
    @ApiModelProperty(value = "用户id")//ApiModelProperty用于描述字段说明的信息
    private long id;

    @Version
    @TableField("version")
    private Integer version;

    @ApiModelProperty(value="姓名")
    private String username;

    @ApiModelProperty(value="性别")
    private String gender;

    @ApiModelProperty(value="出生日期")
    private Date birthDate;

    @ApiModelProperty(value="省份Id")
    private Long province_id;

    @ApiModelProperty(value="城市Id")
    private Long city_id;

    @ApiModelProperty(value="区县Id")
    private Long district_id;

    @ApiModelProperty(value="详细地址")
    private String address;

   @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    @TableField(fill = FieldFill.UPDATE)
    private Date updateTime;

    @ApiModelProperty(value="用户余额")
    private Double balance;

    @ApiModelProperty(value="用户是否存在")
    private Integer deleted ;

    @ApiModelProperty(value="用户状态")
    private UserStatus status;


}
