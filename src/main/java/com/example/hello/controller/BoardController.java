package com.example.hello.controller;

import com.example.hello.entity.Board;
import com.example.hello.repository.BoardRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/boards")
public class BoardController {

    private final BoardRepository boardRepository;

    public BoardController(BoardRepository boardRepository) {
        this.boardRepository = boardRepository;
    }

    // ✅ 전체 조회
    @GetMapping
    public List<Board> getAllBoards() {
        return boardRepository.findAll();
    }

    // ✅ 단일 조회
    @GetMapping("/{id}")
    public ResponseEntity<Board> getBoardById(@PathVariable Long id) {
        return boardRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new RuntimeException("게시글을 찾을 수 없습니다."));
    }

    // ✅ 등록
    @PostMapping
    public ResponseEntity<Board> createBoard(@RequestBody Board board) {

        // writer 값이 없을 경우 기본값 지정
        if (board.getWriter() == null || board.getWriter().isBlank()) {
            board.setWriter("익명");
        }

        Board saved = boardRepository.save(board);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // ✅ 수정
    @PutMapping("/{id}")
    public ResponseEntity<Board> updateBoard(@PathVariable Long id, @RequestBody Board boardDetails) {
        Board board = boardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("수정할 게시글을 찾을 수 없습니다."));

        board.setTitle(boardDetails.getTitle());
        board.setContent(boardDetails.getContent());
        board.setWriter(boardDetails.getWriter());

        Board updated = boardRepository.save(board);
        return ResponseEntity.ok(updated);
    }

    // ✅ 삭제
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBoard(@PathVariable Long id) {
        Board board = boardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("삭제할 게시글을 찾을 수 없습니다."));

        boardRepository.delete(board);
        return ResponseEntity.noContent().build();
    }
}
