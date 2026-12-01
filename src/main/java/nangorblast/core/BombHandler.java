/*
 * NIM  : 18225117
 * Nama : Omerio Orlando Manalu
 */
package nangorblast.core;

import nangorblast.model.entity.Player;

/**
 * Titik sambung GameEngine ke modul bomb (F02, dipasang lewat
 * {@code GameEngine#setBombHandler(BombHandler)}).
 */
public interface BombHandler {

    /**
     * Memasang bomb jenis yang sedang dipilih player pada tile player, bila kapasitas
     * masih tersedia dan tile dapat ditempati bomb (F02.3.1).
     */
    void placeBomb(Player player);

    /**
     * Meledakkan seluruh Remote Bomb aktif milik player (F02.3.3).
     */
    void detonateAll(Player player);
}
