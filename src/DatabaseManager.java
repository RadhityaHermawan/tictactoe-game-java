import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DatabaseManager class - Handles JDBC database connection.
 * Students must change URL, USER, and PASSWORD to match their own database.
 */
public class DatabaseManager {

    // ===== TODO: Change these values based on your database configuration =====
    // For MySQL:
    private static final String URL = "jdbc:sqlserver://DESKTOP-9L1H410\\SQLEXPRESS:1433;databaseName=game_project;integratedSecurity=true;encrypt=true;trustServerCertificate=true;";
    private static final String USER = "";
    private static final String PASSWORD = "";

    // For PostgreSQL, use:
    // private static final String URL =
    // "jdbc:postgresql://localhost:5432/game_project";
    // private static final String USER = "postgres";
    // private static final String PASSWORD = "your_password";

    // For SQL Server, use:
    // private static final String URL =
    // "jdbc:sqlserver://localhost:1433;databaseName=game_project;encrypt=true;trustServerCertificate=true;";
    // private static final String USER = "sa";
    // private static final String PASSWORD = "your_password";
    // =========================================================================

    /**
     * Returns a new database connection.
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
