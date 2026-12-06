package application.services;

import application.db.SqlConnection;
import application.common.AppLog;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class DataMappingService {

    public static class ScannedRecordDTO {

        public int id;
        public String qr;
        public String pid1;
        public String pid2;
        public String uid1;
        public String uid2;
        public String labelNo;
        public int createdBy;
        public Timestamp createdAt;

        public ScannedRecordDTO(int id, String qr, String pid1, String pid2, String uid1, String uid2, String labelNo, int createdBy, Timestamp createdAt) {
            this.id = id;
            this.qr = qr;
            this.pid1 = pid1;
            this.pid2 = pid2;
            this.uid1 = uid1;
            this.uid2 = uid2;
            this.labelNo = labelNo;
            this.createdBy = createdBy;
            this.createdAt = createdAt;
        }
    }

    public boolean isQrAlreadyScanned(String qr) {
        String query = "SELECT COUNT(*) FROM [dbo].[scanned_items] WHERE qr = ?";
        try (Connection conn = SqlConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, qr);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (Exception ex) {
            AppLog.logError("DataMappingService - isQrAlreadyScanned", ex);
        }
        return false;
    }

    public boolean isUidAlreadyScanned(String uid) {
        String query = "SELECT COUNT(*) FROM [dbo].[scanned_items] WHERE uid1 = ? OR uid2 = ?";
        try (Connection conn = SqlConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, uid);
            ps.setString(2, uid);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (Exception ex) {
            AppLog.logError("DataMappingService - isUidAlreadyScanned", ex);
        }
        return false;
    }

    /**
     * Checks globally if a label_no already exists in the database.
     *
     * @param labelNo
     * @return
     */
    public boolean isLabelNoAlreadyExists(String labelNo) {
        if (labelNo == null || labelNo.trim().isEmpty()) {
            return false;
        }
        String query = "SELECT COUNT(*) FROM [dbo].[scanned_items] WHERE label_no = ?";
        try (Connection conn = SqlConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, labelNo.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (Exception ex) {
            AppLog.logError("DataMappingService - isLabelNoAlreadyExists", ex);
        }
        return false;
    }

    /**
     * Counts how many items the specific user has scanned for their current
     * unlabelled lot batch.
     *
     * @param userId
     * @return
     */
    public int getUserCurrentBatchCount(int userId) {
        String query = "SELECT COUNT(*) FROM [dbo].[scanned_items] WHERE created_by = ? AND (label_no IS NULL OR label_no = '')";
        try (Connection conn = SqlConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (Exception ex) {
            AppLog.logError("DataMappingService - getUserCurrentBatchCount", ex);
        }
        return 0;
    }

    /**
     * Fetches scanned history filtered strictly for the logged-in user.
     *
     * @param userId
     * @return
     */
    public List<ScannedRecordDTO> getUserScannedRecords(int userId) {
        List<ScannedRecordDTO> list = new ArrayList<>();
        String query = "SELECT TOP 100 id, qr, pid1, pid2, uid1, uid2, label_no, created_by, created_at "
                + "FROM [dbo].[scanned_items] "
                + "WHERE created_by = ? "
                + "ORDER BY id DESC";

        try (Connection conn = SqlConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new ScannedRecordDTO(
                            rs.getInt("id"),
                            rs.getString("qr"),
                            rs.getString("pid1"),
                            rs.getString("pid2"),
                            rs.getString("uid1"),
                            rs.getString("uid2"),
                            rs.getString("label_no"),
                            rs.getInt("created_by"),
                            rs.getTimestamp("created_at")
                    ));
                }
            }
        } catch (Exception ex) {
            AppLog.logError("DataMappingService - getUserScannedRecords", ex);
        }
        return list;
    }

    /**
     * Saves the scan item, updates master database, and applies the label_no to
     * the current batch slice if provided.
     *
     * @param qr
     * @param pid1
     * @param userId
     * @param uid1
     * @param pid2
     * @param uid2
     * @param labelNo
     * @return
     */
    public boolean saveScannedItemAndUpdateMaster(String qr, String pid1, String pid2, String uid1, String uid2, int userId, String labelNo) {
        String insertScannedQuery = "INSERT INTO [dbo].[scanned_items] (qr, pid1, pid2, uid1, uid2, label_no, created_by, created_at) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        String updateMasterQuery = "UPDATE [dbo].[master_database] SET inlay_2ups = 'Y', inlay_2ups_created_at = GETDATE() WHERE uid = ?";

        // If a labelNo is provided upon completing the 50th scan, we assign it to this record and any previous unlabelled items of this user's current batch.
        try (Connection conn = SqlConnection.getConnection()) {
            conn.setAutoCommit(false);

            try {
                // 1. Insert into scanned_items with label_no
                try (PreparedStatement psIns = conn.prepareStatement(insertScannedQuery)) {
                    psIns.setString(1, qr);
                    psIns.setString(2, pid1);
                    psIns.setString(3, pid2);
                    psIns.setString(4, uid1);
                    psIns.setString(5, uid2);
                    psIns.setString(6, (labelNo != null && !labelNo.trim().isEmpty()) ? labelNo : null);
                    psIns.setInt(7, userId);
                    psIns.setTimestamp(8, new Timestamp(System.currentTimeMillis()));
                    psIns.executeUpdate();
                }

                // 2. Update master_database for UID 1
                try (PreparedStatement psUp1 = conn.prepareStatement(updateMasterQuery)) {
                    psUp1.setString(1, uid1);
                    psUp1.executeUpdate();
                }

                // 3. Update master_database for UID 2
                try (PreparedStatement psUp2 = conn.prepareStatement(updateMasterQuery)) {
                    psUp2.setString(1, uid2);
                    psUp2.executeUpdate();
                }

                // 2. Insert tracking status entry into current summary & history audit table
                if (labelNo != null && !labelNo.trim().isEmpty()) {
                    String trimmedLabel = labelNo.trim();
                    Timestamp currentTime = new Timestamp(System.currentTimeMillis());

                    // A. Update batch labels on scanned items...
                    String updateBatchLabels = "UPDATE [dbo].[scanned_items] SET label_no = ? WHERE created_by = ? AND (label_no IS NULL OR label_no = '')";
                    try (PreparedStatement psLbl = conn.prepareStatement(updateBatchLabels)) {
                        psLbl.setString(1, trimmedLabel);
                        psLbl.setInt(2, userId);
                        psLbl.executeUpdate();
                    }

                    // B. Insert into current status table (shipment_summary)
                    String insertBoxStatusQuery = "INSERT INTO [dbo].[shipment_summary] (label_no, status_code, created_by, created_at) VALUES (?, ?, ?, ?)";
                    try (PreparedStatement psStatus = conn.prepareStatement(insertBoxStatusQuery)) {
                        psStatus.setString(1, trimmedLabel);
                        psStatus.setString(2, "PRODUCTION");
                        psStatus.setInt(3, userId);
                        psStatus.setTimestamp(4, currentTime);
                        psStatus.executeUpdate();
                    }

                    // C. Insert into history table (shipment_audit_history) matching the same entry
                    String insertAuditHistoryQuery = "INSERT INTO [dbo].[shipment_audit_history] (label_no, status_code, created_by, created_at) VALUES (?, ?, ?, ?)";
                    try (PreparedStatement psAudit = conn.prepareStatement(insertAuditHistoryQuery)) {
                        psAudit.setString(1, trimmedLabel);
                        psAudit.setString(2, "PRODUCTION");
                        psAudit.setInt(3, userId);
                        psAudit.setTimestamp(4, currentTime);
                        psAudit.executeUpdate();
                    }
                }
                conn.commit();
                return true;

            } catch (Exception ex) {
                conn.rollback();
                throw ex;
            } finally {
                conn.setAutoCommit(true);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            AppLog.logError("DataMappingService - saveScannedItemAndUpdateMaster", ex);
            return false;
        }
    }

    public List<Integer> validateDatabaseBatchSlots(String[] uids) {
        List<Integer> missingSlots = new ArrayList<>();
        String selectQuery = "SELECT md.uid FROM master_database md JOIN reel_assignment ra ON ra.reel_no = md.reel_no WHERE md.uid = ?";

        try (Connection conn = SqlConnection.getConnection()) {
            if (conn == null) {
                return missingSlots;
            }
            try (PreparedStatement pstmt = conn.prepareStatement(selectQuery)) {
                for (int i = 1; i <= 2; i++) {
                    pstmt.setString(1, uids[i]);
                    try (ResultSet rs = pstmt.executeQuery()) {
                        if (!rs.next()) {
                            missingSlots.add(i);
                        }
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            AppLog.logError("DataMappingService - validateDatabaseBatchSlots", e);
        }
        return missingSlots;
    }

}
