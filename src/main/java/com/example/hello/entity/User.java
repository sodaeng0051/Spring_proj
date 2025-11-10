package com.example.hello.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * ✅ 사용자 정보를 담는 DB 테이블 매핑 클래스 (Entity)
 * - JPA가 이 클래스를 기반으로 user 테이블 생성
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id // 기본키 지정
    @GeneratedValue(strategy = GenerationType.IDENTITY) // AUTO_INCREMENT
    private Long id;

    @Column(unique = true, nullable = false) // 이메일은 중복 불가 + 필수 입력
    private String email;

    @Column(nullable = false) // 비밀번호는 필수
    private String password;

    private String name; // 사용자 이름
    private String role; // 권한 (ROLE_USER, ROLE_ADMIN 등)
}
