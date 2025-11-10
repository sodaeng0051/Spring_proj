package com.example.hello.repository;

import com.example.hello.entity.FileEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * ✅ FileRepository
 * - FileEntity를 DB에 저장 / 조회할 수 있는 인터페이스
 */
public interface FileRepository extends JpaRepository<FileEntity, Long> {
}
