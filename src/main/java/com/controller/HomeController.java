package com.ariel.taskmanager.controller;  // make sure this matches your package structure

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller  // tells Spring Boot this is a web controller
public class HomeController {

    @GetMapping("/welcome")  // maps the root URL "/" to this method
    public String home() {
        return "index"; // the name of the HTML file to render (index.html)
    }
}