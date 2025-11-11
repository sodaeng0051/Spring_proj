package com.example.hello.service;

import com.example.hello.entity.User;
import com.example.hello.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class UserServiceTest {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    void setUp() {
        // 테스트 전에 DB 초기화 및 샘플 데이터 추가
        userRepository.deleteAll();
        userRepository.save(new User("John", "john@example.com"));
        userRepository.save(new User("Jane", "jane@example.com"));
    }

    @Test
    void testGetUserById() {
        // Given: ID가 1인 사용자를 조회
        // When: getUserById 메서드 호출
        User user = userService.getUserById(1L);

        // Then: 사용자가 존재하고 이름이 "John"인지 확인
        assertNotNull(user, "사용자가 null이 아니어야 합니다");
        assertEquals("John", user.getName(), "사용자 이름이 'John'이어야 합니다");
        assertEquals("john@example.com", user.getEmail(), "이메일이 일치해야 합니다");
    }

    @Test
    void testCreateUser() {
        // Given: 새 사용자 정보
        // When: createUser 메서드 호출
        User newUser = userService.createUser("Bob", "bob@example.com");

        // Then: 사용자가 생성되었는지 확인
        assertNotNull(newUser, "새로운 사용자가 생성되어야 합니다");
        assertEquals("Bob", newUser.getName(), "사용자 이름이 'Bob'이어야 합니다");
        assertTrue(newUser.getId() > 0, "사용자 ID가 0보다 커야 합니다");
    }

    @Test
    void testGetNonExistentUser() {
        // Given: 존재하지 않는 ID
        // When: getUserById 메서드 호출
        User user = userService.getUserById(999L);

        // Then: null이 반환되어야 함
        assertNull(user, "존재하지 않는 사용자는 null이어야 합니다");
    }
}
