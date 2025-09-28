package com.example.wplace_springboot.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "placements", indexes = {
  @Index(name = "idx_place_tile_time", columnList = "pixel_id, created_at")
})
public class Placement {

  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional = false, fetch = FetchType.LAZY)
  @JoinColumn(name = "pixel_id", nullable = false)
  private Pixel pixel;

  @Column(name = "old_color_idx")
  private Short oldColorIdx;

  @Column(name = "new_color_idx", nullable = false)
  private short newColorIdx;

  @ManyToOne(optional = false, fetch = FetchType.LAZY)
  @JoinColumn(name = "user_id", nullable = false)
  private User user;

  @Column(name = "created_at", nullable = false, insertable = false)
  private Instant createdAt;

  // getters/setters
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public Pixel getPixel() { return pixel; }
  public void setPixel(Pixel pixel) { this.pixel = pixel; }

  public Short getOldColorIdx() { return oldColorIdx; }
  public void setOldColorIdx(Short oldColorIdx) { this.oldColorIdx = oldColorIdx; }

  public short getNewColorIdx() { return newColorIdx; }
  public void setNewColorIdx(short newColorIdx) { this.newColorIdx = newColorIdx; }

  public User getUser() { return user; }
  public void setUser(User user) { this.user = user; }

  public Instant getCreatedAt() { return createdAt; }
  public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
