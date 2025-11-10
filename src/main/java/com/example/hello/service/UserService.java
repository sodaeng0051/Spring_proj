package com.example.hello.service;

import com.example.hello.entity.User;
import com.example.hello.repository.UserRepository;
import com.example.hello.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * ✅ Service (핵심 비즈니스 로직 담당)
 * - Controller에서 요청을 받아 실제 DB/로직 처리 수행
 */
@Service
@RequiredArgsConstructor // final 필드 자동 주입 (생성자 불필요)
public class UserService {

    private final UserRepository userRepository;     // DB 접근 객체
    private final JwtTokenProvider jwtTokenProvider; // JWT 발급기
    private final PasswordEncoder passwordEncoder;

    /** 🟢 회원가입 로직 */
    public void register(String email, String password, String name) {
        // 이미 존재하는 이메일인지 검사
        if (userRepository.findByEmail(email).isPresent()) {
            throw new RuntimeException("이미 가입된 이메일입니다.");
        }

        // User 엔티티 생성 (비밀번호는 반드시 암호화)
        User user = User.builder()
                .email(email)
                .password(passwordEncoder.encode(password))
                .name(name)
                .role("ROLE_USER")
                .build();

        // DB에 저장
        userRepository.save(user);
    }

    /** 🟠 로그인 로직 */
    public String login(String email, String password) {
        // 이메일로 사용자 조회
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("존재하지 않는 이메일입니다."));

        // 비밀번호 비교 (입력값 vs 암호화된 값)
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("비밀번호가 일치하지 않습니다.");
        }

        // 로그인 성공 시 JWT 토큰 생성 후 반환
        return jwtTokenProvider.createToken(user.getEmail(), user.getRole());
    }
}
