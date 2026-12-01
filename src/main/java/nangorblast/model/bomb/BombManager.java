/*
 * NIM  : 18225117
 * Nama : Omerio Orlando Manalu
 */
package nangorblast.model.bomb;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import nangorblast.core.BombHandler;
import nangorblast.model.entity.Player;
import nangorblast.util.Position;

/**
 * Implementasi {@link BombHandler} (F02.3): pemasangan bomb, perintah DETONATE,
 * dan pengembalian kapasitas bomb ke player.
 *
 * <p>Bomb dibuat lewat {@link BombFactory} dan memberi kabar ledakan lewat pola
 * Observer ({@link BombObserver}). Dengan begitu modul ini tidak bergantung pada
 * class konkret jenis bomb maupun pada cara F03 menghitung area Explosion.
 *
 * <p>Semua method harus dipanggil dari game-loop.
 */
public final class BombManager implements BombHandler, BombObserver {

    private final BombField field;
    private final BombFactory factory;
    private final List<BombObserver> observers = new ArrayList<>();

    public BombManager(BombField field) {
        this(field, new StandardBombFactory());
    }

    public BombManager(BombField field, BombFactory factory) {
        this.field = Objects.requireNonNull(field);
        this.factory = Objects.requireNonNull(factory);
    }

    /**
     * Mendaftarkan pengamat ledakan, misalnya pembuat Explosion (F03).
     * Pengamat dipanggil setelah bomb dilepas dari map dan kapasitas player kembali.
     */
    public void addExplosionObserver(BombObserver observer) {
        observers.add(Objects.requireNonNull(observer));
    }

    public void removeExplosionObserver(BombObserver observer) {
        observers.remove(observer);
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

        Bomb bomb = factory.create(type, position, player, player.getBlastRange());
        bomb.addObserver(this);
        observers.forEach(bomb::addObserver);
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

    @Override
    public void onBombExploded(Bomb bomb) {
        field.removeBomb(bomb.getPosition());
        bomb.getOwner().onBombExploded();
    }
}
