package com.example.hello.repository;

import com.example.hello.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

/**
 * ✅ Repository (데이터 접근 계층)
 * - DB에 접근하여 회원 데이터 CRUD 처리
 * - JpaRepository가 자동으로 SQL 처리 코드를 만들어줌
 */
public interface UserRepository extends JpaRepository<User, Long> {

    // 이메일로 회원을 찾는 커스텀 메서드
    Optional<User> findByEmail(String email);
}
