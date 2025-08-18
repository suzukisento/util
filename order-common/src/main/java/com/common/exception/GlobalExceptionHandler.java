package com.common.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.common.result.R;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public R<String> handleBusiness(BusinessException ex) {
        return R.error(ex.getMessage());
    }
    @ExceptionHandler(Exception.class)
    public R<String> handleException(Exception ex){
        return R.error("服务器异常"+ex.getMessage());
    }

}
