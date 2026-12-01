/*
 * NIM  : 18225117
 * Nama : Omerio Orlando Manalu
 */
package nangorblast.model.bomb;

/**
 * Pengamat ledakan bomb (Observer).
 *
 * <p>Bomb hanya memberi tahu "aku meledak", tanpa tahu siapa yang menangani.
 * {@link BombManager} memakai ini untuk melepas bomb dan mengembalikan kapasitas,
 * sedangkan F03 mendaftarkan pengamat untuk menghitung area Explosion.
 */
@FunctionalInterface
public interface BombObserver {

    /** Dipanggil tepat satu kali saat bomb meledak. */
    void onBombExploded(Bomb bomb);
}
