package com.example.FirstSpringApp.controller;

import com.example.FirstSpringApp.service.HelloWorldService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Hello-World")
public class HelloWorldController {

    @Autowired
    private HelloWorldService helloWorldService;
    
    @GetMapping("/Hello")
    public String HelloWorld(){
        return helloWorldService.HelloWorld();
    }

    @GetMapping("/Nome")
    public String Nome(){
         return helloWorldService.HelloWorldName("paulo");
    }
}
