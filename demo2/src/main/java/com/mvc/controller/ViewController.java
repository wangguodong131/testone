package com.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * @author wgd
 * date 2025-09-26 15:11:07
 * describe：
 */


@Controller
public class ViewController {
    @RequestMapping("/testThymeleafView" )
    public String testThymeleafView(){
        return "success";
    }

    @RequestMapping("/testForward" )
    public String testForward(){
        return "forward:/testThymeleafView";
    }

    @RequestMapping("/testRedirect")
    public String testRedirect(){
        return "redirect:/testThymeleafView";
    }


}

