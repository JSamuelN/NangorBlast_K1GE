/*
 * NIM  : 18225117
 * Nama : Omerio Orlando Manalu
 */
package nangorblast.model.bomb;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import org.junit.jupiter.api.Test;

import nangorblast.model.entity.Player;
import nangorblast.model.powerup.PowerUpType;
import nangorblast.util.Position;

class BombManagerTest {

    private static final Position SPAWN = new Position(1, 1);

    private final FakeBombField field = new FakeBombField();
    private final BombManager manager = new BombManager(field);

    @Test
    void memasangBombMengurangiKapasitasPlayer() {
        Player player = new Player(SPAWN);

        manager.placeBomb(player);

        assertEquals(1, field.getBombs().size());
        Bomb bomb = field.getBombs().get(0);
        assertInstanceOf(NormalBomb.class, bomb);
        assertEquals(SPAWN, bomb.getPosition());
        assertSame(player, bomb.getOwner());
        assertEquals(1, player.getActiveBombs());
    }

    @Test
    void kapasitasPenuhMencegahPemasanganBerikutnya() {
        Player player = new Player(SPAWN);

        manager.placeBomb(player);
        manager.placeBomb(player);

        assertEquals(1, field.getBombs().size());
        assertEquals(1, player.getActiveBombs());
    }

    @Test
    void tileTerhalangMembuatPemasanganGagal() {
        Player player = new Player(SPAWN);
        field.blocked.add(SPAWN);

        manager.placeBomb(player);

        assertTrue(field.getBombs().isEmpty());
        assertEquals(0, player.getActiveBombs());
    }

    @Test
    void ledakanMengembalikanKapasitasDanMelepasBomb() {
        Player player = new Player(SPAWN);
        manager.placeBomb(player);
        Bomb bomb = field.getBombs().get(0);

        bomb.update(3_000);

        assertTrue(field.getBombs().isEmpty());
        assertEquals(0, player.getActiveBombs());
    }

    @Test
    void memilihPumpedMenghasilkanPumpedBomb() {
        Player player = new Player(SPAWN);
        assertTrue(player.selectBomb(BombType.PUMPED));

        manager.placeBomb(player);

        Bomb bomb = field.getBombs().get(0);
        assertInstanceOf(PumpedBomb.class, bomb);
        assertEquals(3, bomb.getBlastRange());
    }

    @Test
    void remoteBombBaruBisaDipasangSetelahRemoteDetonator() {
        Player player = new Player(SPAWN);
        assertFalse(player.selectBomb(BombType.REMOTE));

        player.applyPowerUp(PowerUpType.REMOTE_DETONATOR);
        assertTrue(player.selectBomb(BombType.REMOTE));
        manager.placeBomb(player);

        assertInstanceOf(RemoteBomb.class, field.getBombs().get(0));
    }

    @Test
    void detonateAllHanyaMeledakkanRemoteBombMilikPlayer() {
        Player player = new Player(SPAWN);
        player.applyPowerUp(PowerUpType.BOMB_UP);
        player.applyPowerUp(PowerUpType.REMOTE_DETONATOR);

        manager.placeBomb(player);
        Bomb normal = field.getBombs().get(0);

        player.setPosition(new Position(1, 2));
        player.selectBomb(BombType.REMOTE);
        manager.placeBomb(player);
        Bomb remote = field.getBombs().get(1);

        manager.detonateAll(player);

        assertFalse(normal.hasExploded());
        assertTrue(remote.hasExploded());
        assertEquals(1, player.getActiveBombs());
        assertEquals(List.of(normal), field.getBombs());
    }

    @Test
    void listenerDipanggilSekaliSaatBombMeledak() {
        Player player = new Player(SPAWN);
        List<Bomb> exploded = new ArrayList<>();
        manager.addExplosionObserver(exploded::add);
        manager.placeBomb(player);
        Bomb bomb = field.getBombs().get(0);

        bomb.trigger();
        bomb.trigger();

        assertEquals(List.of(bomb), exploded);
    }

    @Test
    void pengamatLedakanMelihatBombYangSudahDilepas() {
        Player player = new Player(SPAWN);
        List<String> state = new ArrayList<>();
        manager.addExplosionObserver(bomb -> state.add(
                field.getBombs().contains(bomb) + "/" + player.getActiveBombs()));
        manager.placeBomb(player);

        field.getBombs().get(0).trigger();

        assertEquals(List.of("false/0"), state);
    }

    /** Map palsu untuk pengujian, meniru kontrak GameMap (F00/F07). */
    private static final class FakeBombField implements BombField {
        private final Map<Position, Bomb> bombs = new HashMap<>();
        private final Set<Position> blocked = new HashSet<>();

        @Override
        public boolean canEnter(Position position) {
            return !blocked.contains(position) && !bombs.containsKey(position);
        }

        @Override
        public boolean addBomb(Position position, Bomb bomb) {
            if (!canEnter(position)) {
                return false;
            }
            bombs.put(position, bomb);
            return true;
        }

        @Override
        public Optional<Bomb> removeBomb(Position position) {
            return Optional.ofNullable(bombs.remove(position));
        }

        @Override
        public List<Bomb> getBombs() {
            return List.copyOf(bombs.values());
        }
    }
}
