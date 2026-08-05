package com.example.FirstSpringApp.controller;

import com.example.FirstSpringApp.domain.User;
import com.example.FirstSpringApp.exceptions.EventNotFoundException;
import com.example.FirstSpringApp.service.HelloWorldService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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

    @PostMapping("/HelloWorldPost/{id}")
    public String HelloWorldPost(@PathVariable("id") String id, @RequestParam(value = "filter", defaultValue = "nenhum") String filter, @RequestBody User body) throws EventNotFoundException {
        return helloWorldService.HelloWorldPost(body, id, filter);
    }
}
