package com.example.hello.repository;

import com.example.hello.entity.Board;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @Repository
 * → DB 접근 계층을 나타내는 어노테이션
 * → 예외 처리를 Spring Data JPA가 자동으로 변환해줌
 */
@Repository
public interface BoardRepository extends JpaRepository<Board, Long> {
    // 별도 코드 없이도 기본 CRUD 메서드 제공됨:
    // save(), findAll(), findById(), deleteById() 등
}
