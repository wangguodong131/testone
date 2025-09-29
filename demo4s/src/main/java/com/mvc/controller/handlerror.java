package com.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 * @author wgd
 * date 2025-09-29 10:30:54
 * describe：
 */
@ControllerAdvice
public class handlerror {
    @ExceptionHandler(value={ArithmeticException.class, NullPointerException.class})
    public String testhandle(Exception e, Model model){
        model.addAttribute(e);
        //System.out.println("出错了"+e.getMessage());
        return "error";
    }
}
