package com.example.hello.service;

import com.example.hello.entity.FileEntity;
import com.example.hello.exception.FileStorageException;
import com.example.hello.repository.FileRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.Objects;

/**
 * ✅ FileStorageService
 * - 파일을 실제 서버 폴더에 저장하고, DB에 정보 기록
 */
@Service
public class FileStorageService {

    private final Path fileStorageLocation;
    private final FileRepository fileRepository;

    public FileStorageService(@Value("${file.upload-dir}") String uploadDir, FileRepository fileRepository) {
        this.fileRepository = fileRepository;
        this.fileStorageLocation = Paths.get(uploadDir).toAbsolutePath().normalize();

        try {
            Files.createDirectories(this.fileStorageLocation); // uploads 폴더 생성
        } catch (Exception ex) {
            throw new FileStorageException("업로드 디렉토리를 생성할 수 없습니다.", ex);
        }
    }

    public FileEntity storeFile(MultipartFile file) {
        String fileName = StringUtils.cleanPath(Objects.requireNonNull(file.getOriginalFilename()));

        try {
            if (fileName.contains("..")) {
                throw new FileStorageException("잘못된 파일명입니다: " + fileName);
            }

            Path targetLocation = this.fileStorageLocation.resolve(fileName);
            Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);

            String fileUrl = "/uploads/" + fileName;

            FileEntity fileEntity = FileEntity.builder()
                    .fileName(fileName)
                    .fileUrl(fileUrl)
                    .fileType(file.getContentType())
                    .fileSize(file.getSize())
                    .build();

            return fileRepository.save(fileEntity);
        } catch (IOException ex) {
            throw new FileStorageException("파일을 저장할 수 없습니다: " + fileName, ex);
        }
    }
}
