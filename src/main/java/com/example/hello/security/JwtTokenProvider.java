package com.example.hello.security;

import io.jsonwebtoken.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import java.util.Date;

/**
 * ✅ JWT 생성 및 검증 담당
 * - 로그인 시 토큰 발급
 * - 요청 시 토큰 유효성 검증 수행
 */
@Component
public class JwtTokenProvider {

    @Value("${jwt.secret}") // application.properties에 정의된 키 불러오기
    private String secretKey;

    private long validityInMilliseconds = 3600000; // 1시간 유효

    /** 🟢 JWT 토큰 생성 */
    public String createToken(String email, String role) {
        Claims claims = Jwts.claims().setSubject(email); // 토큰 본문에 이메일 저장
        claims.put("role", role); // 권한 정보도 함께 저장

        Date now = new Date();
        Date validity = new Date(now.getTime() + validityInMilliseconds); // 만료 시간 설정

        return Jwts.builder()
                .setClaims(claims)        // 본문
                .setIssuedAt(now)         // 생성 시각
                .setExpiration(validity)  // 만료 시각
                .signWith(SignatureAlgorithm.HS256, secretKey) // 암호화 알고리즘 + 키
                .compact();
    }

    /** 🟡 JWT 유효성 검사 */
    public boolean validateToken(String token) {
        try {
            Jwts.parser().setSigningKey(secretKey).parseClaimsJws(token); // 파싱 시 오류 없으면 OK
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false; // 유효하지 않음
        }
    }

    /** 🔵 이메일 추출 */
    public String getEmail(String token) {
        return Jwts.parser()
                .setSigningKey(secretKey)
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
}
