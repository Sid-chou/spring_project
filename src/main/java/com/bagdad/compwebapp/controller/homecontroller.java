package com.bagdad.compwebapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class homecontroller {
    @RequestMapping("/")
    public String greet(){
        return "this is not ur home ";
    }
    @RequestMapping("/about")
    public String about(){
        return "run away u stupid bastard";
    }
}
