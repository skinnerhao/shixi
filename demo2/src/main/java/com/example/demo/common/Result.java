//通用返回结果类，用于统一api接口返回数据格式
package com.example.demo.common;

import lombok.Data;

import java.io.Serializable;

@Data
public class Result<T> implements Serializable {
    private static final long serialVersionUID = 1L;
    private Boolean success;
    private Integer code;//状态码
    private String message;//提示信息
    private T data;//数据

    //成功结果
    public static <T> Result<T> success() {
        return success(null);
    }


    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setData(data);
        result.setMessage("操作成功");
        return result;
    }

    //失败结果
    public static <T> Result<T> fail(String message) {
        return fail(500,message);
    }
    public static <T> Result<T> fail(Integer code,String message) {
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMessage(message);
        return result;
    }
}
