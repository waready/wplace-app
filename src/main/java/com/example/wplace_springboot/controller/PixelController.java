package com.example.wplace_springboot.controller;

import com.example.wplace_springboot.entity.Board;
import com.example.wplace_springboot.entity.User;
import com.example.wplace_springboot.service.PixelService;
import com.example.wplace_springboot.repo.BoardRepository;
import com.example.wplace_springboot.repo.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@RestController
@RequestMapping("/api")
public class PixelController {

    private final PixelService pixelService;
    private final BoardRepository boardRepository;
    private final UserRepository userRepository;

    public PixelController(PixelService pixelService,
                           BoardRepository boardRepository,
                           UserRepository userRepository) {
        this.pixelService = pixelService;
        this.boardRepository = boardRepository;
        this.userRepository = userRepository;
    }

    // ✅ COMPATIBLE con tu front: /api/boards/{boardId}/place  (z/x/y en el body)
    @PostMapping("/boards/{boardId}/place")
    public ResponseEntity<PlacedDTO> placeViaBody(@PathVariable Long boardId,
                                                  @RequestBody PlacePixelBody b) {
        Board board = boardRepository.findById(boardId)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Board no encontrado"));
        User user = (b.userId() != null) ? userRepository.findById(b.userId()).orElse(null) : null;
        pixelService.placePixel(board, b.z(), b.x(), b.y(), b.px(), b.py(), b.colorIdx(), user);
        return ResponseEntity.ok(new PlacedDTO(b.px(), b.py(), b.colorIdx(), b.userId()));
    }

    // Alternativo (por si lo usas): /api/boards/{boardId}/tiles/{z}/{x}/{y}/place
    @PostMapping("/boards/{boardId}/tiles/{z}/{x}/{y}/place")
    public ResponseEntity<PlacedDTO> placeViaPath(@PathVariable Long boardId,
                                                  @PathVariable int z,
                                                  @PathVariable int x,
                                                  @PathVariable int y,
                                                  @RequestBody PlacePixel b) {
        Board board = boardRepository.findById(boardId)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Board no encontrado"));
        User user = (b.userId() != null) ? userRepository.findById(b.userId()).orElse(null) : null;
        pixelService.placePixel(board, z, x, y, b.px(), b.py(), b.colorIdx(), user);
        return ResponseEntity.ok(new PlacedDTO(b.px(), b.py(), b.colorIdx(), b.userId()));
    }

    // DTOs
    public record PlacePixelBody(int z, int x, int y, int px, int py, int colorIdx, Long userId) {}
    public record PlacePixel(int px, int py, int colorIdx, Long userId) {}
    public record PlacedDTO(int px, int py, int colorIdx, Long userId) {}
}
