package application.db;

import application.common.AppLog;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DatabaseHelper {

    /**
     * Queries the database for all previously saved card records, extracts the
     * comma-separated string of card UIDs from each row, and splits them to
     * populate a HashSet used for instantaneous in-memory duplicate detection.
     *
     * @return A Set containing all unique card UIDs previously stored in the
     * database.
     */
    public Set<String> loadAllExistingCardUids() {
        Set<String> allUids = new HashSet<>();
        String sql = "SELECT card_uid FROM card_records";

        try (Connection conn = SqlConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                String csvUids = rs.getString("card_uid");
                if (csvUids != null && !csvUids.trim().isEmpty()) {
                    String[] uids = csvUids.split(",");
                    for (String uid : uids) {
                        allUids.add(uid.trim());
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            AppLog.logError("ERROR: Failed to load global card cache from database.", e);
            System.err.println("Failed to load global card cache from database. " + e.getMessage());
        }

        return allUids;
    }

    /**
     * Queries the database to find the maximum sheet number and returns the
     * next sheet number.If the table is empty or an error occurs, it defaults
     * to 1.
     *
     * @return
     */
    public int getLatestSheetNumber() {
        String sql = "SELECT MAX(sheet_number) AS MaxSheet FROM card_records";

        try (Connection conn = SqlConnection.getConnection(); java.sql.PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                int maxSheet = rs.getInt("MaxSheet");
                if (!rs.wasNull()) {
                    return maxSheet + 1; // Return next sheet number if records exist
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.err.println("Failed to fetch latest sheet number from DB. Defaulting to 1." + e.getMessage());
            AppLog.logError("ERROR: Failed to fetch latest sheet number from DB. Defaulting to 1. ", e);
        }

        return 1; // Fallback default if table is empty or exception occurs
    }

    /**
     * Calls the [dbo].[sp_InsertCardSheetBatch] stored procedure to process and
     * save a batch of space-separated NFC card UIDs.
     *
     * @param sheetNumber The current sheet number integer.
     * @param cardUidsText A space-separated string of card UIDs (e.g., "04 A2
     * 3B ...").
     */
    public void saveBatchCardString(int sheetNumber, String cardUidsText) {
        // JDBC escape syntax for calling a stored procedure
        String sql = "{CALL dbo.sp_InsertCardSheetBatch(?, ?)}";

        try (Connection conn = SqlConnection.getConnection(); CallableStatement stmt = conn.prepareCall(sql)) {

            // Set parameters matching the stored procedure definition
            stmt.setInt(1, sheetNumber);
            stmt.setString(2, cardUidsText);

            // Execute the procedure and iterate through the returned status report
            try (ResultSet rs = stmt.executeQuery()) {
                System.out.println("=== Database Batch Execution Report (Sheet " + sheetNumber + ") ===");

                while (rs.next()) {
                    String cardUid = rs.getString("CardUID");
                    String status = rs.getString("Status"); // "Inserted" or "Duplicate"

                    // You can log this to your application console or logger
                    if ("Duplicate".equalsIgnoreCase(status)) {
                        System.out.println("[DB WARNING] Card UID " + cardUid + " was already logged previously.");
                    } else {
                        System.out.println("[DB SUCCESS] Card UID " + cardUid + " successfully inserted.");
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            System.err.println("Database error while executing batch card insert: " + e.getMessage());
            AppLog.logError("ERROR: Database error while executing batch card insert: ", e);
        }
    }

    /**
     * Fetches card records filtered by sheet number range and optional search
     * keyword.
     *
     * @param fromSheet starting sheet number (inclusive)
     * @param toSheet ending sheet number (inclusive)
     * @param offset starting serial number offset for pagination
     * @param limit maximum number of records to return
     * @return a list of String arrays where each array contains: [0] serial
     * number, [1] sheet number, [2] card UID
     */
    public List<String[]> getCardRecordsForReport(int fromSheet, int toSheet, int offset, int limit) {
        List<String[]> resultList = new ArrayList<>();

        // Correct T-SQL syntax for Microsoft SQL Server / jTDS pagination
        String sql = "SELECT sheet_number, card_uid FROM card_records "
                + "WHERE sheet_number BETWEEN ? AND ? "
                + "ORDER BY sheet_number ASC "
                + "OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";

        try (Connection conn = SqlConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, fromSheet);
            stmt.setInt(2, toSheet);
            stmt.setInt(3, offset); // Rows to skip
            stmt.setInt(4, limit);  // Rows to fetch (250)

            try (ResultSet rs = stmt.executeQuery()) {
                int globalSrNo = offset + 1;
                while (rs.next()) {
                    int sheetNum = rs.getInt("sheet_number");
                    String cardUid = rs.getString("card_uid");

                    if (cardUid != null) {
                        resultList.add(new String[]{
                            String.valueOf(globalSrNo++),
                            String.valueOf(sheetNum),
                            cardUid
                        });
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.err.println("Error fetching card records for report: " + e.getMessage());
            AppLog.logError("ERROR: fetching card records for report. ", e);
        }
        return resultList;
    }

    /**
     * Gets the total number of card records matching the specified sheet range
     * and optional search keyword.
     *
     * @param fromSheet starting sheet number (inclusive)
     * @param toSheet ending sheet number (inclusive)
     * @return total number of matching card records
     */
    public int getTotalRecordCount(int fromSheet, int toSheet) {
        String sql = "SELECT COUNT(*) FROM card_records WHERE sheet_number BETWEEN ? AND ?";
        try (Connection conn = SqlConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, fromSheet);
            stmt.setInt(2, toSheet);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.err.println("Error getting total record count: " + e.getMessage());
            AppLog.logError("ERROR: getting total record count. ", e);
        }
        return 0;
    }
}
