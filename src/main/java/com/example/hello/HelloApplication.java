package com.example.hello;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @SpringBootApplication
 * → 스프링부트 프로젝트의 시작점(Entry Point)
 * → 스프링이 자동 설정(Auto Configuration)과 빈 등록을 수행함
 */
@SpringBootApplication
public class HelloApplication {
    public static void main(String[] args) {
        // 💡 이 한 줄로 톰캣 서버 자동 실행
        SpringApplication.run(HelloApplication.class, args);
    }
}
