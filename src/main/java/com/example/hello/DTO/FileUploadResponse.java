package com.example.hello.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * ✅ 업로드 성공 후 클라이언트로 반환되는 응답용 DTO
 */
@Data
@AllArgsConstructor
public class FileUploadResponse {
    private String fileName;
    private String fileUrl;
    private String fileType;
    private long size;
}
