package com.example.MyFirstProject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Myclass {
    @Autowired
    private Dog dog;


    @GetMapping("kanha")
    public String sayHello(){

        return dog.fun();
    }
}
