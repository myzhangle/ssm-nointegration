package com.ssmp.controller.exceptions;


import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class HandlerException
{

    @ExceptionHandler(Exception.class)
    public String handlerException()
    {
        return "发生异常了！！！请联系管理员！！！";
    }
}
