/*
 * NIM  : 18225097
 * Nama : Fayza Kamilia
 */
package nangorblast.core;

/**
 * Aksi permainan yang dihasilkan InputHandler dan diproses GameEngine.
 * F02 memakai PLACE_BOMB, DETONATE, dan SELECT_* (F02.3).
 */
public enum GameAction {
    MOVE_UP, MOVE_DOWN, MOVE_LEFT, MOVE_RIGHT,
    PLACE_BOMB, SELECT_NORMAL, SELECT_PUMPED, SELECT_REMOTE, DETONATE,
    PAUSE, RESTART, QUIT_TO_MENU
}
