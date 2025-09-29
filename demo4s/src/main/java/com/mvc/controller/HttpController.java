package com.mvc.controller;

import com.mvc.bean.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.File;
import java.util.UUID;

/**
 * @author wgd
 * date 2025-09-28 10:37:39
 * describe：
 */
@Controller
public class HttpController {
    @RequestMapping("/testrrequestbody")
    public String handleRequest(@RequestBody String body) {
        System.out.println("Request Body: " + body);
        return "success";
    }
    @RequestMapping("/testrequestentity")
    public String requestentity(@RequestEntity<String> body) {
        System.out.println("Request Body: " + body.getBody());
        System.out.println("Request Headers: " + body.getHeaders());
        return "success";
    }

    @RequestMapping("/testresponsebody")
    public String responsebody(HttpServletResponse response) throws Exception {
        response.getWriter().write("hello,response");
        return null;
    }

    @RequestMapping("/testresponse")
    @ResponseBody
    public String testresponse(){
        return "success";
    }

    @RequestMapping("/testreponseuser")
    @ResponseBody
    public User testreponseuser(){
        User user = new User();
        user.setUsername("zhangsan");
        user.setAge(23);
        return user;

    }
    @RequestMapping("/")
    public String testup(MultipartFile file, HttpSession session){
        String filename =file.getOriginalFilename();
        String suffixname=filename.substring(filename.lastIndexOf("."));
        String uuid= UUID.randomUUID().toString();
        filename=uuid+suffixname;
        ServletContext servletContext = session.getServletContext();
        String realPath = servletContext.getRealPath("/uploads/");
        File files=new File(realPath);
        if(!files.exists()){
            files.mkdirs();
        }
        String finalPath = realPath + File.separator + filename;
        file.transferTo(new File(finalPath));
        return "success";
    }


}
