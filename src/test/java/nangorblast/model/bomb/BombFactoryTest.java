/*
 * NIM  : 18225117
 * Nama : Omerio Orlando Manalu
 */
package nangorblast.model.bomb;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import org.junit.jupiter.api.Test;

import nangorblast.model.entity.Player;
import nangorblast.util.Position;

class BombFactoryTest {

    private static final Position POSITION = new Position(1, 1);

    private final StandardBombFactory factory = new StandardBombFactory();
    private final Player player = new Player(POSITION);

    @Test
    void membuatJenisBombSesuaiPermintaan() {
        assertInstanceOf(NormalBomb.class, factory.create(BombType.NORMAL, POSITION, player, 1));
        assertInstanceOf(PumpedBomb.class, factory.create(BombType.PUMPED, POSITION, player, 1));
        assertInstanceOf(RemoteBomb.class, factory.create(BombType.REMOTE, POSITION, player, 1));
    }

    @Test
    void bomYangDibuatMemakaiAturanJenisnya() {
        Bomb normal = factory.create(BombType.NORMAL, POSITION, player, 2);
        Bomb pumped = factory.create(BombType.PUMPED, POSITION, player, 2);
        Bomb remote = factory.create(BombType.REMOTE, POSITION, player, 2);

        assertEquals(3.0, normal.getRemainingFuseSeconds());
        assertEquals(4.5, pumped.getRemainingFuseSeconds());
        assertEquals(4, pumped.getBlastRange());
        assertEquals(2, normal.getBlastRange());
        assertFalse(remote.hasFuse());
    }

    @Test
    void jenisBaruBisaDidaftarkanTanpaMengubahManager() {
        factory.register(BombType.NORMAL, RemoteBomb::new);

        Bomb bomb = factory.create(BombType.NORMAL, POSITION, player, 2);

        assertInstanceOf(RemoteBomb.class, bomb);
        assertEquals(BombType.REMOTE, bomb.getType());
    }
}
