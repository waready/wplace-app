package com.example.wplace_springboot.service;

import com.example.wplace_springboot.entity.Pixel;
import com.example.wplace_springboot.entity.Tile;
import com.example.wplace_springboot.repo.PixelRepo;
import com.example.wplace_springboot.repo.TileRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TileService {
    private final TileRepo tileRepo;
    private final PixelRepo pixelRepo;

    public TileService(TileRepo tileRepo, PixelRepo pixelRepo) {
        this.tileRepo = tileRepo;
        this.pixelRepo = pixelRepo;
    }

    @Transactional(readOnly = true)
    public List<Tile> listTilesByBoard(Long boardId) {
        return tileRepo.findByBoard_Id(boardId);
    }

    @Transactional(readOnly = true)
    public List<Pixel> getPixelsForTile(Long tileId) {
        return pixelRepo.findByTile_Id(tileId);
    }
}
