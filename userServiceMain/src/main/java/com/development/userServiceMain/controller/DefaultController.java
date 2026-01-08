package com.development.userServiceMain.controller;


import com.development.userServiceMain.entity.UserEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class DefaultController {

    @GetMapping("/")
    public String defaultRoute(){
        return "Application is Running on PORT: 8081";
    }

}

