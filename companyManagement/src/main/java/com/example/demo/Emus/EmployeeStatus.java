package com.example.demo.Emus;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;
import lombok.Setter;

@Getter


public enum EmployeeStatus {

        ACTIVE(0, "在职"),
        QUIT(1, "离职"),
        LEAVE(2, "休假");

        @EnumValue
        private final Integer values;
        @JsonValue
        private final String desc;

    EmployeeStatus(int values, String desc) {
        this.values = values;
        this.desc = desc;
    }
    //获取枚举值
     public static  EmployeeStatus getvalues(int code) {
        for (EmployeeStatus value : EmployeeStatus.values()){  //枚举类.values()方法
            if(value.values == code){
                return value;
            }
        }
         throw new IllegalArgumentException("无效的状态码: " + code);
    }


}
