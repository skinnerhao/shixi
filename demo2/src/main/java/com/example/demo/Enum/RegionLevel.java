package com.example.demo.Enum;

import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.Getter;

@Getter
public enum RegionLevel {
    PROVINCE(1, "省"),
    CITY(2, "市"),
    DISTRICT(3, "区");

    @EnumValue
    private final int value;
    private final String desc;

    RegionLevel (int value, String desc){
        this.value = value;
        this.desc = desc;
    }


}
