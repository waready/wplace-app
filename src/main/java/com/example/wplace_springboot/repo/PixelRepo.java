package com.example.wplace_springboot.repo;

import com.example.wplace_springboot.entity.Pixel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PixelRepo extends JpaRepository<Pixel, Long> {
    Optional<Pixel> findByTile_IdAndPxAndPy(Long tileId, int px, int py);
    List<Pixel> findByTile_Id(Long tileId);
}
