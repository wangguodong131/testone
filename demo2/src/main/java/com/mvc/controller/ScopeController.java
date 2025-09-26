package com.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.util.Map;

/**
 * @author wgd
 * date 2025-09-26 11:17:09
 * describe：
 */



@Controller
public class ScopeController {
    @RequestMapping("/testRequestByServletAPI")
    public String testRequestByServletAPI(HttpServletRequest request){
        request.setAttribute("name","ddd");
        return "success";
    }

    @RequestMapping("/testModelAndView")
    public ModelAndView testModelAndView(){
        ModelAndView mav = new ModelAndView();
        mav.addObject("name","ddd");
        mav.setViewName("success");
        return mav;
    }
    @RequestMapping("/testModel")
    public String trestModel(Model model){
        model.addAttribute("name","ddd");
        return "success";


    }
    @RequestMapping("/testMap")
    public String testMap(Map<String,Object> map){
        map.put("name","ddd");
        return "success";
    }
    @RequestMapping("/testModelMap")
    public String testModelMap(ModelMap modelmap){
        modelmap.addAttribute("name","ddd");
        return "success";
    }
    @RequestMapping("/testSession")
    public String testSession(HttpSession session){
        session.setAttribute("name","session");
        return "success";
    }
    @RequestMapping("/testApplication")
    public String testApplication(HttpSession session){
        ServletContext application = session.getServletContext();
        application.setAttribute("name","application");
        return "success";
    }

}
