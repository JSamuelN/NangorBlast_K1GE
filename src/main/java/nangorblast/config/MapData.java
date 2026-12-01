/*
 * NIM  : 18225045
 * Nama : Tristan Anthony Wijaya
 */
package nangorblast.config;

import java.util.ArrayList;
import java.util.List;
import nangorblast.model.map.TileType;
import nangorblast.util.Position;

/** Blueprint map immutable. Isi sel runtime dibuat dari blueprint setiap sesi. */
public record MapData(List<String> rows) {
    public MapData {
        rows = List.copyOf(rows);
    }

    public int height() {
        return rows.size();
    }

    public int width() {
        return rows.isEmpty() ? 0 : rows.get(0).length();
    }

    public boolean contains(Position position) {
        return position != null && position.row() >= 0 && position.row() < height()
                && position.col() >= 0 && position.col() < rows.get(position.row()).length();
    }

    public char symbolAt(Position position) {
        return rows.get(position.row()).charAt(position.col());
    }

    public TileType[][] tiles() {
        TileType[][] terrain = new TileType[height()][];
        for (int row = 0; row < height(); row++) {
            String line = rows.get(row);
            terrain[row] = new TileType[line.length()];
            for (int col = 0; col < line.length(); col++) {
                terrain[row][col] = TileType.fromSymbol(line.charAt(col));
            }
        }
        return terrain;
    }

    public List<Position> positionsOf(char symbol) {
        List<Position> positions = new ArrayList<>();
        for (int row = 0; row < height(); row++) {
            String line = rows.get(row);
            for (int col = line.indexOf(symbol); col >= 0; col = line.indexOf(symbol, col + 1)) {
                positions.add(new Position(row, col));
            }
        }
        return List.copyOf(positions);
    }

    public Position playerSpawn() {
        return single('P');
    }

    public List<Position> enemySpawns() {
        return positionsOf('E');
    }

    public Position bossSpawn() {
        return single('B');
    }

    public Position exit() {
        return single('X');
    }

    public List<Position> destructibleBlocks() {
        return positionsOf('D');
    }

    private Position single(char symbol) {
        List<Position> positions = positionsOf(symbol);
        if (positions.size() != 1) {
            throw new IllegalStateException("Map harus memiliki tepat satu " + symbol);
        }
        return positions.get(0);
    }
}
