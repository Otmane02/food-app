package com.aababou.FoodApp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/*
author otman
    */
@RestController
@RequestMapping
public class HelloController {

    @GetMapping
    public String hello() {
        return "Hello World";
    }
}
