package com.example.wplace_springboot.repo;

import com.example.wplace_springboot.entity.Board;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BoardRepository extends JpaRepository<Board, Long> {
    Optional<Board> findByName(String name);
    boolean existsByName(String name);
}
