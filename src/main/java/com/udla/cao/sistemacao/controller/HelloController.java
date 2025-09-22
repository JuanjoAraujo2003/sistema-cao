package com.udla.cao.sistemacao.controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/hello")
public class HelloController {
    @GetMapping
    public String hello() {
        return "Sistema CAO - Backend MVC en construcción 🚀";
    }
}
