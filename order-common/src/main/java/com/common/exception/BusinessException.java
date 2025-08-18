package com.common.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class BusinessException extends RuntimeException{
    private static  int code;
    public BusinessException(int code , String massage) {
        super(massage);
        this.code = code;
    }
    public int getcode(){
        return code;
    }
}
