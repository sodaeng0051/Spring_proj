package com.example.hello.controller;

import com.example.hello.DTO.FileUploadResponse;
import com.example.hello.entity.FileEntity;
import com.example.hello.service.FileStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

/**
 * ✅ FileUploadController
 * - 클라이언트(HTML, Postman 등)에서 보낸 파일을 받아 처리
 */
@RestController
@RequestMapping("/api/files")
public class FileUploadController {

    @Autowired
    private FileStorageService fileStorageService;

    /**
     * ✅ 파일 업로드 처리 엔드포인트
     * - URL: POST /api/files/upload
     * - form-data 형식으로 전달된 파일을 받아 저장
     */
    @PostMapping("/upload")
    public ResponseEntity<FileUploadResponse> uploadFile(@RequestParam("file") MultipartFile file) {
        FileEntity savedFile = fileStorageService.storeFile(file);

        FileUploadResponse response = new FileUploadResponse(
                savedFile.getFileName(),
                savedFile.getFileUrl(),
                savedFile.getFileType(),
                savedFile.getFileSize()
        );

        return ResponseEntity.ok(response);
    }
}
