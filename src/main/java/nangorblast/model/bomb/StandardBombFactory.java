/*
 * NIM  : 18225117
 * Nama : Omerio Orlando Manalu
 */
package nangorblast.model.bomb;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;

import nangorblast.model.entity.Player;
import nangorblast.util.Position;

/**
 * Factory bawaan untuk ketiga jenis bomb (F02.2).
 *
 * <p>Pembuat disimpan dalam map per {@link BombType}. Pendaftaran lewat
 * {@link #register(BombType, BombFactory.Creator)} membuat penambahan jenis bomb
 * tidak perlu menyentuh {@code BombManager} maupun method pembuatan yang sudah ada.
 */
public final class StandardBombFactory implements BombFactory {

    private final Map<BombType, Creator> creators = new EnumMap<>(BombType.class);

    public StandardBombFactory() {
        register(BombType.NORMAL, NormalBomb::new);
        register(BombType.PUMPED, PumpedBomb::new);
        register(BombType.REMOTE, RemoteBomb::new);
    }

    /** Mendaftarkan atau mengganti pembuat satu jenis bomb. */
    public void register(BombType type, Creator creator) {
        creators.put(Objects.requireNonNull(type), Objects.requireNonNull(creator));
    }

    @Override
    public Bomb create(BombType type, Position position, Player owner, int playerBlastRange) {
        Creator creator = creators.get(Objects.requireNonNull(type));
        if (creator == null) {
            throw new IllegalArgumentException("Jenis bomb belum terdaftar: " + type);
        }
        return creator.create(Objects.requireNonNull(position), Objects.requireNonNull(owner),
                playerBlastRange);
    }
}
