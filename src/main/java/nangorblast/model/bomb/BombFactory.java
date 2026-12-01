/*
 * NIM  : 18225117
 * Nama : Omerio Orlando Manalu
 */
package nangorblast.model.bomb;

import nangorblast.model.entity.Player;
import nangorblast.util.Position;

/**
 * Pembuat objek bomb berdasarkan jenisnya (Factory).
 *
 * <p>{@link BombManager} tidak memakai {@code new NormalBomb(...)} dan kawan-kawan,
 * melainkan meminta objek jadi ke factory. Menambah jenis bomb baru cukup dengan
 * mendaftarkan pembuatnya di {@link StandardBombFactory}, tanpa mengubah BombManager.
 */
public interface BombFactory {

    /**
     * Membuat bomb sesuai jenis yang dipilih player.
     *
     * @param playerBlastRange blastRange player saat bomb dipasang
     */
    Bomb create(BombType type, Position position, Player owner, int playerBlastRange);

    /** Fungsi pembuat satu jenis bomb. */
    @FunctionalInterface
    interface Creator {
        Bomb create(Position position, Player owner, int playerBlastRange);
    }
}
