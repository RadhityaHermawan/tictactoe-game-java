import javax.swing.*;
import java.awt.*;

/**
 * StatisticsFrame class - Swing window showing personal statistics of the logged-in player.
 * Fetches fresh data from the database every time the window is opened.
 */
public class StatisticsFrame extends JFrame {

    private Player        currentPlayer;
    private PlayerService playerService;

    public StatisticsFrame(Player player) {
        this.currentPlayer = player;
        this.playerService = new PlayerService();
        initComponents();
    }

    private void initComponents() {
        setTitle("Statistik - " + currentPlayer.getUsername());
        setSize(380, 380);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Fetch latest data from database
        Player freshData = playerService.getPlayerById(currentPlayer.getId());
        if (freshData != null) {
            currentPlayer = freshData;
        }

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(new Color(30, 30, 50));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        // ── Title ──
        JLabel lblTitle = new JLabel("📊 Statistik Saya", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setForeground(new Color(100, 200, 255));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        // ── Stats panel ──
        JPanel statsPanel = new JPanel(new GridLayout(6, 2, 10, 14));
        statsPanel.setOpaque(false);

        addStatRow(statsPanel, "Pemain:",       currentPlayer.getUsername(), Color.WHITE);
        addStatRow(statsPanel, "Total Skor:",   String.valueOf(currentPlayer.getScore()),   new Color(255, 220, 60));
        addStatRow(statsPanel, "Menang:",        String.valueOf(currentPlayer.getWins()),    new Color(100, 255, 100));
        addStatRow(statsPanel, "Kalah:",         String.valueOf(currentPlayer.getLosses()),  new Color(255, 100, 100));
        addStatRow(statsPanel, "Seri:",          String.valueOf(currentPlayer.getDraws()),   new Color(180, 180, 255));

        int totalGames = currentPlayer.getWins() + currentPlayer.getLosses() + currentPlayer.getDraws();
        addStatRow(statsPanel, "Total Permainan:", String.valueOf(totalGames), new Color(200, 200, 200));

        // ── Close button ──
        JButton btnClose = new JButton("Tutup");
        btnClose.setFont(new Font("Arial", Font.BOLD, 13));
        btnClose.setBackground(new Color(100, 160, 255));
        btnClose.setForeground(Color.WHITE);
        btnClose.setFocusPainted(false);
        btnClose.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnClose.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));
        btnClose.setOpaque(true);
        btnClose.setBorderPainted(false);
        btnClose.addActionListener(e -> this.dispose());

        mainPanel.add(lblTitle,   BorderLayout.NORTH);
        mainPanel.add(statsPanel, BorderLayout.CENTER);
        mainPanel.add(btnClose,   BorderLayout.SOUTH);

        add(mainPanel);
    }

    /** Helper to add a label-value row to the stats panel. */
    private void addStatRow(JPanel panel, String label, String value, Color valueColor) {
        JLabel lblKey = new JLabel(label);
        lblKey.setForeground(new Color(160, 160, 160));
        lblKey.setFont(new Font("Arial", Font.PLAIN, 14));

        JLabel lblVal = new JLabel(value);
        lblVal.setForeground(valueColor);
        lblVal.setFont(new Font("Arial", Font.BOLD, 14));

        panel.add(lblKey);
        panel.add(lblVal);
    }
}
