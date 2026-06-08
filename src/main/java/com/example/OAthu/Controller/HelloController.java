package com.example.OAthu.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class HelloController {
    //can access without authorization
    @GetMapping("/public")
    public String login(){
        return "Authentication";
    }
    //only authorized user can access
    @GetMapping("/private")
    public String log(){
        return "Authorization";
    }
}
