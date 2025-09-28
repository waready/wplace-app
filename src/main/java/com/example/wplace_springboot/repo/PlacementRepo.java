package com.example.wplace_springboot.repo;

import com.example.wplace_springboot.entity.Placement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlacementRepo extends JpaRepository<Placement, Long> {

    // Consultas útiles (opcionales)
    List<Placement> findByPixel_IdOrderByCreatedAtDesc(Long pixelId);
    List<Placement> findByUser_IdOrderByCreatedAtDesc(Long userId);
}
