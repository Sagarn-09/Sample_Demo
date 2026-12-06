package application.db;

import application.common.AppLog;
import java.io.FileInputStream;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Database connection utility for desktop application. Always returns a new,
 * valid connection based on database.properties.
 */
public class SqlConnection {

    public static String dbdriver = null;
    public static String dburl = null;
    public static String dbuser = null;
    public static String dbpassword = null;

    // Static block to load DB properties from config file matching your key structure
    static {
        try (InputStream input = new FileInputStream("database.properties")) {
            Properties prop = new Properties();
            prop.load(input);

            dbdriver = prop.getProperty("db.driver");
            dburl = prop.getProperty("db.url");
            dbuser = prop.getProperty("db.user");
            dbpassword = prop.getProperty("db.password");

        } catch (Exception e) {
            AppLog.logError("Error: DB Could not find or read database.properties file.", e);
            System.err.println("Error: Could not find or read database.properties file." + e.getMessage());
        }
    }

    /**
     * Returns a new database connection using configuration values.Throws
     * SQLException so callers can handle connection or login failures properly.
     *
     * @return
     * @throws java.sql.SQLException
     */
    public static Connection getConnection() throws SQLException {
        if (dbdriver == null || dburl == null) {
            throw new IllegalStateException("Database configuration failed to load. Ensure 'database.properties' exists and keys match db.driver, db.url, db.user, db.password.");
        }
        try {
            Class.forName(dbdriver);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Database driver not found: " + dbdriver, e);
        }
        return DriverManager.getConnection(dburl, dbuser, dbpassword);
    }

    /**
     * Utility method to close a connection safely.
     *
     * @param conn
     */
    public static void closeConnection(Connection conn) {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        } catch (Exception e) {
            AppLog.logError("Error: DB Could not close connection.", e);
            System.err.println("Error: DB Could not close connection. " + e.getMessage());
        }
    }
}
