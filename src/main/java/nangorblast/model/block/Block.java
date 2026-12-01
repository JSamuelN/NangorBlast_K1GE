/*
 * NIM  : 18225117
 * Nama : Omerio Orlando Manalu
 */
package nangorblast.model.block;

import java.util.Objects;

import nangorblast.util.Position;

/**
 * Induk block map (F04).
 *
 * <p>Block hancur ketika menerima ledakan; {@code active} menjadi false dan map
 * melepas block tersebut dari tile.
 */
public abstract class Block {

    private final Position position;
    private boolean active = true;

    protected Block(Position position) {
        this.position = Objects.requireNonNull(position);
    }

    /** Dipanggil map saat block terkena ledakan yang cukup untuk menghancurkannya. */
    public void onExplode() {
        active = false;
    }

    public final Position getPosition() {
        return position;
    }

    public final boolean isActive() {
        return active;
    }
}
