package application.services;

import application.common.AppLog;
import application.db.SqlConnection;

import java.net.InetAddress;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

public class LoginService {

    public enum Status {
        SUCCESS,
        INVALID_CREDENTIALS,
        USER_DISABLED,
        ERROR
    }

    public record DeviceInfo(
            String ipAddress,
            String pcName,
            String loginUser
            ) {

        public static DeviceInfo current() {
            String ip = "UNKNOWN";
            String pc = "UNKNOWN";
            try {
                InetAddress localHost = InetAddress.getLocalHost();
                ip = localHost.getHostAddress();
                pc = localHost.getHostName();
            } catch (Exception ex) {
                AppLog.logError("DEVICE INFO ERROR | Reason: " + ex.getMessage(), ex);
            }
            String osUser = System.getProperty("user.name");
            if (osUser == null || osUser.isBlank()) {
                osUser = "UNKNOWN";
            }
            return new DeviceInfo(ip, pc, osUser);
        }
    }

    public record AuthResult(
            Status status,
            Integer userId,
            Integer loginHistoryId,
            Map<String, Boolean> permissions,
            String errorMessage
            ) {

        public static AuthResult invalidCredentials() {
            return new AuthResult(Status.INVALID_CREDENTIALS, null, null, Map.of(), null);
        }

        public static AuthResult userDisabled() {
            return new AuthResult(Status.USER_DISABLED, null, null, Map.of(), null);
        }

        public static AuthResult error(String message) {
            return new AuthResult(Status.ERROR, null, null, Map.of(), message);
        }
    }

    /**
     * Authenticates user, loads permissions, and inserts a new login history
     * record.
     * @param username
     * @param password
     * @return 
     */
    public AuthResult authenticate(String username, char[] password) {
        String passStr = password == null ? "" : new String(password);
        String userQuery = "SELECT id, password, status FROM [user] WHERE username = ?";

        try (Connection dbcon = SqlConnection.getConnection(); PreparedStatement ps = dbcon.prepareStatement(userQuery)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return AuthResult.invalidCredentials();
                }

                int dbId = rs.getInt("id");
                String dbPassword = rs.getString("password");
                boolean dbStatus = rs.getBoolean("status");

                if (dbPassword == null || !dbPassword.equals(passStr)) {
                    return AuthResult.invalidCredentials();
                }

                if (!dbStatus) {
                    return AuthResult.userDisabled();
                }

                Map<String, Boolean> permissions = loadPermissions(dbcon, dbId);
                DeviceInfo device = DeviceInfo.current();
                int historyId = insertLoginEntry(dbcon, dbId, device);

                return new AuthResult(Status.SUCCESS, dbId, historyId, permissions, null);
            }
        } catch (Exception ex) {
            AppLog.logError("LOGIN ERROR | Reason: " + ex.getMessage(), ex);
            return AuthResult.error(ex.getMessage());
        } finally {
            if (password != null) {
                Arrays.fill(password, '\0');
            }
        }
    }

    /**
     * User-wise logout handler: 1.Checks if an open login row (log_out_time IS
     * NULL) exists for this user_id.2.If matched, updates log_out_time on that
     * row. 3. If no open row matches, inserts a new history row with current
     * device info and log_out_time.
     *
     * @param userId
     * @param activeHistoryId
     * @return
     */
    public boolean recordLogout(int userId, Integer activeHistoryId) {
        DeviceInfo device = DeviceInfo.current();

        String findOpenByIdSql = """
                SELECT TOP 1 id
                FROM [dbo].[user_login_history]
                WHERE user_id = ? AND id = ? AND log_out_time IS NULL
                """;

        String findLatestOpenByUserSql = """
                SELECT TOP 1 id
                FROM [dbo].[user_login_history]
                WHERE user_id = ? AND log_out_time IS NULL
                ORDER BY log_in_time DESC, id DESC
                """;

        String updateLogoutSql = """
                UPDATE [dbo].[user_login_history]
                SET log_out_time = CURRENT_TIMESTAMP
                WHERE id = ? AND user_id = ? AND log_out_time IS NULL
                """;

        String insertLogoutOnlySql = """
                INSERT INTO [dbo].[user_login_history]
                    (user_id, ip_address, log_in_time, log_out_time, pc_name, login_user)
                VALUES
                    (?, ?, NULL, CURRENT_TIMESTAMP, ?, ?)
                """;

        try (Connection dbcon = SqlConnection.getConnection()) {
            Integer targetHistoryId = null;

            if (activeHistoryId != null) {
                try (PreparedStatement ps = dbcon.prepareStatement(findOpenByIdSql)) {
                    ps.setInt(1, userId);
                    ps.setInt(2, activeHistoryId);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) {
                            targetHistoryId = rs.getInt("id");
                        }
                    }
                }
            }

            if (targetHistoryId == null) {
                try (PreparedStatement ps = dbcon.prepareStatement(findLatestOpenByUserSql)) {
                    ps.setInt(1, userId);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) {
                            targetHistoryId = rs.getInt("id");
                        }
                    }
                }
            }

            if (targetHistoryId != null) {
                try (PreparedStatement psUpd = dbcon.prepareStatement(updateLogoutSql)) {
                    psUpd.setInt(1, targetHistoryId);
                    psUpd.setInt(2, userId);
                    int updated = psUpd.executeUpdate();
                    return updated > 0;
                }
            } else {
                try (PreparedStatement psIns = dbcon.prepareStatement(insertLogoutOnlySql)) {
                    psIns.setInt(1, userId);
                    psIns.setString(2, device.ipAddress());
                    psIns.setString(3, device.pcName());
                    psIns.setString(4, device.loginUser());
                    return psIns.executeUpdate() > 0;
                }
            }
        } catch (Exception ex) {
            AppLog.logError("LOGOUT HISTORY ERROR | UserId: " + userId + " | Reason: " + ex.getMessage(), ex);
            return false;
        }
    }

    private int insertLoginEntry(Connection dbcon, int userId, DeviceInfo device) throws SQLException {
        String insertSql = """
                INSERT INTO [dbo].[user_login_history]
                    (user_id, ip_address, log_in_time, log_out_time, pc_name, login_user)
                VALUES
                    (?, ?, CURRENT_TIMESTAMP, NULL, ?, ?)
                """;

        try (PreparedStatement ps = dbcon.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, userId);
            ps.setString(2, device.ipAddress());
            ps.setString(3, device.pcName());
            ps.setString(4, device.loginUser());
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }
        }
        return -1;
    }

    private Map<String, Boolean> loadPermissions(Connection dbcon, int userId) throws SQLException {
        Map<String, Boolean> permissions = new LinkedHashMap<>();
        String roleQuery = "SELECT role_name, permission FROM [dbo].[role_access] WHERE user_id = ?";

        try (PreparedStatement psRole = dbcon.prepareStatement(roleQuery)) {
            psRole.setInt(1, userId);
            try (ResultSet rsRole = psRole.executeQuery()) {
                while (rsRole.next()) {
                    String roleName = rsRole.getString("role_name");
                    boolean permission = rsRole.getBoolean("permission");
                    permissions.put(roleName, permission);
                }
            }
        }
        return permissions;
    }
}
