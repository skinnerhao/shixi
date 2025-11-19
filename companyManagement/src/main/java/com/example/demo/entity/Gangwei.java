package com.example.demo.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.time.LocalDateTime;
import java.io.Serializable;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 
 * </p>
 *
 * @author author
 * @since 2025-11-05
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("gangwei")
@ApiModel(value="Gangwei对象", description="")
public class Gangwei implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "职位id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty(value = "职位名称")
    @TableField("position_name")
    private String positionName;

    @ApiModelProperty(value = "职位编码")
    @TableField("position_code")
    private String positionCode;

    @ApiModelProperty(value = "所属部门编码")
    @TableField("dept_code")
    private String deptCode;

    @ApiModelProperty(value = "创建时间")
    @TableField("creat_time")
    private LocalDateTime creatTime;

    @ApiModelProperty(value = "更新时间")
    @TableField("update_time")
    private LocalDateTime updateTime;


    public Object getpositionCode() {
        return positionCode;
    }
}
