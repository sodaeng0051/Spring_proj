package com.example.hello.exception;

/**
 * ✅ 파일 저장 중 오류가 발생했을 때 던지는 예외 클래스
 */
public class FileStorageException extends RuntimeException {
    public FileStorageException(String message) {
        super(message);
    }

    public FileStorageException(String message, Throwable cause) {
        super(message, cause);
    }
}
