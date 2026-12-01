/*
 * NIM  : 18225045
 * Nama : Tristan Anthony Wijaya
 */
package nangorblast.model.powerup;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.random.RandomGenerator;
import nangorblast.model.map.GameMap;
import nangorblast.util.Position;

/** Pengundian dan pickup untuk satu sesi, dipanggil pada game-loop. */
public final class PowerUpService {
    private static final double DROP_CHANCE = 0.30;
    private static final PowerUpType[] TYPES = PowerUpType.values();

    private final GameMap map;
    private final RandomGenerator random;
    private final Consumer<PowerUpType> playerEffect;
    private final Runnable collectedEvent;
    private final Map<Position, PowerUp> available = new LinkedHashMap<>();
    private final Set<Position> rolled = new HashSet<>();
    private PowerUp guaranteedRemote;

    public PowerUpService(GameMap map, RandomGenerator random,
                          Consumer<PowerUpType> playerEffect, Runnable collectedEvent) {
        this.map = Objects.requireNonNull(map);
        this.random = Objects.requireNonNull(random);
        this.playerEffect = Objects.requireNonNull(playerEffect);
        this.collectedEvent = Objects.requireNonNull(collectedEvent);
    }

    public List<PowerUp> available() {
        return List.copyOf(available.values());
    }

    public Optional<PowerUp> at(Position position) {
        return Optional.ofNullable(available.get(position));
    }

    public Map<Position, Character> overlay() {
        Map<Position, Character> symbols = new LinkedHashMap<>();
        available.forEach((position, item) -> symbols.put(position, item.getType().symbol()));
        return Map.copyOf(symbols);
    }

    public PowerUp ensureGuaranteedRemote() {
        if (guaranteedRemote == null) {
            Position position = map.reachableRemoteTile().orElseThrow(() ->
                    new IllegalStateException("Tidak ada lantai terjangkau untuk Remote Detonator"));
            guaranteedRemote = spawn(position, PowerUpType.REMOTE_DETONATOR);
        }
        return guaranteedRemote;
    }

    /** D sudah dihapus dari grid ketika GameMap memanggil method ini. */
    public Optional<PowerUp> onDestructibleBlockDestroyed(Position position) {
        if (!map.isDestructibleSite(position) || !map.isWalkable(position)
                || !rolled.add(position) || random.nextDouble() >= DROP_CHANCE) {
            return Optional.empty();
        }

        PowerUpType type = TYPES[random.nextInt(TYPES.length)];
        return Optional.of(spawn(position, type));
    }

    /** Hanya GameEngine yang melaporkan posisi Player setelah berhasil masuk tile. */
    public Optional<PowerUpType> onPlayerEntered(Position position) {
        if (!map.getPlayer().isActive() || !map.getPlayer().getPosition().equals(position)) {
            return Optional.empty();
        }

        PowerUp item = available.get(position);
        if (item == null || !item.applyTo(playerEffect)) {
            return Optional.empty();
        }

        available.remove(position);
        collectedEvent.run();
        return Optional.of(item.getType());
    }

    private PowerUp spawn(Position position, PowerUpType type) {
        PowerUp item = new PowerUp(position, type);
        available.put(position, item);
        return item;
    }
}
