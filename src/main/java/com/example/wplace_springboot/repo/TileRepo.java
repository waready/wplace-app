package com.example.wplace_springboot.repo;

import com.example.wplace_springboot.entity.Tile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TileRepo extends JpaRepository<Tile, Long> {

    // Buscar un tile específico por board + z/x/y
    Optional<Tile> findByBoard_IdAndZAndXAndY(Long boardId, int z, int x, int y);

    // 👉 Este es el que te falta
    List<Tile> findByBoard_Id(Long boardId);
}
