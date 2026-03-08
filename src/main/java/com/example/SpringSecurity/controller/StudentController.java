package com.example.SpringSecurity.controller;

import com.example.SpringSecurity.pojo.Student;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

@RestController
public class StudentController {

    List<Student>  list = new ArrayList<>(List.of(
            new Student(1,"abc",35),
            new Student(2   ,"def",40)
    ));

    @GetMapping
    private List<Student> getList(){
        return list;
    }

    @PostMapping
    public Student addToList(@RequestBody Student st){
        list.add(st);
        return st;
    }

    //to get csrf token in response
    @GetMapping("/csrf")
    public CsrfToken getcsrf(HttpServletRequest request){
        return (CsrfToken) request.getAttribute("_csrf");
    }

    @GetMapping("/csrf2")
    public CsrfToken csrf(CsrfToken token) {
        return token;
    }

}
