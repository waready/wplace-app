package com.example.wplace_springboot.service;

import com.example.wplace_springboot.entity.Board;
import com.example.wplace_springboot.repo.BoardRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BoardService {

    private final BoardRepository boardRepository;

    public BoardService(BoardRepository boardRepository) {
        this.boardRepository = boardRepository;
    }

    @Transactional(readOnly = true)
    public List<Board> list() {
        return boardRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Board getOrThrow(Long id) {
        return boardRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Board no encontrado"));
    }

    @Transactional
    public Board create(String name) {
        Board b = new Board();
        b.setName(name);
        return boardRepository.save(b);
    }
}
