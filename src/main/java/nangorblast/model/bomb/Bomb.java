/*
 * NIM  : 18225117
 * Nama : Omerio Orlando Manalu
 */
package nangorblast.model.bomb;

import java.util.Objects;
import java.util.function.Consumer;

import nangorblast.core.Updatable;
import nangorblast.model.entity.Player;
import nangorblast.util.Position;

/**
 * Induk jenis bomb (F02).
 *
 * <p>Bomb tidak tahu cara membuat Explosion: setiap kali meledak, bomb memanggil
 * {@link #setExplosionListener(Consumer) listener} tepat satu kali. Modul F03 memasang
 * listener tersebut lewat {@link BombManager}.
 *
 * <p>Fuse berjalan memakai delta waktu game, sehingga ikut berhenti saat game di-pause.
 */
public abstract class Bomb implements Updatable {

    /** Normal Bomb meledak 3 detik setelah dipasang (F02.2.1). */
    public static final double NORMAL_FUSE_SECONDS = 3.0;

    /** Pumped Bomb meledak 4,5 detik setelah dipasang (F02.2.2). */
    public static final double PUMPED_FUSE_SECONDS = 4.5;

    /** Jangkauan Pumped Bomb dua tile lebih jauh daripada blastRange player (F02.2.2). */
    public static final int PUMPED_RANGE_BONUS = 2;

    /** Jangkauan maksimum Pumped Bomb (F02.2.2). */
    public static final int MAX_PUMPED_RANGE = 7;

    /** Toleransi pembulatan akumulasi delta waktu (detik). */
    private static final double FUSE_EPSILON = 1e-9;

    private final Position position;
    private final BombType type;
    private final Player owner;
    private final int blastRange;

    private double fuseTime;
    private boolean active = true;
    private boolean exploded;
    private Consumer<Bomb> explosionListener = bomb -> { };

    protected Bomb(Position position, Player owner, BombType type, int blastRange, double fuseTime) {
        this.position = Objects.requireNonNull(position);
        this.owner = Objects.requireNonNull(owner);
        this.type = Objects.requireNonNull(type);
        this.blastRange = blastRange;
        this.fuseTime = fuseTime;
    }

    /**
     * Mengurangi fuse sesuai waktu game. Remote Bomb tidak memakai fuse (F02.2.3),
     * sehingga hanya meledak lewat {@link #trigger()}.
     */
    @Override
    public final void update(long deltaMs) {
        if (!active || exploded || !hasFuse()) {
            return;
        }
        fuseTime = Math.max(0.0, fuseTime - Math.max(0L, deltaMs) / 1000.0);
        if (fuseTime <= FUSE_EPSILON) {
            trigger();
        }
    }

    /**
     * Meledakkan bomb saat fuse habis, saat perintah DETONATE, atau saat terkena
     * Explosion dari bomb lain (rantai ledakan). Bomb hanya menghasilkan satu
     * Explosion dalam satu aktivasi (F02.3), jadi panggilan berikutnya diabaikan.
     */
    public final void trigger() {
        if (!active || exploded) {
            return;
        }
        exploded = true;
        active = false;
        fuseTime = 0.0;
        explosionListener.accept(this);
    }

    /**
     * Memasang aksi yang dijalankan sekali saat bomb meledak. Dipakai F03 untuk
     * menghitung area Explosion dan F02 untuk mengembalikan kapasitas player.
     */
    public final void setExplosionListener(Consumer<Bomb> listener) {
        explosionListener = Objects.requireNonNull(listener);
    }

    /** Remote Bomb menunggu perintah DETONATE, bukan fuse (F02.2.3). */
    public final boolean hasFuse() {
        return type != BombType.REMOTE;
    }

    public final Position getPosition() {
        return position;
    }

    public final BombType getType() {
        return type;
    }

    public final Player getOwner() {
        return owner;
    }

    public final int getBlastRange() {
        return blastRange;
    }

    public final boolean isActive() {
        return active;
    }

    public final boolean hasExploded() {
        return exploded;
    }

    /** Sisa fuse dalam detik; {@code 0} untuk bomb yang sudah meledak. */
    public final double getRemainingFuseSeconds() {
        return fuseTime;
    }
}
