package com.example.hello.controller;

import com.example.hello.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * ✅ Controller (API 진입점)
 * - /api/user 경로로 들어오는 요청을 처리
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/user")
public class UserController {

    private final UserService userService; // 비즈니스 로직 호출

    /** 회원가입 API */
    @PostMapping("/register")
    public String register(@RequestParam String email,
                           @RequestParam String password,
                           @RequestParam String name) {
        userService.register(email, password, name);
        return "✅ 회원가입이 완료되었습니다!";
    }

    /** 로그인 API */
    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password) {
        return userService.login(email, password); // JWT 토큰 반환
    }
}
