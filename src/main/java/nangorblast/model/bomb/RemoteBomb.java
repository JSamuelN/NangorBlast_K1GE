/*
 * NIM  : 18225117
 * Nama : Omerio Orlando Manalu
 */
package nangorblast.model.bomb;

import nangorblast.model.entity.Player;
import nangorblast.util.Position;

/**
 * Remote Bomb, tidak meledak berdasarkan fuse dan hanya dipicu lewat perintah
 * DETONATE (F02.2.3). Jangkauannya mengikuti blastRange player.
 */
public class RemoteBomb extends Bomb {

    public RemoteBomb(Position position, Player owner, int playerBlastRange) {
        super(position, owner, BombType.REMOTE, playerBlastRange, Double.POSITIVE_INFINITY);
    }
}
