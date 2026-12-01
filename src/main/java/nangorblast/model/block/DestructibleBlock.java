/*
 * NIM  : 18225117
 * Nama : Omerio Orlando Manalu
 */
package nangorblast.model.block;

import nangorblast.util.Position;

/**
 * Block yang bisa dihancurkan ledakan dan berpeluang menjatuhkan Power-Up
 * (F04.2.2, F06.3).
 */
public class DestructibleBlock extends Block {

    public DestructibleBlock(Position position) {
        super(position);
    }
}
