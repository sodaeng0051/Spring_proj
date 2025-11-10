package com.example.hello.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/upload", "/api/files/**").permitAll() // ✅ upload 허용
                        .anyRequest().authenticated()
                )
                .csrf(csrf -> csrf.disable()); // 테스트중이면 csrf 비활성화

        return http.build();
    }

}
