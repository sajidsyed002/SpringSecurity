package com.example.SpringSecurity.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

   // @GetMapping
    public String hello(){
        return "hello universe ";
    }
    //@RequestMapping
    @GetMapping("/hello")
    public String hello2(HttpServletRequest request){
        return "hello 2nd universe "+request.getSession().getId();
    }
}
