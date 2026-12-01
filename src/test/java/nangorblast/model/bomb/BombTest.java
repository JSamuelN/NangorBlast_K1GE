/*
 * NIM  : 18225117
 * Nama : Omerio Orlando Manalu
 */
package nangorblast.model.bomb;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.concurrent.atomic.AtomicInteger;

import org.junit.jupiter.api.Test;

import nangorblast.model.entity.Player;
import nangorblast.util.Position;

class BombTest {

    private static final Position POSITION = new Position(1, 1);

    private static Player player() {
        return new Player(POSITION);
    }

    @Test
    void normalBombMeledakSetelahTigaDetik() {
        Bomb bomb = new NormalBomb(POSITION, player(), 1);

        bomb.update(2_999);
        assertFalse(bomb.hasExploded());
        assertTrue(bomb.isActive());

        bomb.update(1);
        assertTrue(bomb.hasExploded());
        assertFalse(bomb.isActive());
    }

    @Test
    void pumpedBombMeledakSetelahEmpatKomaLimaDetik() {
        Bomb bomb = new PumpedBomb(POSITION, player(), 1);

        bomb.update(4_499);
        assertFalse(bomb.hasExploded());

        bomb.update(1);
        assertTrue(bomb.hasExploded());
    }

    @Test
    void jangkauanNormalMengikutiPlayer() {
        assertEquals(1, new NormalBomb(POSITION, player(), 1).getBlastRange());
        assertEquals(5, new NormalBomb(POSITION, player(), 5).getBlastRange());
    }

    @Test
    void jangkauanPumpedDuaTileLebihJauhDanMaksimumTujuh() {
        assertEquals(3, new PumpedBomb(POSITION, player(), 1).getBlastRange());
        assertEquals(7, new PumpedBomb(POSITION, player(), 5).getBlastRange());
        assertEquals(7, new PumpedBomb(POSITION, player(), 9).getBlastRange());
    }

    @Test
    void remoteBombTidakMeledakKarenaFuse() {
        Bomb bomb = new RemoteBomb(POSITION, player(), 2);
        assertFalse(bomb.hasFuse());

        bomb.update(60_000);
        assertFalse(bomb.hasExploded());

        bomb.trigger();
        assertTrue(bomb.hasExploded());
        assertEquals(2, bomb.getBlastRange());
    }

    @Test
    void bombHanyaMenghasilkanSatuLedakan() {
        AtomicInteger explosions = new AtomicInteger();
        Bomb bomb = new NormalBomb(POSITION, player(), 1);
        bomb.setExplosionListener(ignored -> explosions.incrementAndGet());

        bomb.update(3_000);
        bomb.trigger();
        bomb.update(1_000);

        assertEquals(1, explosions.get());
    }
}
