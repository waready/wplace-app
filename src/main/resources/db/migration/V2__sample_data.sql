-- User 1 (si ya existe no pasa nada)
INSERT INTO users (id, username, display_name)
VALUES (1, 'demo', 'Usuario Demo')
ON DUPLICATE KEY UPDATE display_name='Usuario Demo';

-- Board 1
INSERT INTO boards (id, name, zoom, palette)
VALUES (1, 'Mundo', 16, '["#000000","#FFFFFF","#FF0000","#00FF00","#0000FF"]')
ON DUPLICATE KEY UPDATE name=VALUES(name), zoom=VALUES(zoom), palette=VALUES(palette);
