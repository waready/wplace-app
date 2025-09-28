package com.example.wplace_springboot.controller;

import com.example.wplace_springboot.entity.Pixel;
import com.example.wplace_springboot.entity.Tile;
import com.example.wplace_springboot.repo.PixelRepo;
import com.example.wplace_springboot.repo.TileRepo;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@RestController
@RequestMapping("/api/boards/{boardId}/tiles")
public class TileController {

    private final TileRepo tileRepo;
    private final PixelRepo pixelRepo;

    public TileController(TileRepo tileRepo, PixelRepo pixelRepo) {
        this.tileRepo = tileRepo;
        this.pixelRepo = pixelRepo;
    }

    // GET /api/boards/{boardId}/tiles/{z}/{x}/{y}
    // Devuelve info del tile y sus píxeles
    @GetMapping("/{z}/{x}/{y}")
    public TileWithPixelsResponse getTile(
            @PathVariable Long boardId,
            @PathVariable int z,
            @PathVariable int x,
            @PathVariable int y
    ) {
        Tile tile = tileRepo.findByBoard_IdAndZAndXAndY(boardId, z, x, y)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Tile no encontrado"));

        List<Pixel> pixels = pixelRepo.findByTile_Id(tile.getId());
        return TileWithPixelsResponse.from(tile, pixels);
    }

    // DTOs de respuesta
    public record TileWithPixelsResponse(Long id, int z, int x, int y, List<PixelDTO> pixels) {
        static TileWithPixelsResponse from(Tile t, List<Pixel> pxs) {
            return new TileWithPixelsResponse(
                    t.getId(), t.getZ(), t.getX(), t.getY(),
                    pxs.stream().map(PixelDTO::from).toList()
            );
        }
    }

    public record PixelDTO(Long id, int px, int py, int colorIdx, Long placedByUserId) {
        static PixelDTO from(Pixel p) {
            Long uid = (p.getPlacedBy() != null) ? p.getPlacedBy().getId() : null;
            return new PixelDTO(p.getId(), p.getPx(), p.getPy(), p.getColorIdx(), uid);
        }
    }
}
