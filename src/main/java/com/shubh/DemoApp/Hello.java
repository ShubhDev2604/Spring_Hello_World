package com.shubh.DemoApp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class Hello {

    @RequestMapping("/hii")
    public String greet() {
        return "Hello World! Welcome to Deoband";
    }
}
