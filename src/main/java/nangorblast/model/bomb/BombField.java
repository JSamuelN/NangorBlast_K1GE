/*
 * NIM  : 18225117
 * Nama : Omerio Orlando Manalu
 */
package nangorblast.model.bomb;

import java.util.List;
import java.util.Optional;

import nangorblast.util.Position;

/**
 * Bagian map yang dibutuhkan modul bomb (F02).
 *
 * <p>Signature sengaja dibuat sama dengan method {@code nangorblast.model.map.GameMap}
 * (F00/F07): {@code canEnter}, {@code addBomb(Position, Bomb)}, {@code removeBomb(Position)},
 * dan {@code getBombs}. Dengan begitu GameMap cukup ditambah {@code implements BombField}
 * saat integrasi, tanpa adapter tambahan.
 */
public interface BombField {

    /** True bila tile dapat ditempati bomb: dapat dilalui dan tidak ditempati objek penghalang. */
    boolean canEnter(Position position);

    /** Mendaftarkan bomb pada tile; false bila tile sudah ditempati bomb aktif lain. */
    boolean addBomb(Position position, Bomb bomb);

    /** Melepas bomb dari map, misalnya setelah meledak. */
    Optional<Bomb> removeBomb(Position position);

    /** Semua bomb yang sedang aktif di map. */
    List<Bomb> getBombs();
}
