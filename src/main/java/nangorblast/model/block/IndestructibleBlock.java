/*
 * NIM  : 18225117
 * Nama : Omerio Orlando Manalu
 */
package nangorblast.model.block;

import nangorblast.util.Position;

/**
 * Block yang tidak bisa dihancurkan dan menghentikan ledakan (F04.2.1).
 */
public class IndestructibleBlock extends Block {

    public IndestructibleBlock(Position position) {
        super(position);
    }

    @Override
    public void onExplode() {
        // Tidak hancur oleh ledakan jenis apa pun.
    }
}
