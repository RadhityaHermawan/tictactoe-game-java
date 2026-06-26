import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.ArrayList;

/**
 * TopScorersFrame class - Swing window showing Top 5 players using JTable.
 * Data is retrieved from the database via PlayerService.getTopFiveScorers().
 */
public class TopScorersFrame extends JFrame {

    private JTable        table;
    private PlayerService playerService;

    public TopScorersFrame() {
        playerService = new PlayerService();
        initComponents();
    }

    private void initComponents() {
        setTitle("🏆 Top 5 Pemain Terbaik");
        setSize(520, 340);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(new Color(30, 30, 50));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // ── Title ──
        JLabel lblTitle = new JLabel("🏆 Top 5 Pemain Terbaik", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setForeground(new Color(255, 220, 60));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        // ── Table ──
        String[] columns = {"#", "Username", "Menang", "Kalah", "Seri", "Skor"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            // Make table cells non-editable
            public boolean isCellEditable(int row, int column) { return false; }
        };

        // Fetch top 5 from database
        ArrayList<Player> topList = playerService.getTopFiveScorers();
        for (int i = 0; i < topList.size(); i++) {
            Player p = topList.get(i);
            String rank = getRankEmoji(i + 1);
            model.addRow(new Object[]{
                rank,
                p.getUsername(),
                p.getWins(),
                p.getLosses(),
                p.getDraws(),
                p.getScore()
            });
        }

        if (topList.isEmpty()) {
            model.addRow(new Object[]{"—", "Belum ada data", "—", "—", "—", "—"});
        }

        table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setRowHeight(32);
        table.setBackground(new Color(45, 45, 70));
        table.setForeground(Color.WHITE);
        table.setGridColor(new Color(80, 80, 120));
        table.setShowGrid(true);
        table.setSelectionBackground(new Color(80, 130, 200));
        table.setIntercellSpacing(new Dimension(5, 3));

        // Center-align all columns
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int col = 0; col < table.getColumnCount(); col++) {
            table.getColumnModel().getColumn(col).setCellRenderer(centerRenderer);
        }

        // Set column widths
        table.getColumnModel().getColumn(0).setPreferredWidth(40);  // rank
        table.getColumnModel().getColumn(1).setPreferredWidth(130); // username
        table.getColumnModel().getColumn(2).setPreferredWidth(70);  // wins
        table.getColumnModel().getColumn(3).setPreferredWidth(70);  // losses
        table.getColumnModel().getColumn(4).setPreferredWidth(60);  // draws
        table.getColumnModel().getColumn(5).setPreferredWidth(70);  // score

        // Style table header
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Arial", Font.BOLD, 13));
        header.setBackground(new Color(60, 60, 100));
        header.setForeground(new Color(100, 200, 255));
        header.setReorderingAllowed(false);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 120)));
        scrollPane.getViewport().setBackground(new Color(45, 45, 70));

        // ── Close button ──
        JButton btnClose = new JButton("Tutup");
        btnClose.setFont(new Font("Arial", Font.BOLD, 13));
        btnClose.setBackground(new Color(255, 220, 60));
        btnClose.setForeground(Color.BLACK);
        btnClose.setFocusPainted(false);
        btnClose.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnClose.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));
        btnClose.setOpaque(true);
        btnClose.setBorderPainted(false);
        btnClose.addActionListener(e -> this.dispose());

        mainPanel.add(lblTitle,    BorderLayout.NORTH);
        mainPanel.add(scrollPane,  BorderLayout.CENTER);
        mainPanel.add(btnClose,    BorderLayout.SOUTH);

        add(mainPanel);
    }

    /** Returns rank emoji based on position. */
    private String getRankEmoji(int rank) {
        switch (rank) {
            case 1: return "🥇";
            case 2: return "🥈";
            case 3: return "🥉";
            default: return String.valueOf(rank);
        }
    }
}
