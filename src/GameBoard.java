/**
 * GameBoard class - Stores the game board data.
 * The board is a 1D array of 9 characters representing a 3x3 grid.
 *
 * Index layout:
 *  0 | 1 | 2
 * ---+---+---
 *  3 | 4 | 5
 * ---+---+---
 *  6 | 7 | 8
 */
public class GameBoard {
    private char[] cells;

    public GameBoard() {
        cells = new char[9];
        reset();
    }

    /** Clears all cells back to empty space. */
    public void reset() {
        for (int i = 0; i < cells.length; i++) {
            cells[i] = ' ';
        }
    }

    /** Returns the symbol at a given index. */
    public char getCell(int index) {
        return cells[index];
    }

    /** Sets the symbol at a given index. */
    public void setCell(int index, char symbol) {
        cells[index] = symbol;
    }

    /** Returns the full board array. */
    public char[] getCells() {
        return cells;
    }

    /** Checks if a cell is empty. */
    public boolean isEmpty(int index) {
        return cells[index] == ' ';
    }
}
