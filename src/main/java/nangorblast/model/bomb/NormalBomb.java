/*
 * NIM  : 18225117
 * Nama : Omerio Orlando Manalu
 */
package nangorblast.model.bomb;

import nangorblast.model.entity.Player;
import nangorblast.util.Position;

/**
 * Normal Bomb, fuse 3 detik dan jangkauan mengikuti blastRange player (F02.2.1).
 */
public class NormalBomb extends Bomb {

    public NormalBomb(Position position, Player owner, int playerBlastRange) {
        super(position, owner, BombType.NORMAL, playerBlastRange, NORMAL_FUSE_SECONDS);
    }
}
