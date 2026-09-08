package com.example.springbootawsdeploy;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/demo")
public class TestController {
    @GetMapping("/data")
    public String getData() {
        return "Newest Data from VanGuard";
    }

    @GetMapping("/message")
    public String getMessage() {
        return "Newest Message from VanGuard";
    }
}
