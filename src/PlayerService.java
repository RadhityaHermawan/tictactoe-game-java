import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

/**
 * PlayerService class - Handles all database operations related to players.
 * Includes: login, updateStatistics, getTopFiveScorers, getPlayerById.
 */
public class PlayerService {

    /**
     * Login method - Checks username and password from the database.
     * Returns a Player object if credentials match, or null if not found.
     */
    public Player login(String username, String password) {
        String sql = "SELECT * FROM players WHERE username = ? AND password = ?";
        try {
            Connection conn = DatabaseManager.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                int    id     = rs.getInt("id");
                String uname  = rs.getString("username");
                int    wins   = rs.getInt("wins");
                int    losses = rs.getInt("losses");
                int    draws  = rs.getInt("draws");
                int    score  = rs.getInt("score");
                return new Player(id, uname, wins, losses, draws, score);
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (Exception e) {
            System.out.println("Login error: " + e.getMessage());
        }
        return null;
    }

    /**
     * updateStatistics method - Updates wins/losses/draws and score in the database
     * after a game ends. Also updates the local Player object.
     *
     * @param player The current logged-in player.
     * @param result "WIN", "LOSE", or "DRAW"
     */
    public void updateStatistics(Player player, String result) {
        int    additionalScore = 0;
        String sql             = "";

        if (result.equalsIgnoreCase("WIN")) {
            additionalScore = 10;
            sql = "UPDATE players SET wins = wins + 1, score = score + ? WHERE id = ?";
        } else if (result.equalsIgnoreCase("LOSE")) {
            additionalScore = 0;
            sql = "UPDATE players SET losses = losses + 1, score = score + ? WHERE id = ?";
        } else if (result.equalsIgnoreCase("DRAW")) {
            additionalScore = 3;
            sql = "UPDATE players SET draws = draws + 1, score = score + ? WHERE id = ?";
        }

        try {
            Connection conn = DatabaseManager.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, additionalScore);
            stmt.setInt(2, player.getId());
            stmt.executeUpdate();
            stmt.close();
            conn.close();

            // Update local Player object so Statistics window shows fresh data
            if (result.equalsIgnoreCase("WIN")) {
                player.setWins(player.getWins() + 1);
                player.setScore(player.getScore() + 10);
            } else if (result.equalsIgnoreCase("LOSE")) {
                player.setLosses(player.getLosses() + 1);
            } else if (result.equalsIgnoreCase("DRAW")) {
                player.setDraws(player.getDraws() + 1);
                player.setScore(player.getScore() + 3);
            }

        } catch (Exception e) {
            System.out.println("Update statistics error: " + e.getMessage());
        }
    }

    /**
     * getTopFiveScorers method - Retrieves the Top 5 players ordered by score DESC,
     * then wins DESC to break ties.
     *
     * @return ArrayList of Player objects (max 5 entries).
     */
    public ArrayList<Player> getTopFiveScorers() {
        ArrayList<Player> topList = new ArrayList<Player>();

        // MySQL / PostgreSQL query
        String sql = "SELECT id, username, wins, losses, draws, score " +
                     "FROM players ORDER BY score DESC, wins DESC LIMIT 5";

        // For SQL Server, replace with:
        // String sql = "SELECT TOP 5 id, username, wins, losses, draws, score " +
        //              "FROM players ORDER BY score DESC, wins DESC";

        try {
            Connection conn = DatabaseManager.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int    id     = rs.getInt("id");
                String uname  = rs.getString("username");
                int    wins   = rs.getInt("wins");
                int    losses = rs.getInt("losses");
                int    draws  = rs.getInt("draws");
                int    score  = rs.getInt("score");
                topList.add(new Player(id, uname, wins, losses, draws, score));
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (Exception e) {
            System.out.println("Get top scorers error: " + e.getMessage());
        }

        return topList;
    }

    /**
     * getPlayerById - Refreshes player data from database.
     * Used to show up-to-date statistics in StatisticsFrame.
     */
    public Player getPlayerById(int id) {
        String sql = "SELECT * FROM players WHERE id = ?";
        try {
            Connection conn = DatabaseManager.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String uname  = rs.getString("username");
                int    wins   = rs.getInt("wins");
                int    losses = rs.getInt("losses");
                int    draws  = rs.getInt("draws");
                int    score  = rs.getInt("score");
                rs.close();
                stmt.close();
                conn.close();
                return new Player(id, uname, wins, losses, draws, score);
            }

        } catch (Exception e) {
            System.out.println("Get player error: " + e.getMessage());
        }
        return null;
    }
}
