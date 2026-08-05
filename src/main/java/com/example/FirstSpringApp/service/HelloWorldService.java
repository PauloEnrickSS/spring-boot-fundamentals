package com.example.FirstSpringApp.service;

import org.springframework.stereotype.Service;

@Service
public class HelloWorldService {

    public String HelloWorld(){
        return "Hello World!";
    }

    public String HelloWorldName(String name){
        return "Hello World "+ name;
    }
}
