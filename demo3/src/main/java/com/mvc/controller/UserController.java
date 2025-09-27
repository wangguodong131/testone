package com.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

/**
 * @author wgd
 * date 2025-09-26 20:16:42
 * describe：
 */
@Controller
public class UserController {
    @RequestMapping(value="/user",method= RequestMethod.GET)
    public String getAllUser(){
        return "success";
    }

    @RequestMapping(value="/user/{id}",method= RequestMethod.GET)
    public String getUserById(){
        return "success";
    }
    @RequestMapping(value="/user",method= RequestMethod.POST)
    public String addUser(String username, String password){
        return "success";
    }

    @RequestMapping(value="/user",method=RequestMethod.PUT)
    public String putUser(String username,String password){
        return "success";
    }


}
