package com.common.result;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class R<T> {
    private Integer code;
    private String message;
    private T data;
    private String token;

    public static <T> R<T> success(T data,String token) {
        return new R<>(200, "成功", data, token);
    }
    public static <T> R<T> success(T data) {
        return new R<>(200, "注册成功", data, null);
    }
    public static <T> R<T> error(String massage){
        return new R<>(500, massage, null,null);
    }
}
