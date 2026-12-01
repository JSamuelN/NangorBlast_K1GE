/*
 * NIM  : 18225045
 * Nama : Tristan Anthony Wijaya
 */
package nangorblast.util;

/** Grid generik berukuran tetap, diindeks dengan baris lalu kolom. */
public final class Grid<T> {
    private final int rows;
    private final int cols;
    private final Object[][] cells;

    public Grid(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        cells = new Object[rows][cols];
    }

    public boolean contains(Position position) {
        return position != null && position.row() >= 0 && position.row() < rows
                && position.col() >= 0 && position.col() < cols;
    }

    @SuppressWarnings("unchecked")
    public T get(int row, int col) {
        return (T) cells[row][col];
    }

    public void set(int row, int col, T value) {
        cells[row][col] = value;
    }
}
