/*
 * NIM  : 18225097
 * Nama : Fayza Kamilia
 */
package nangorblast.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Optional;
import nangorblast.core.GameAction;
import org.junit.jupiter.api.Test;

class InputHandlerTest {

    /** KeySource palsu: mengembalikan urutan karakter, lalu EOF. */
    private static final class FakeSource implements InputHandler.KeySource {
        private final Deque<Integer> keys = new ArrayDeque<>();

        FakeSource(String text) {
            text.chars().forEach(keys::add);
        }

        @Override
        public int read(long timeoutMs) {
            return keys.isEmpty() ? InputHandler.EOF : keys.poll();
        }

        @Override
        public void close() { }
    }

    private static List<GameAction> run(String input) throws IOException {
        List<GameAction> actions = new ArrayList<>();
        FakeSource source = new FakeSource(input);
        InputHandler handler = new InputHandler(source, new PlayerController(), actions::add);
        for (int key; (key = source.read(0)) != InputHandler.EOF;) {
            handler.handle(key);
        }
        return actions;
    }

    @Test
    void controllerMapsMovementAndActions() {
        PlayerController controller = new PlayerController();
        assertEquals(Optional.of(GameAction.MOVE_UP), controller.toAction('w'));
        assertEquals(Optional.of(GameAction.MOVE_LEFT), controller.toAction('A'));
        assertEquals(Optional.of(GameAction.PLACE_BOMB), controller.toAction('b'));
        assertEquals(Optional.of(GameAction.SELECT_PUMPED), controller.toAction('e'));
        assertEquals(Optional.of(GameAction.DETONATE), controller.toAction('Q'));
        assertEquals(Optional.of(GameAction.PAUSE), controller.toAction('p'));
    }

    @Test
    void controllerIgnoresUnknownKeys() {
        PlayerController controller = new PlayerController();
        assertTrue(controller.toAction('x').isEmpty());
        assertTrue(controller.toAction(-1).isEmpty());
    }

    @Test
    void arrowKeysAreMappedToMovement() throws IOException {
        assertEquals(List.of(GameAction.MOVE_UP, GameAction.MOVE_DOWN,
                GameAction.MOVE_RIGHT, GameAction.MOVE_LEFT),
                run("\u001b[A\u001b[B\u001b[C\u001b[D"));
    }

    @Test
    void plainKeysAreForwardedInOrder() throws IOException {
        assertEquals(List.of(GameAction.MOVE_DOWN, GameAction.PLACE_BOMB, GameAction.DETONATE),
                run("sbq"));
    }

    @Test
    void loneEscapeAndUnknownSequencesProduceNoAction() throws IOException {
        assertTrue(run("\u001b").isEmpty());
        assertTrue(run("\u001b[Z").isEmpty());
    }
}
