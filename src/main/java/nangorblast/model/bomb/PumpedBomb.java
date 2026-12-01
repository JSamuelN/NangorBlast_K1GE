/*
 * NIM  : 18225117
 * Nama : Omerio Orlando Manalu
 */
package nangorblast.model.bomb;

import nangorblast.model.entity.Player;
import nangorblast.util.Position;

/**
 * Pumped Bomb, fuse 4,5 detik dan jangkauan dua tile lebih jauh daripada
 * blastRange player, maksimum 7 tile (F02.2.2).
 */
public class PumpedBomb extends Bomb {

    public PumpedBomb(Position position, Player owner, int playerBlastRange) {
        super(position, owner, BombType.PUMPED,
                Math.min(playerBlastRange + PUMPED_RANGE_BONUS, MAX_PUMPED_RANGE),
                PUMPED_FUSE_SECONDS);
    }
}
