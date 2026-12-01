/*
 * NIM  : 18225045
 * Nama : Tristan Anthony Wijaya
 */
package nangorblast.model.powerup;

import java.util.Objects;
import java.util.function.Consumer;
import nangorblast.util.Position;

public final class PowerUp {
    private final Position position;
    private final PowerUpType type;
    private boolean active = true;

    public PowerUp(Position position, PowerUpType type) {
        this.position = Objects.requireNonNull(position);
        this.type = Objects.requireNonNull(type);
    }

    public Position getPosition() {
        return position;
    }

    public PowerUpType getType() {
        return type;
    }

    public boolean isActive() {
        return active;
    }

    public boolean applyTo(Consumer<PowerUpType> effect) {
        if (!active) {
            return false;
        }
        effect.accept(type);
        active = false;
        return true;
    }
}
