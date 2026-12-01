/*
 * NIM  : 18225117
 * Nama : Omerio Orlando Manalu
 */
package nangorblast.model.bomb;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Path;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import nangorblast.config.MapData;
import nangorblast.config.MapLoader;
import nangorblast.model.entity.Player;
import nangorblast.model.map.GameMap;

/** Uji sambungan BombManager ke GameMap asli White Glacier (F02 + F00/F07). */
class BombGameMapTest {

    private static final Path MAP = Path.of("config/maps/white_glacier.txt");

    private GameMap map;
    private Player player;
    private BombManager manager;

    @BeforeEach
    void setUp() throws Exception {
        MapData data = new MapLoader().load(MAP);
        map = GameMap.spawnFrom(data);
        player = map.getPlayer();
        manager = new BombManager(map);
    }

    @Test
    void bombTerdaftarDiMapDanMelepasKapasitasSetelahMeledak() {
        manager.placeBomb(player);

        assertEquals(1, map.getBombs().size());
        Bomb bomb = map.getBombs().get(0);
        assertEquals(player.getPosition(), bomb.getPosition());
        assertEquals(1, player.getActiveBombs());

        bomb.update(3_000);

        assertTrue(map.getBombs().isEmpty());
        assertEquals(0, player.getActiveBombs());
    }

    @Test
    void remoteBombTerpasangDanBisaDiledakkanManual() {
        player.applyPowerUp(nangorblast.model.powerup.PowerUpType.REMOTE_DETONATOR);
        player.selectBomb(BombType.REMOTE);
        manager.placeBomb(player);

        Bomb bomb = map.getBombs().get(0);
        bomb.update(10_000);
        assertFalse(bomb.hasExploded());

        manager.detonateAll(player);

        assertTrue(bomb.hasExploded());
        assertTrue(map.getBombs().isEmpty());
    }
}
