package com.example.demo;

import org.springframework.web.bind.annotation.*;

@RestController
public class TestController {

    @GetMapping("/test")
    public String test() {
        return "Hello World!!!";
    }

    @PostMapping("/test/name/{name}")
    public String test1(@PathVariable String name) {
        return "Hello " + name;
    }
}
