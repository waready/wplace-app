package com.example.wplace_springboot.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor @AllArgsConstructor
public class PixelEvent {
  private int px;
  private int py;
  private int colorIdx;
  private Long userId;
}
