package com.jiajiao.entity.vo;

import lombok.Data;

@Data
public class ResultVO<T> {
    private Integer code;
    private Integer errno;//wangEditor富文本返回体必须
    private String message;
    private T data;

    public static <T> ResultVO<T> success(T data) {
        ResultVO<T> result = new ResultVO<>();
        result.setCode(200);
        result.setMessage("success");
        result.setData(data);
        return result;
    }

    public static <T> ResultVO<T> success(String message, T data) {
        ResultVO<T> result = new ResultVO<>();
        result.setCode(200);
        result.setMessage(message);
        result.setData(data);
        return result;
    }

    public static ResultVO<String> error(String message) {
        ResultVO<String> result = new ResultVO<>();
        result.setCode(500);
        result.setMessage(message);
        return result;
    }

    public static ResultVO<?> error(Integer code, String message) {
        ResultVO<?> result = new ResultVO<>();
        result.setCode(code);
        result.setMessage(message);
        return result;
    }

    public static <T> ResultVO<T> successImage( T data) {
        ResultVO<T> result = new ResultVO<>();
        result.setCode(200);
        result.setErrno(0);
        result.setMessage("success");
        result.setData(data);
        return result;
    }

    public static ResultVO<String> errorImage(String message) {
        ResultVO<String> result = new ResultVO<>();
        result.setCode(500);
        result.setErrno(1);
        result.setMessage(message);
        return result;
    }
}