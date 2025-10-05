package com.example.demo.controllers;



import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v2")
public class StatusController {

    @GetMapping("/getStatus")
    public Map<String, String> getStatus() {
        return Map.of("status", "up");
    }
}