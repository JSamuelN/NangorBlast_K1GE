/*
 * NIM  : 18225097
 * Nama : Fayza Kamilia
 */
package nangorblast.view;

import nangorblast.core.GameSnapshot;

/** Kontrak tampilan. CLI sekarang, GUI (bonus) nanti implement interface ini. */
public interface View {

    /** Menampilkan kondisi permainan terbaru; View hanya membaca snapshot. */
    void render(GameSnapshot snapshot);

    /** Menampilkan pesan singkat (error input, status pause, dan sejenisnya). */
    void showMessage(String message);
}
