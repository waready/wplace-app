package com.example.wplace_springboot.service;

import com.example.wplace_springboot.entity.Board;
import com.example.wplace_springboot.entity.Pixel;
import com.example.wplace_springboot.entity.Placement;
import com.example.wplace_springboot.entity.Tile;
import com.example.wplace_springboot.entity.User;
import com.example.wplace_springboot.repo.PixelRepo;
import com.example.wplace_springboot.repo.PlacementRepo;
import com.example.wplace_springboot.repo.TileRepo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
public class PixelService {

    private final TileRepo tileRepo;
    private final PixelRepo pixelRepo;
    private final PlacementRepo placementRepo;
    private final SimpMessagingTemplate broker;

    public PixelService(TileRepo tileRepo,
                        PixelRepo pixelRepo,
                        PlacementRepo placementRepo,
                        SimpMessagingTemplate broker) {
        this.tileRepo = tileRepo;
        this.pixelRepo = pixelRepo;
        this.placementRepo = placementRepo;
        this.broker = broker;
    }

    @Transactional
    public void placePixel(Board board, int z, int x, int y, int px, int py, int colorIdx, User user) {

        // 1) obtener o crear tile
        Tile tile = tileRepo.findByBoard_IdAndZAndXAndY(board.getId(), z, x, y)
                .orElseGet(() -> {
                    Tile t = new Tile();
                    t.setBoard(board);
                    t.setZ(z); t.setX(x); t.setY(y);
                    return tileRepo.save(t);
                });

        // 2) buscar o crear pixel
        Pixel pixel = pixelRepo.findByTile_IdAndPxAndPy(tile.getId(), px, py)
                .orElseGet(() -> {
                    Pixel p = new Pixel();
                    p.setTile(tile);
                    p.setPx(px);
                    p.setPy(py);
                    p.setColorIdx((short) 0); // default como short
                    return p;
                });

        // --- CONVERSIÓN A SHORT (evita el error que ves) ---
        if (colorIdx < Short.MIN_VALUE || colorIdx > Short.MAX_VALUE) {
            throw new IllegalArgumentException("colorIdx fuera de rango para short: " + colorIdx);
        }
        short newColor = (short) colorIdx;
        short old = pixel.getColorIdx(); // asumiendo getter devuelve short

        pixel.setColorIdx(newColor);
        pixel.setPlacedBy(user);
        pixel.setPlacedAt(Instant.now());
        pixel = pixelRepo.save(pixel);

        // 3) auditar placement (campos short también)
        Placement placement = new Placement();
        placement.setPixel(pixel);
        placement.setOldColorIdx(old);
        placement.setNewColorIdx(newColor);
        placement.setUser(user);
        placement.setCreatedAt(Instant.now());
        placementRepo.save(placement);

        // 4) notificar por WS
        String dest = "/topic/boards/" + board.getId() + "/tiles/" + z + "/" + x + "/" + y;
        broker.convertAndSend(dest, new PixelPlacedDTO(px, py, newColor, user != null ? user.getId() : null));
    }

    // Nota: userId y px/py siguen siendo int/Long, pero colorIdx ahora es short en el DTO.
    public record PixelPlacedDTO(int px, int py, short colorIdx, Long userId) {}
}
