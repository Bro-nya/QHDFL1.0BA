package org.example.controller;

import jakarta.servlet.ServletException;
import org.example.entity.RestBean2;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.NoHandlerFoundException;

@RestController
@ControllerAdvice
public class ExceptionController {
    @ExceptionHandler(Exception.class)
    public RestBean2<String> error(Exception e){
        if(e instanceof NoHandlerFoundException exception)  //这里就大概处理一下404就行
            return RestBean2.failure(404, e.getMessage());
        else if (e instanceof ServletException exception)  //其他的Servlet异常就返回400状态码
            return RestBean2.failure(400, e.getMessage());
        else
            return RestBean2.failure(500, e.getMessage());  //其他异常直接返回500
    }
}
