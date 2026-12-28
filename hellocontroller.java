package com.example.sprringbootm;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class hellocontroller {
    @GetMapping("Hello")
    public String hello(){
        return "Hello ";
    }


}
