package com.example.hello.service;

import com.example.hello.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * ✅ 로그인 후 JWT 토큰을 발급해주는 서비스
 */
@Service
@RequiredArgsConstructor
public class AuthService {

    private final JwtTokenProvider jwtTokenProvider;

    public String login(String username, String password) {
        // 실무에서는 DB에서 검증해야 하지만 지금은 단순히 username만 사용
        return jwtTokenProvider.generateToken(username);
    }
}
