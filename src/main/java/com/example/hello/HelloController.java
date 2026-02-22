package com.example.hello;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/greet")
    public String greet(@RequestParam(defaultValue = "Kamila") String name) {
        return "Bonjour, " + name + "! Bienvenue sur mon projet ISET Nabeul!";
    }
}
