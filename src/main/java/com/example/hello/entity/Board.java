package com.example.hello.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "board")   // ✅ 테이블명 명시 (대소문자 이슈 방지)
public class Board {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ✅ Validation 제거 (Bad Request 발생 원인이었음)
    private String title;
    private String content;
    private String writer;
}
