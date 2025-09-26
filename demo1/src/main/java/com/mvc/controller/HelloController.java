package com.mvc.controller;

import com.mvc.controller.bean.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

/**
 * @author wgd
 * date  2025-09-24 17:26:29
 */



@Controller
public class HelloController {
    @RequestMapping(value = {"/test","/test1"})
    public String index(){
        return "index";
    }

    @RequestMapping("/")
    public String  totarget(){
        return "target";
    }


    @RequestMapping(value="/test2",method={RequestMethod.GET, RequestMethod.POST})
    public String to(){
        return "success";
    }


    @RequestMapping(value="/test3")
    @GetMapping
    public String to3(){
        return "success";
    }

    @RequestMapping(value="/test4")
    @PutMapping
    public String test(){
        return "success";
    }
    @RequestMapping(value="/test5",params={"username"})
    public String test5(){
        return "success";
    }

    @RequestMapping(value="/test6/{id}/{username}")
    public String test6(@PathVariable("id") String id,@PathVariable("username") String username){
        System.out.println("id:"+id+" username:"+username);
        return "success";
    }

    @RequestMapping("/testServletAPI")
    public String testServletAPI(HttpServletRequest request){
        System.out.println(request.getParameter("username"));
        System.out.println(request.getParameter("password"));
        return "indedx";
    }
    @RequestMapping("/testparam")
    public String testParm(String username ,String password){
        System.out.println("username:"+username+" password:"+password);
        return "index";
    }
    @RequestMapping("/testparam")
    public String testParm1(
            @RequestParam("user_name") String username ,String password){
        System.out.println("username:"+username+" password:"+password);
        return "index";
    }
    @RequestMapping("/testparam")
    public String testParm2(String username ,String password,@CookieValue("JSESSIONID") String sessionid)
    {
        System.out.println("username:"+username+" password:"+password);
        return "index";
    }

    @RequestMapping("/testparam")
    public String testParm3(User user)
    {
        System.out.println(user);
        return "index";
    }
}
