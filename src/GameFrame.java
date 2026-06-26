import javax.swing.*;
import java.awt.*;

/**
 * GameFrame class - Swing window for playing Tic-Tac-Toe.
 * The player is X, the computer is O.
 * Connects GUI buttons to GameLogic and updates the database after each game.
 */
public class GameFrame extends JFrame {

    private Player        currentPlayer;
    private PlayerService playerService;
    private GameLogic     gameLogic;

    private JButton[] buttons;   // 9 buttons for the 3x3 board
    private JLabel    lblStatus;
    private JLabel    lblScore;
    private JButton   btnNewGame;
    private JButton   btnBackMenu;

    private boolean gameOver;

    public GameFrame(Player player) {
        this.currentPlayer = player;
        this.playerService = new PlayerService();
        this.gameLogic     = new GameLogic();
        this.gameOver      = false;
        initComponents();
    }

    private void initComponents() {
        setTitle("Tic-Tac-Toe - Permainan");
        setSize(440, 560);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(new Color(30, 30, 50));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // ── Top info panel ──
        JPanel infoPanel = new JPanel(new GridLayout(2, 1));
        infoPanel.setOpaque(false);

        lblStatus = new JLabel("Giliran Anda (X) - Klik sel untuk bermain!", SwingConstants.CENTER);
        lblStatus.setFont(new Font("Arial", Font.BOLD, 14));
        lblStatus.setForeground(new Color(100, 200, 255));

        lblScore = new JLabel("Skor: " + currentPlayer.getScore() +
                              "  |  Menang: " + currentPlayer.getWins() +
                              "  Kalah: " + currentPlayer.getLosses() +
                              "  Seri: " + currentPlayer.getDraws(), SwingConstants.CENTER);
        lblScore.setFont(new Font("Arial", Font.PLAIN, 12));
        lblScore.setForeground(new Color(180, 180, 180));

        infoPanel.add(lblStatus);
        infoPanel.add(lblScore);

        // ── Board panel (3x3 grid of JButtons) ──
        JPanel boardPanel = new JPanel(new GridLayout(3, 3, 8, 8));
        boardPanel.setBackground(new Color(60, 60, 90));
        boardPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        buttons = new JButton[9];
        for (int i = 0; i < 9; i++) {
            final int index = i;
            buttons[i] = new JButton("");
            buttons[i].setFont(new Font("Arial", Font.BOLD, 42));
            buttons[i].setBackground(new Color(45, 45, 70));
            buttons[i].setForeground(Color.WHITE);
            buttons[i].setFocusPainted(false);
            buttons[i].setBorder(BorderFactory.createLineBorder(new Color(80, 80, 120), 2));
            buttons[i].setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            buttons[i].setOpaque(true);
            buttons[i].addActionListener(e -> handlePlayerMove(index));
            boardPanel.add(buttons[i]);
        }

        // ── Bottom buttons ──
        JPanel bottomPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        bottomPanel.setOpaque(false);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        btnNewGame   = new JButton("🔄  Permainan Baru");
        btnBackMenu  = new JButton("🏠  Menu Utama");

        styleBottomButton(btnNewGame,  new Color(80, 200, 120));
        styleBottomButton(btnBackMenu, new Color(100, 160, 255));

        bottomPanel.add(btnNewGame);
        bottomPanel.add(btnBackMenu);

        mainPanel.add(infoPanel,  BorderLayout.NORTH);
        mainPanel.add(boardPanel, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // ── Bottom button actions ──
        btnNewGame.addActionListener(e -> resetGame());

        btnBackMenu.addActionListener(e -> {
            MainMenuFrame menuFrame = new MainMenuFrame(currentPlayer);
            menuFrame.setVisible(true);
            this.dispose();
        });
    }

    /**
     * handlePlayerMove - Called when player clicks a board button.
     * Makes player move (X), checks win/draw, then triggers computer move (O).
     */
    private void handlePlayerMove(int index) {
        if (gameOver) return;

        // Attempt to make player move
        boolean moved = gameLogic.makeMove(index, 'X');
        if (!moved) {
            lblStatus.setText("Sel sudah terisi! Pilih sel lain.");
            return;
        }

        // Update button text
        buttons[index].setText("X");
        buttons[index].setForeground(new Color(100, 220, 255));

        // Check if player wins
        if (gameLogic.checkWinner('X')) {
            finishGame("WIN");
            return;
        }

        // Check draw
        if (gameLogic.isDraw()) {
            finishGame("DRAW");
            return;
        }

        // Computer move
        lblStatus.setText("Komputer sedang berpikir...");
        // Small delay for better UX
        Timer timer = new Timer(400, e -> {
            int compIndex = gameLogic.computerMove();
            if (compIndex != -1) {
                buttons[compIndex].setText("O");
                buttons[compIndex].setForeground(new Color(255, 150, 100));
            }

            // Check if computer wins
            if (gameLogic.checkWinner('O')) {
                finishGame("LOSE");
                return;
            }

            // Check draw after computer move
            if (gameLogic.isDraw()) {
                finishGame("DRAW");
                return;
            }

            lblStatus.setText("Giliran Anda (X) - Klik sel untuk bermain!");
        });
        timer.setRepeats(false);
        timer.start();
    }

    /**
     * finishGame - Called when the game ends (win, lose, or draw).
     * Updates database and refreshes score labels.
     */
    private void finishGame(String result) {
        gameOver = true;

        // Disable all buttons
        for (JButton btn : buttons) {
            btn.setEnabled(false);
        }

        // Update database
        playerService.updateStatistics(currentPlayer, result);

        // Show result message
        String message;
        if (result.equals("WIN")) {
            message = "🎉 Selamat! Anda MENANG! (+10 poin)";
            lblStatus.setText("Anda menang! 🏆");
            lblStatus.setForeground(new Color(100, 255, 100));
        } else if (result.equals("LOSE")) {
            message = "😔 Anda KALAH! Coba lagi.";
            lblStatus.setText("Anda kalah! 😔");
            lblStatus.setForeground(new Color(255, 100, 100));
        } else {
            message = "🤝 SERI! Permainan bagus. (+3 poin)";
            lblStatus.setText("Seri! 🤝");
            lblStatus.setForeground(new Color(255, 200, 60));
        }

        // Refresh score label
        lblScore.setText("Skor: " + currentPlayer.getScore() +
                         "  |  Menang: " + currentPlayer.getWins() +
                         "  Kalah: " + currentPlayer.getLosses() +
                         "  Seri: " + currentPlayer.getDraws());

        JOptionPane.showMessageDialog(this, message, "Hasil Permainan", JOptionPane.INFORMATION_MESSAGE);
    }

    /** Resets the board for a new game without going back to menu. */
    private void resetGame() {
        gameLogic.resetBoard();
        gameOver = false;

        for (JButton btn : buttons) {
            btn.setText("");
            btn.setEnabled(true);
            btn.setBackground(new Color(45, 45, 70));
        }

        lblStatus.setText("Giliran Anda (X) - Klik sel untuk bermain!");
        lblStatus.setForeground(new Color(100, 200, 255));
    }

    /** Helper to style bottom panel buttons. */
    private void styleBottomButton(JButton btn, Color color) {
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        btn.setOpaque(true);
        btn.setBorderPainted(false);
    }
}
