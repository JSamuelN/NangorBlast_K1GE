/*
 * NIM  : 18225045
 * Nama : Tristan Anthony Wijaya
 */
package nangorblast.model.map;

import java.util.Objects;
import nangorblast.model.block.Block;

public final class Tile {
    private final TileType type;
    private Block block;

    public Tile(TileType type) {
        this.type = Objects.requireNonNull(type);
    }

    public TileType getType() {
        return type;
    }

    public Block getBlock() {
        return block;
    }

    public boolean isWalkable() {
        return type != TileType.WALL && type != TileType.DESTRUCTIBLE && block == null;
    }

    public void attachBlock(Block block) {
        if (this.block != null) {
            throw new IllegalStateException("Tile sudah memiliki block");
        }
        this.block = Objects.requireNonNull(block);
    }

}
