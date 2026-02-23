package com.paf.lab04;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication
@RestController
public class Lab04Application {

    public static void main(String[] args) {
        SpringApplication.run(Lab04Application.class, args);
    }

    @GetMapping("/") 
    public String rootEndpoint() {
        return "Hello world!"; 
    }

    @GetMapping("/hello") 
    public String helloEndpoint(@RequestParam(value = "name", defaultValue = "World") String name) {
        return "Hello " + name; 
    }

    @GetMapping("/greet") 
    public String greet() {
        return "Welcome to Spring Boot!"; 
    }

    @GetMapping("/greet/{name}") 
    public String greetUser(@PathVariable String name) {
        return "Hello " + name + "! Welcome to Spring Boot!"; 
    }

    @GetMapping("/greet/{name}/custom") 
    public String customGreet(
            @PathVariable String name, 
            @RequestParam(required = false) String message) {
        
        if (message == null) {
            return "Hello " + name + "! Welcome to Spring Boot!";
        } else {
            return "Hello " + name + "! " + message; 
        }
    }
}