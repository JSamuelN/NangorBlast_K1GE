/*
 * NIM  : 18225097
 * Nama : Fayza Kamilia
 */
package nangorblast.core;

/** Event permainan yang dipublikasikan lewat {@link EventBus}. */
public enum GameEvent {
    ENEMY_KILLED,
    BOSS_KILLED,
    PLAYER_HIT,
    BLOCK_DESTROYED,
    POWERUP_COLLECTED,
    PLAYER_REACHED_EXIT
}
