package com.example.wplace_springboot.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(
  name = "pixels",
  uniqueConstraints = @UniqueConstraint(name = "uq_pixel", columnNames = {"tile_id","px","py"})
)
public class Pixel {

  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional = false, fetch = FetchType.LAZY)
  @JoinColumn(name = "tile_id", nullable = false)
  private Tile tile;

  @Column(nullable = false) private int px;
  @Column(nullable = false) private int py;

  @Column(name = "color_idx", nullable = false)
  private short colorIdx;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "placed_by") // <-- coincide con DDL
  private User placedBy;

  @Column(name = "placed_at", nullable = false, insertable = false)
  private Instant placedAt;

  // getters/setters
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public Tile getTile() { return tile; }
  public void setTile(Tile tile) { this.tile = tile; }

  public int getPx() { return px; }
  public void setPx(int px) { this.px = px; }

  public int getPy() { return py; }
  public void setPy(int py) { this.py = py; }

  public short getColorIdx() { return colorIdx; }
  public void setColorIdx(short colorIdx) { this.colorIdx = colorIdx; }

  public User getPlacedBy() { return placedBy; }
  public void setPlacedBy(User placedBy) { this.placedBy = placedBy; }

  public Instant getPlacedAt() { return placedAt; }
  public void setPlacedAt(Instant placedAt) { this.placedAt = placedAt; }
}
