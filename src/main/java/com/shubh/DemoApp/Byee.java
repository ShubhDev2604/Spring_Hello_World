package com.shubh.DemoApp;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
public class Byee {
    @RequestMapping("/hii")
    public String greet() {
        return "Hello World! Byee from Deoband";
    }
}