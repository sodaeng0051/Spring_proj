package com.example.hello.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * ✅ FileEntity
 * - 업로드된 파일 정보를 DB에 저장하기 위한 엔티티 클래스
 */
@Entity
@Table(name = "files")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FileEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;   // 업로드된 원본 파일 이름
    private String fileUrl;    // 접근 가능한 URL
    private String fileType;   // MIME 타입
    private Long fileSize;     // 파일 크기 (byte)
}
