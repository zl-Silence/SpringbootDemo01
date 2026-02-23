package com.zhaoliang.springbootdemo01.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GetPostController {

    @GetMapping("/getmapping")
    public String getPractice(){
        return "Practice to Spring Boot";
    }
}
