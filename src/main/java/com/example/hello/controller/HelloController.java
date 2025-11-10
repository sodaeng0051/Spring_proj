//package com.example.hello.controller;
//
//import com.example.hello.entity.Board;
//import com.example.hello.repository.BoardRepository;
//import org.springframework.web.bind.annotation.*;
//import java.util.List;
//
///**
// * @RestController
// * → REST API 요청을 처리하는 컨트롤러
// * → return값이 자동으로 JSON 형태로 변환되어 응답
// */
//@RestController
//@RequestMapping("/api/boards") // 모든 주소 앞에 /api/boards 자동 추가
//public class HelloController {
//
//    private final BoardRepository boardRepository;
//
//    /**
//     * 생성자 주입 (Constructor Injection)
//     * → 스프링이 BoardRepository 객체를 자동으로 넣어줌 (DI)
//     */
//    public HelloController(BoardRepository boardRepository) {
//        this.boardRepository = boardRepository;
//    }
//
//    /** 전체 글 조회 (Read All) */
//    @GetMapping
//    public List<Board> getAllBoards() {
//        return boardRepository.findAll();
//    }
//
//    /** 새 글 작성 (Create) */
//    @PostMapping
//    public Board createBoard(@RequestBody Board board) {
//        return boardRepository.save(board);
//    }
//
//    /** 글 상세 조회 (Read One) */
//    @GetMapping("/{id}")
//    public Board getBoard(@PathVariable Long id) {
//        return boardRepository.findById(id).orElseThrow();
//    }
//
//    /** 글 수정 (Update) */
//    @PutMapping("/{id}")
//    public Board updateBoard(@PathVariable Long id, @RequestBody Board updated) {
//        Board board = boardRepository.findById(id).orElseThrow();
//        board.setTitle(updated.getTitle());
//        board.setContent(updated.getContent());
//        return boardRepository.save(board);
//    }
//
//    /** 글 삭제 (Delete) */
//    @DeleteMapping("/{id}")
//    public void deleteBoard(@PathVariable Long id) {
//        boardRepository.deleteById(id);
//    }
//}
