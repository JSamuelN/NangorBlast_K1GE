/*
 * NIM  : 18225045
 * Nama : Tristan Anthony Wijaya
 */
package nangorblast.model.powerup;

public enum PowerUpType {
    BOMB_UP('+'), FIRE_UP('f'), SPEED_UP('s'), REMOTE_DETONATOR('r'), HEART('h');

    private final char symbol;

    PowerUpType(char symbol) {
        this.symbol = symbol;
    }

    public char symbol() {
        return symbol;
    }
}
