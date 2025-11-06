package com.example.hello.entity;

import jakarta.persistence.*;

/**
 * @Entity : 클래스가 데이터베이스의 테이블과 매핑된다는 의미
 * @Table  : 매핑될 테이블 이름을 지정할 수 있음
 */
@Entity
@Table(name = "board")
public class Board {

    @Id // 기본 키 (Primary Key)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 자동 증가 설정
    private Long id;

    private String title;

    @Column(columnDefinition = "TEXT")
    private String content;

    // JPA는 기본 생성자가 반드시 필요!
    public Board() {}

    public Board(String title, String content) {
        this.title = title;
        this.content = content;
    }

    // Getter / Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}
