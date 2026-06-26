import java.util.Random;

/**
 * GameLogic class - Handles all game logic for Tic-Tac-Toe.
 * Responsibilities: move validation, winner checking, draw checking, computer move.
 */
public class GameLogic {
    private GameBoard board;
    private Random    random;

    /** All winning combinations (row, column, diagonal). */
    private static final int[][] WIN_PATTERNS = {
        {0, 1, 2}, // top row
        {3, 4, 5}, // middle row
        {6, 7, 8}, // bottom row
        {0, 3, 6}, // left column
        {1, 4, 7}, // middle column
        {2, 5, 8}, // right column
        {0, 4, 8}, // diagonal top-left to bottom-right
        {2, 4, 6}  // diagonal top-right to bottom-left
    };

    public GameLogic() {
        board  = new GameBoard();
        random = new Random();
    }

    /** Resets the board for a new game. */
    public void resetBoard() {
        board.reset();
    }

    /**
     * makeMove - Places a symbol on the board if the cell is valid and empty.
     *
     * @param index  Cell index (0-8).
     * @param symbol 'X' for player, 'O' for computer.
     * @return true if the move was successful, false if invalid.
     */
    public boolean makeMove(int index, char symbol) {
        if (index < 0 || index >= 9) {
            return false; // Out of bounds
        }
        if (!board.isEmpty(index)) {
            return false; // Cell already occupied
        }
        board.setCell(index, symbol);
        return true;
    }

    /**
     * checkWinner - Checks if a given symbol has won the game.
     *
     * @param symbol 'X' or 'O'.
     * @return true if that symbol has three in a row.
     */
    public boolean checkWinner(char symbol) {
        for (int i = 0; i < WIN_PATTERNS.length; i++) {
            int a = WIN_PATTERNS[i][0];
            int b = WIN_PATTERNS[i][1];
            int c = WIN_PATTERNS[i][2];
            if (board.getCell(a) == symbol &&
                board.getCell(b) == symbol &&
                board.getCell(c) == symbol) {
                return true;
            }
        }
        return false;
    }

    /**
     * isDraw - Checks if the board is full with no winner.
     *
     * @return true if all cells are filled (draw).
     */
    public boolean isDraw() {
        for (int i = 0; i < 9; i++) {
            if (board.isEmpty(i)) {
                return false; // Still has empty cells
            }
        }
        return true;
    }

    /**
     * computerMove - Makes a move for the computer (symbol 'O').
     * Strategy:
     *   1. Try to win (find a cell that gives computer three in a row).
     *   2. Block player from winning.
     *   3. Pick the center if available.
     *   4. Pick a random empty cell.
     *
     * @return The index of the cell chosen, or -1 if no move is possible.
     */
    public int computerMove() {
        // Step 1: Try to win
        int winMove = findBestMove('O');
        if (winMove != -1) {
            board.setCell(winMove, 'O');
            return winMove;
        }

        // Step 2: Block player from winning
        int blockMove = findBestMove('X');
        if (blockMove != -1) {
            board.setCell(blockMove, 'O');
            return blockMove;
        }

        // Step 3: Take center if available
        if (board.isEmpty(4)) {
            board.setCell(4, 'O');
            return 4;
        }

        // Step 4: Pick a random empty cell
        int randomIndex = findRandomMove();
        if (randomIndex != -1) {
            board.setCell(randomIndex, 'O');
        }
        return randomIndex;
    }

    /**
     * findBestMove - Finds a cell that would result in three-in-a-row for the given symbol.
     * Used for both attack (computer wins) and defense (block player).
     */
    private int findBestMove(char symbol) {
        for (int i = 0; i < WIN_PATTERNS.length; i++) {
            int a = WIN_PATTERNS[i][0];
            int b = WIN_PATTERNS[i][1];
            int c = WIN_PATTERNS[i][2];

            // Two cells with symbol, one empty
            if (board.getCell(a) == symbol && board.getCell(b) == symbol && board.isEmpty(c)) return c;
            if (board.getCell(a) == symbol && board.getCell(c) == symbol && board.isEmpty(b)) return b;
            if (board.getCell(b) == symbol && board.getCell(c) == symbol && board.isEmpty(a)) return a;
        }
        return -1;
    }

    /**
     * findRandomMove - Finds a random empty cell.
     */
    private int findRandomMove() {
        // Collect all empty indices
        int[] empty = new int[9];
        int count = 0;
        for (int i = 0; i < 9; i++) {
            if (board.isEmpty(i)) {
                empty[count] = i;
                count++;
            }
        }
        if (count == 0) return -1;
        return empty[random.nextInt(count)];
    }

    /** Returns the current board (for refreshing GUI buttons). */
    public GameBoard getBoard() {
        return board;
    }
}
