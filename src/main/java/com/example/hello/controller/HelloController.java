package com.example.hello.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HelloController {

    @GetMapping("/")
    public String loginPage() {
        return "login";   // templates/login.html
    }

    @GetMapping("/upload")
    public String showUploadPage() {
        return "upload";  // templates/upload.html
    }


}
