/*
 * NIM  : 18225097
 * Nama : Fayza Kamilia
 */
package nangorblast.controller;

import java.util.Map;
import java.util.Optional;
import nangorblast.core.GameAction;

/**
 * Menerjemahkan tombol keyboard menjadi {@link GameAction} (F01.2.3, F02.3).
 * Stateless: GameEngine yang menentukan apakah suatu aksi valid pada state saat ini.
 */
public class PlayerController {

    private static final Map<Character, GameAction> KEY_MAP = Map.ofEntries(
            Map.entry('w', GameAction.MOVE_UP),
            Map.entry('s', GameAction.MOVE_DOWN),
            Map.entry('a', GameAction.MOVE_LEFT),
            Map.entry('d', GameAction.MOVE_RIGHT),
            Map.entry('b', GameAction.PLACE_BOMB),
            Map.entry('1', GameAction.SELECT_NORMAL),
            Map.entry('2', GameAction.SELECT_PUMPED),
            Map.entry('e', GameAction.SELECT_PUMPED),
            Map.entry('3', GameAction.SELECT_REMOTE),
            Map.entry('q', GameAction.DETONATE),
            Map.entry('p', GameAction.PAUSE),
            Map.entry('r', GameAction.RESTART),
            Map.entry('m', GameAction.QUIT_TO_MENU));

    /** Aksi untuk karakter yang ditekan (huruf besar/kecil dianggap sama), kosong jika tidak dikenal. */
    public Optional<GameAction> toAction(int key) {
        if (key < 0 || key > Character.MAX_VALUE) {
            return Optional.empty();
        }
        return Optional.ofNullable(KEY_MAP.get(Character.toLowerCase((char) key)));
    }
}
