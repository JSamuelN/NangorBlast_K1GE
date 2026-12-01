/*
 * NIM  : 18225045
 * Nama : Tristan Anthony Wijaya
 */
package nangorblast.model.map;

/** Terrain dan simbol yang digunakan White Glacier. */
public enum TileType {
    FLOOR('.'), WALL('#'), DESTRUCTIBLE('D'), ICE('I'), EXIT('X');

    private final char symbol;

    TileType(char symbol) {
        this.symbol = symbol;
    }

    public char symbol() {
        return symbol;
    }

    public static TileType fromSymbol(char symbol) {
        return switch (symbol) {
            case '.', 'P', 'E', 'B' -> FLOOR;
            case '#' -> WALL;
            case 'D' -> DESTRUCTIBLE;
            case 'I' -> ICE;
            case 'X' -> EXIT;
            default -> throw new IllegalArgumentException("Simbol map tidak valid: " + symbol);
        };
    }
}
