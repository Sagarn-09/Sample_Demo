package application.services;

import application.common.AppLog;
import application.db.SqlConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class ReportService {

    // Data Transfer Object (DTO) for scanned stock tracking records
    public static class StockRecordDTO {

        public int id;
        public String qr;
        public String pid1;
        public String pid2;
        public String uid1;
        public String uid2;
        public String labelNo;
        public String statusCode;
        public String createdBy;
        public Timestamp createdAt;

        public StockRecordDTO(int id, String qr, String pid1, String pid2, String uid1, String uid2, String labelNo, String createdBy, Timestamp createdAt) {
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

        public StockRecordDTO(int id, String labelNo, String statusCode, String createdBy, Timestamp createdAt) {
            this.id = id;
            this.labelNo = labelNo;
            this.statusCode = statusCode;
            this.createdBy = createdBy;
            this.createdAt = createdAt;
        }

    }

    // =========================================================================
    // 1. PRODUCTION STOCK METHODS
    // =========================================================================
    public List<StockRecordDTO> getProductionStockList(String fromDate, String toDate, int offset, int limit) {
        return getStockListByStatus("PRODUCTION", fromDate, toDate, offset, limit);
    }

    public int getTotalProductionStockCount(String fromDate, String toDate) {
        return getTotalCountByStatus("PRODUCTION", fromDate, toDate);
    }

    // =========================================================================
    // SHARED REUSABLE HELPERS FOR PAGINATED STATUS QUERIES
    // =========================================================================
    private List<StockRecordDTO> getStockListByStatus(String statusCode, String fromDate, String toDate, int offset, int limit) {
        List<StockRecordDTO> list = new ArrayList<>();
        String query = "SELECT ss.id, ss.label_no, ss.status_code, u1.username AS created_by, ss.created_at FROM shipment_summary ss "
                + "LEFT JOIN [dbo].[user] u1 ON ss.created_by = u1.id "
                + "WHERE ss.status_code = ? "
                + "AND CAST(ss.created_at AS DATE) BETWEEN ? AND ? "
                + "ORDER BY ss.id ASC "
                + "OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";

        try (Connection conn = SqlConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, statusCode);
            ps.setString(2, fromDate);
            ps.setString(3, toDate);
            ps.setInt(4, offset);
            ps.setInt(5, limit);

            try (ResultSet rs = ps.executeQuery()) {
                int rowIndex = offset + 1;
                while (rs.next()) {
                    list.add(new StockRecordDTO(
                            rowIndex++,
                            rs.getString("label_no"),
                            rs.getString("status_code"),
                            rs.getString("created_by"),
                            rs.getTimestamp("created_at")
                    ));
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            AppLog.logError("ReportTrackingService - getStockListByStatus [" + statusCode + "]", ex);
        }
        return list;
    }

    private int getTotalCountByStatus(String statusCode, String fromDate, String toDate) {
        String query = "SELECT COUNT(*) FROM [dbo].[shipment_summary] b "
                + "WHERE b.status_code = ? "
                + "AND CAST(b.created_at AS DATE) BETWEEN ? AND ? ";

        try (Connection conn = SqlConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, statusCode);
            ps.setString(2, fromDate);
            ps.setString(3, toDate);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            AppLog.logError("ReportTrackingService - getTotalCountByStatus [" + statusCode + "]", ex);
        }
        return 0;
    }

// =========================================================================
    // 5. LOT-WISE FULL DATA EXPORT METHODS (For Scanned Items Table)
    // =========================================================================
    public List<StockRecordDTO> getLotWiseStockList(String fromDate, String toDate, int offset, int limit) {
        List<StockRecordDTO> list = new ArrayList<>();
        String query = "SELECT s.id, s.qr, s.pid1, s.pid2, s.uid1, s.uid2, s.label_no, u1.username AS created_by, s.created_at "
                + "FROM [dbo].[scanned_items] s "
                + "JOIN [dbo].[shipment_summary] b ON s.label_no = b.label_no "
                + "LEFT JOIN [dbo].[user] u1 ON s.created_by = u1.id "
                + "WHERE b.status_code IN ('DIRECT_CLIENT', 'DELIVERED_CLIENT') "
                + "AND CAST(s.created_at AS DATE) BETWEEN ? AND ? " // Fixed alias from 'ss' to 's'
                + "ORDER BY s.id ASC "
                + "OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";

        try (Connection conn = SqlConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, fromDate);
            ps.setString(2, toDate);
            ps.setInt(3, offset);
            ps.setInt(4, limit);

            try (ResultSet rs = ps.executeQuery()) {
                int rowIndex = offset + 1;
                while (rs.next()) {
                    list.add(new StockRecordDTO(
                            rowIndex++,
                            rs.getString("qr"),
                            rs.getString("pid1"),
                            rs.getString("pid2"),
                            rs.getString("uid1"),
                            rs.getString("uid2"),
                            rs.getString("label_no"),
                            rs.getString("created_by"),
                            rs.getTimestamp("created_at")
                    ));
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            AppLog.logError("ReportTrackingService - getLotWiseStockList", ex);
        }
        return list;
    }

    public int getTotalLotWiseStockCount(String fromDate, String toDate) {
        String query = "SELECT COUNT(*) FROM [dbo].[scanned_items] s "
                + "JOIN [dbo].[shipment_summary] b ON s.label_no = b.label_no "
                + "WHERE b.status_code IN ('DIRECT_CLIENT', 'DELIVERED_CLIENT') " // Aligned status codes with list method
                + "AND CAST(s.created_at AS DATE) BETWEEN ? AND ?"; // Added missing date filter clause and placeholders

        try (Connection conn = SqlConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, fromDate);
            ps.setString(2, toDate);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            AppLog.logError("ReportTrackingService - getTotalLotWiseStockCount", ex);
        }
        return 0;
    }
}
