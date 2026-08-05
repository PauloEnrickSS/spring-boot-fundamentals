package com.example.FirstSpringApp.service;

import com.example.FirstSpringApp.domain.User;
import com.example.FirstSpringApp.exceptions.EventNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class HelloWorldService {

    public String HelloWorld(){
        return "Hello World!";
    }

    public String HelloWorldName(String name){
        return "Hello World "+ name;
    }

    public String HelloWorldPost(User body, String id, String filter){
        if (id.equals("0")) {
            throw new EventNotFoundException();
        }
        return "Hello World Post" + body.getName() + id + filter;
    }
}
