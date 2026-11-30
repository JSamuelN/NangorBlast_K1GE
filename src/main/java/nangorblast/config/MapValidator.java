/*
 * NIM  : 18225045
 * Nama : Tristan Anthony Wijaya
 */
package nangorblast.config;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Set;
import nangorblast.exception.InvalidMapException;
import nangorblast.util.Direction;
import nangorblast.util.Position;

public final class MapValidator {
    public static final int WIDTH = 14;
    public static final int HEIGHT = 10;

    public void validate(MapData data) throws InvalidMapException {
        if (data.height() != HEIGHT || data.rows().stream().anyMatch(row -> row.length() != WIDTH)) {
            throw new InvalidMapException("Ukuran map harus 14 kolom x 10 baris");
        }

        for (int row = 0; row < HEIGHT; row++) {
            for (int col = 0; col < WIDTH; col++) {
                char symbol = data.rows().get(row).charAt(col);
                if ("#.DPEBXI".indexOf(symbol) < 0) {
                    throw new InvalidMapException("Simbol '" + symbol + "' tidak valid di baris "
                            + (row + 1) + ", kolom " + (col + 1));
                }
            }
        }

        requireCount(data, 'P', 1);
        requireCount(data, 'E', 5);
        requireCount(data, 'B', 1);
        requireCount(data, 'X', 1);
        for (char required : new char[] {'#', 'D', 'I'}) {
            if (data.positionsOf(required).isEmpty()) {
                throw new InvalidMapException("Map White Glacier harus memiliki " + required);
            }
        }

        Set<Position> reached = reachableStops(data, true);
        if (!reached.contains(data.bossSpawn()) || !reached.contains(data.exit())) {
            throw new InvalidMapException("Boss atau exit tidak dapat dicapai");
        }
        if (!reached.containsAll(data.enemySpawns())) {
            throw new InvalidMapException("Ada spawn enemy yang terisolasi");
        }
    }

    private void requireCount(MapData data, char symbol, int expected) throws InvalidMapException {
        int actual = data.positionsOf(symbol).size();
        if (actual != expected) {
            throw new InvalidMapException("Jumlah " + symbol + " harus " + expected
                    + ", ditemukan " + actual);
        }
    }

    /** Posisi tempat Player bisa berhenti atau berbelok, setelah memperhitungkan es. */
    public Set<Position> reachableStops(MapData data, boolean afterBlocksDestroyed) {
        Set<Position> visited = new HashSet<>();
        ArrayDeque<Position> queue = new ArrayDeque<>();
        Position spawn = data.playerSpawn();
        visited.add(spawn);
        queue.add(spawn);
        while (!queue.isEmpty()) {
            Position current = queue.removeFirst();
            for (Direction direction : Direction.values()) {
                Position next = current.translate(direction);
                if (!canPass(data, next, afterBlocksDestroyed)) {
                    continue;
                }

                while (data.symbolAt(next) == 'I') {
                    Position following = next.translate(direction);
                    if (!canPass(data, following, afterBlocksDestroyed)) {
                        break;
                    }
                    next = following;
                }

                if (visited.add(next)) {
                    queue.addLast(next);
                }
            }
        }
        return Set.copyOf(visited);
    }

    private boolean canPass(MapData data, Position position, boolean afterBlocksDestroyed) {
        if (!data.contains(position)) {
            return false;
        }
        char symbol = data.symbolAt(position);
        return symbol != '#' && (afterBlocksDestroyed || symbol != 'D');
    }
}
