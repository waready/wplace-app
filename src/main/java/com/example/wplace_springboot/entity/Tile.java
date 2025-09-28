package com.example.wplace_springboot.entity;

import jakarta.persistence.*;

@Entity
@Table(
  name = "tiles",
  uniqueConstraints = @UniqueConstraint(name = "uq_tile", columnNames = {"board_id","z","x","y"})
)
public class Tile {

  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional = false, fetch = FetchType.LAZY)
  @JoinColumn(name = "board_id", nullable = false)
  private Board board;

  @Column(nullable = false) private int z;
  @Column(nullable = false) private int x;
  @Column(nullable = false) private int y;

  // getters/setters
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public Board getBoard() { return board; }
  public void setBoard(Board board) { this.board = board; }

  public int getZ() { return z; }
  public void setZ(int z) { this.z = z; }

  public int getX() { return x; }
  public void setX(int x) { this.x = x; }

  public int getY() { return y; }
  public void setY(int y) { this.y = y; }
}
