package com.example.demo.entity;

import com.example.demo.Enum.UserStatus;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@ApiOperation("用户查询条件")
public class UserQueryDTO {
    @ApiModelProperty(value = "用户id")//ApiModelProperty用于描述字段说明的信息
    private long id;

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

    @ApiModelProperty(value="创建时间")
    private Date createTime;

    @ApiModelProperty(value="更新时间")
    private Date updateTime;

    @ApiModelProperty(value="用户余额")
    private Double balance;

    @ApiModelProperty(value="用户是否存在")
    private Integer deleted ;

    @ApiModelProperty(value="用户状态")
    private UserStatus status;

}
