package com.example.wplace_springboot.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "users")
public class User {

  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "google_id", length = 64, unique = true)
  private String googleId;

  @Column(name = "display_name", length = 100)
  private String displayName;

  @Column(name = "avatar_url", length = 255)
  private String avatarUrl;

  @Column(name = "username", length = 80, nullable = false, unique = true)
  private String username;

  @Column(name = "created_at", nullable = false, updatable = false, insertable = false)
  private Instant createdAt;

  // getters/setters
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public String getGoogleId() { return googleId; }
  public void setGoogleId(String googleId) { this.googleId = googleId; }

  public String getDisplayName() { return displayName; }
  public void setDisplayName(String displayName) { this.displayName = displayName; }

  public String getAvatarUrl() { return avatarUrl; }
  public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }

  public String getUsername() { return username; }
  public void setUsername(String username) { this.username = username; }

  public Instant getCreatedAt() { return createdAt; }
  public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
