package com.eazybytes.accounts.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class HelloController {

    @GetMapping("/hello")
    public String sayHello() {
        return "Hello from EazyBank Accounts Service !!! course from Udemy by Madan Reddy !!";
    }
}
