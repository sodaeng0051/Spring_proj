package com.example.hello;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * ✅ 프로젝트 실행 진입점 (main 함수)
 * - 내장 Tomcat 서버(8080) 실행
 * - @SpringBootApplication이 전체 패키지 스캔을 시작함
 */
@SpringBootApplication
public class HelloApplication {
    public static void main(String[] args) {
        SpringApplication.run(HelloApplication.class, args);
    }
}
