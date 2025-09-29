package com.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * @author wgd
 * date 2025-09-28 16:13:40
 * describe：
 */
@Controller
public class TestController {
    @RequestMapping("/")
    public String test(){
        return "index";
    }



}
