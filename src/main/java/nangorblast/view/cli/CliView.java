/*
 * NIM  : 18225097
 * Nama : Fayza Kamilia
 */
package nangorblast.view.cli;

import nangorblast.core.GameSnapshot;
import nangorblast.view.View;

/** Renderer terminal untuk map, status, dan score. */
public class CliView implements View {

    @Override
    public void render(GameSnapshot snapshot) {
        for (String row : snapshot.map()) {
            System.out.println(row);
        }
        System.out.printf("Nyawa: %d | Score: %d | Waktu: %d detik | Bomb: %s%s%n",
                snapshot.lives(), snapshot.score(), snapshot.secondsLeft(),
                snapshot.selectedBomb(), snapshot.remoteUnlocked() ? " (remote siap)" : "");
        if (snapshot.state() != nangorblast.core.GameState.PLAYING) {
            System.out.println(snapshot.state());
        }
        if (snapshot.state() == nangorblast.core.GameState.WIN
                || snapshot.state() == nangorblast.core.GameState.LOSE) {
            System.out.printf("Score akhir: %d%n", snapshot.score());
        }
        if (!snapshot.message().isBlank()) {
            System.out.println(snapshot.message());
        }
    }

    @Override
    public void showMessage(String message) {
        System.out.println(message);
    }
}
