/*
 * NIM  : 18225097
 * Nama : Fayza Kamilia
 */
package nangorblast.score;

import nangorblast.core.GameEvent;
import nangorblast.core.Subscriber;

/**
 * Menghitung dan menyimpan score (F08).
 *
 * <p>Score dari enemy/boss masuk lewat event, bonus nyawa dan sisa waktu hanya
 * diberikan sekali saat permainan berakhir dengan WIN (F08.1).
 */
public class ScoreManager implements Subscriber<GameEvent> {

    public static final int NORMAL_ENEMY_SCORE = 100;
    public static final int BOSS_SCORE = 500;
    public static final int LIFE_SCORE = 100;
    public static final int SECOND_SCORE = 10;

    private int score;
    private boolean finalized;

    @Override
    public void onEvent(GameEvent event) {
        switch (event) {
            case ENEMY_KILLED -> score += NORMAL_ENEMY_SCORE;
            case BOSS_KILLED -> score += BOSS_SCORE;
            default -> { }
        }
    }

    /** Menambahkan bonus nyawa dan sisa waktu saat player menang. */
    public void finalizeWin(int lives, int secondsLeft) {
        if (finalized) {
            return;
        }
        finalized = true;
        score += Math.max(0, lives) * LIFE_SCORE + Math.max(0, secondsLeft) * SECOND_SCORE;
    }

    public int getScore() {
        return score;
    }

    /** Score kembali 0 saat restart (F08.1). */
    public void reset() {
        score = 0;
        finalized = false;
    }
}
