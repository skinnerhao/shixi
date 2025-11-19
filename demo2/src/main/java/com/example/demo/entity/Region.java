package com.example.demo.entity;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.persistence.*;

import java.util.Date;
import java.util.List;

import static com.baomidou.mybatisplus.annotation.IdType.AUTO;
@Data
@Table(name = "region")
public class Region {
    @TableId(value = "id", type =IdType.AUTO)

    @ApiModelProperty(value = "区域id")
    private Long id;

    @ApiModelProperty(value = "区域名称")
    private String name;

    @ApiModelProperty(value = "行政编码")
    private String code;

    @ApiModelProperty(value = "父级id")
    private Long parentId;

    @ApiModelProperty(value = "区域级别(1:省,2:市,3:区")
    private Integer level;

    @TableField(exist = false)
    @ApiModelProperty(value = "子区域列表")
    private List<Region> children;//用于存储当前子区域列表，实现树形结构
}
