package com.example.wplace_springboot.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "boards")
public class Board {

  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, length = 100)
  private String name;

  @Column(nullable = false)
  private int zoom;

  // Si usas MySQL: columnDefinition="json". Como tipo Java, String va bien.
  @Column(nullable = false, columnDefinition = "json")
  private String palette;

  @Column(name = "created_at", nullable = false, updatable = false, insertable = false)
  private Instant createdAt;

  // getters/setters
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public String getName() { return name; }
  public void setName(String name) { this.name = name; }

  public int getZoom() { return zoom; }
  public void setZoom(int zoom) { this.zoom = zoom; }

  public String getPalette() { return palette; }
  public void setPalette(String palette) { this.palette = palette; }

  public Instant getCreatedAt() { return createdAt; }
  public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
