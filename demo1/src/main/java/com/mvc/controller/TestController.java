package com.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * @author wgd
 * date 2025-09-25 11:01:52
 * describe：
 */



@Controller
public class TestController {
    @RequestMapping("/param")
    public String to(){

        return "test_param";
    }
}
