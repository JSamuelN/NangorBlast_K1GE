/*
 * NIM  : 18225117
 * Nama : Omerio Orlando Manalu
 */
package nangorblast.model.bomb;

import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

import nangorblast.core.BombHandler;
import nangorblast.model.entity.Player;
import nangorblast.util.Position;

/**
 * Implementasi {@link BombHandler} (F02.3): pemasangan bomb, perintah DETONATE,
 * dan pengembalian kapasitas bomb ke player.
 *
 * <p>Semua method harus dipanggil dari game-loop. Modul F03 memasang listener lewat
 * {@link #setExplosionListener(Consumer)} untuk menghitung area Explosion; rantai
 * ledakan terjadi saat F03 memanggil {@link Bomb#trigger()} pada bomb lain yang
 * berada di area ledakan.
 */
public final class BombManager implements BombHandler {

    private final BombField field;
    private Consumer<Bomb> explosionListener = bomb -> { };

    public BombManager(BombField field) {
        this.field = Objects.requireNonNull(field);
    }

    /** Dipanggil sekali per bomb yang meledak, setelah kapasitas player dikembalikan. */
    public void setExplosionListener(Consumer<Bomb> listener) {
        explosionListener = Objects.requireNonNull(listener);
    }

    @Override
    public void placeBomb(Player player) {
        Objects.requireNonNull(player);
        if (!player.isActive() || !player.canPlaceBomb()) {
            return;
        }

        Position position = player.getPosition();
        BombType type = player.getSelectedBomb();
        if (type == BombType.REMOTE && !player.isRemoteUnlocked()) {
            return;
        }
        if (!field.canEnter(position)) {
            return;
        }

        Bomb bomb = switch (type) {
            case NORMAL -> new NormalBomb(position, player, player.getBlastRange());
            case PUMPED -> new PumpedBomb(position, player, player.getBlastRange());
            case REMOTE -> new RemoteBomb(position, player, player.getBlastRange());
        };
        bomb.setExplosionListener(this::onExploded);
        if (!field.addBomb(position, bomb)) {
            return;
        }
        player.onBombPlaced();
    }

    @Override
    public void detonateAll(Player player) {
        Objects.requireNonNull(player);
        for (Bomb bomb : List.copyOf(field.getBombs())) {
            if (bomb.getOwner() == player && bomb.getType() == BombType.REMOTE) {
                bomb.trigger();
            }
        }
    }

    private void onExploded(Bomb bomb) {
        field.removeBomb(bomb.getPosition());
        bomb.getOwner().onBombExploded();
        explosionListener.accept(bomb);
    }
}
