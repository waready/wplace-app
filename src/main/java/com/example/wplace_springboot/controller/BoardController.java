package com.example.wplace_springboot.controller;

import com.example.wplace_springboot.entity.Board;
import com.example.wplace_springboot.repo.BoardRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.net.URI;
import java.util.List;

import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@RestController
@RequestMapping("/api/boards")
public class BoardController {

    private final BoardRepository boardRepository;

    public BoardController(BoardRepository boardRepository) {
        this.boardRepository = boardRepository;
    }

    // GET /api/boards  -> lo usa tu front al iniciar
    @GetMapping
    public List<Board> list() {
        return boardRepository.findAll();
    }

    // GET /api/boards/{id}
    @GetMapping("/{id}")
    public Board get(@PathVariable Long id) {
        return boardRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Board no encontrado"));
    }

    // POST /api/boards
    @PostMapping
    public ResponseEntity<Board> create(@RequestBody CreateBoardRequest body) {
        if (body.name() == null || body.name().isBlank())
            throw new ResponseStatusException(BAD_REQUEST, "name es requerido");
        if (body.zoom() == null)
            throw new ResponseStatusException(BAD_REQUEST, "zoom es requerido");
        if (body.palette() == null || body.palette().isBlank())
            throw new ResponseStatusException(BAD_REQUEST, "palette es requerido");

        Board b = new Board();
        b.setName(body.name());
        b.setZoom(body.zoom());
        b.setPalette(body.palette()); // JSON como String
        Board saved = boardRepository.save(b);
        return ResponseEntity.created(URI.create("/api/boards/" + saved.getId())).body(saved);
    }

    public record CreateBoardRequest(String name, Integer zoom, String palette) {}
}
