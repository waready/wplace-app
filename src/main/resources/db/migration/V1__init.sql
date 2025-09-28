-- Flyway V1: esquema inicial
-- Requiere MySQL 8+ (InnoDB, utf8mb4)

-- Opcional: ajusta el schema/charset/engine si lo necesitas a nivel de BD
-- CREATE SCHEMA IF NOT EXISTS wplace DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;

-- USERS
CREATE TABLE IF NOT EXISTS users (
  id           BIGINT PRIMARY KEY AUTO_INCREMENT,
  google_id    VARCHAR(64) UNIQUE,
  display_name VARCHAR(100),
  avatar_url   VARCHAR(255),
  created_at   TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- BOARDS
CREATE TABLE IF NOT EXISTS boards (
  id         BIGINT PRIMARY KEY AUTO_INCREMENT,
  name       VARCHAR(100) NOT NULL,
  zoom       INT NOT NULL,
  palette    JSON NOT NULL,
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- TILES
CREATE TABLE IF NOT EXISTS tiles (
  id       BIGINT PRIMARY KEY AUTO_INCREMENT,
  board_id BIGINT NOT NULL,
  z        INT NOT NULL,
  x        INT NOT NULL,
  y        INT NOT NULL,
  CONSTRAINT uq_tile UNIQUE (board_id, z, x, y),
  CONSTRAINT fk_tiles_board
    FOREIGN KEY (board_id) REFERENCES boards(id)
    ON UPDATE CASCADE ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- PIXELS
CREATE TABLE IF NOT EXISTS pixels (
  id         BIGINT PRIMARY KEY AUTO_INCREMENT,
  tile_id    BIGINT NOT NULL,
  px         INT NOT NULL,
  py         INT NOT NULL,
  color_idx  SMALLINT NOT NULL,
  placed_by  BIGINT,
  placed_at  TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT uq_pixel UNIQUE (tile_id, px, py),
  CONSTRAINT fk_pixels_tile
    FOREIGN KEY (tile_id) REFERENCES tiles(id)
    ON UPDATE CASCADE ON DELETE CASCADE,
  CONSTRAINT fk_pixels_user
    FOREIGN KEY (placed_by) REFERENCES users(id)
    ON UPDATE CASCADE ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- PLACEMENTS (auditoría)
CREATE TABLE IF NOT EXISTS placements (
  id            BIGINT PRIMARY KEY AUTO_INCREMENT,
  pixel_id      BIGINT NOT NULL,
  old_color_idx SMALLINT,
  new_color_idx SMALLINT NOT NULL,
  user_id       BIGINT NOT NULL,
  created_at    TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_placements_pixel
    FOREIGN KEY (pixel_id) REFERENCES pixels(id)
    ON UPDATE CASCADE ON DELETE CASCADE,
  CONSTRAINT fk_placements_user
    FOREIGN KEY (user_id) REFERENCES users(id)
    ON UPDATE CASCADE ON DELETE RESTRICT,
  INDEX idx_place_tile_time (pixel_id, created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Índices útiles (opcionales pero recomendados)
CREATE INDEX IF NOT EXISTS idx_tiles_board ON tiles(board_id);
CREATE INDEX IF NOT EXISTS idx_pixels_tile ON pixels(tile_id);
CREATE INDEX IF NOT EXISTS idx_pixels_placed_by ON pixels(placed_by);
CREATE INDEX IF NOT EXISTS idx_users_google_id ON users(google_id);
