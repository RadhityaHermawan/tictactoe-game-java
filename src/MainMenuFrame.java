import javax.swing.*;
import java.awt.*;

/**
 * MainMenuFrame class - Swing window for the main menu after login.
 * Contains: Start Game, My Statistics, Top 5 Scorers, and Exit buttons.
 */
public class MainMenuFrame extends JFrame {

    private Player  currentPlayer;
    private JButton btnStartGame;
    private JButton btnStatistics;
    private JButton btnTopScorers;
    private JButton btnLogout;
    private JButton btnExit;

    public MainMenuFrame(Player player) {
        this.currentPlayer = player;
        initComponents();
    }

    private void initComponents() {
        setTitle("Tic-Tac-Toe - Main Menu");
        setSize(420, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // ── Main panel ──
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(30, 30, 50));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        // ── Welcome label ──
        JLabel lblWelcome = new JLabel("Selamat Datang, " + currentPlayer.getUsername() + "!", SwingConstants.CENTER);
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 18));
        lblWelcome.setForeground(new Color(100, 200, 255));
        lblWelcome.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        JLabel lblScore = new JLabel("Skor saat ini: " + currentPlayer.getScore(), SwingConstants.CENTER);
        lblScore.setFont(new Font("Arial", Font.PLAIN, 14));
        lblScore.setForeground(new Color(200, 200, 200));
        lblScore.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        headerPanel.add(lblWelcome, BorderLayout.CENTER);
        headerPanel.add(lblScore, BorderLayout.SOUTH);

        // ── Button panel ──
        JPanel btnPanel = new JPanel(new GridLayout(5, 1, 0, 12));
        btnPanel.setOpaque(false);

        btnStartGame   = createMenuButton("🎮  Mulai Permainan",  new Color(80, 200, 120));
        btnStatistics  = createMenuButton("📊  Statistik Saya",   new Color(100, 160, 255));
        btnTopScorers  = createMenuButton("🏆  Top 5 Pemain",     new Color(255, 200, 60));
        btnLogout      = createMenuButton("🔄  Logout",            new Color(180, 120, 255));
        btnExit        = createMenuButton("❌  Keluar",            new Color(255, 100, 100));

        btnPanel.add(btnStartGame);
        btnPanel.add(btnStatistics);
        btnPanel.add(btnTopScorers);
        btnPanel.add(btnLogout);
        btnPanel.add(btnExit);

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(btnPanel,    BorderLayout.CENTER);

        add(mainPanel);

        // ── Button actions ──
        btnStartGame.addActionListener(e -> {
            GameFrame gameFrame = new GameFrame(currentPlayer);
            gameFrame.setVisible(true);
            this.dispose();
        });

        btnStatistics.addActionListener(e -> {
            StatisticsFrame statsFrame = new StatisticsFrame(currentPlayer);
            statsFrame.setVisible(true);
        });

        btnTopScorers.addActionListener(e -> {
            TopScorersFrame topFrame = new TopScorersFrame();
            topFrame.setVisible(true);
        });

        btnLogout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                "Yakin ingin logout?", "Logout", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                LoginFrame loginFrame = new LoginFrame();
                loginFrame.setVisible(true);
                this.dispose();
            }
        });

        btnExit.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                "Yakin ingin keluar dari aplikasi?", "Keluar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
    }

    /** Helper to create styled menu buttons. */
    private JButton createMenuButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        return btn;
    }
}
