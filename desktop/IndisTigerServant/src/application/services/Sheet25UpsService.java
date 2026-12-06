package application.services;

import application.bean.CardDataDTO;
import application.bean.Sheet25UpsDTO;
import application.common.AppLog;
import application.db.SqlConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Sheet25UpsService {

    // Get Total FileHeader Count
    public int getTotalSheet25UpsCount() {
        int count = 0;
        String query = "SELECT COUNT(*) FROM dbo.FileHeader";
        try (Connection conn = SqlConnection.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(query)) {
            if (rs.next()) {
                count = rs.getInt(1);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            AppLog.logError("Failed to get total FileHeader count.", ex);
        }
        return count;
    }

    // Get 25 UPS Paginated Records
    public List<Sheet25UpsDTO> getSheet25UpsPaginated(int offset, int pageSize) {
        List<Sheet25UpsDTO> list = new ArrayList<>();
        String query
                = "SELECT fh.id, fh.filename, fh.batchNo, "
                + "fh.noOfRecord AS noOfTotalRecord, "
                + "(SELECT COUNT(*) FROM dbo.FileDetails fd WHERE fd.fileHeaderId = fh.id "
                + " AND fd.isPrint = 1 AND fd.isProblem = 0 AND fd.problemType = 'OK'"
                + ") AS noOfCorrectRecord, "
                + "COALESCE(u.username, CAST(fh.createdBy AS VARCHAR(100))) AS createdBy, "
                + "fh.createdAt "
                + "FROM dbo.FileHeader fh "
                + "LEFT JOIN dbo.[user] u ON fh.createdBy = u.id "
                + "ORDER BY fh.id DESC "
                + "OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";

        try (Connection conn = SqlConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, offset);
            ps.setInt(2, pageSize);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Sheet25UpsDTO dto = new Sheet25UpsDTO();
                    dto.setId(rs.getInt("id"));
                    dto.setFilename(rs.getString("filename"));
                    dto.setBatchNo(rs.getString("batchNo"));
                    dto.setNoOfTotalRecord(rs.getInt("noOfTotalRecord"));
                    dto.setNoOfCorrectRecord(rs.getInt("noOfCorrectRecord"));
                    dto.setCreatedBy(rs.getString("createdBy"));
                    dto.setCreatedAt(rs.getTimestamp("createdAt"));
                    list.add(dto);
                }
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            AppLog.logError("Failed to load paginated 25 UPS records.", ex);
        }

        return list;
    }

    // Get Card Data By Selected Batch Number
    public List<CardDataDTO> getCardDataByBatchNo(String batchNo) {
        List<CardDataDTO> list = new ArrayList<>();
        String query
                = "SELECT fd.itsId, fd.englishCardName, fd.arabicCardName "
                + "FROM dbo.FileDetails fd INNER JOIN dbo.FileHeader fh ON fd.fileHeaderId = fh.id "
                + "WHERE fh.batchNo = ? AND fd.isPrint = 1 AND fd.isProblem = 0 AND fd.problemType = 'OK' "
                + "ORDER BY fd.id ASC";

        try (Connection conn = SqlConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, batchNo);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    CardDataDTO dto = new CardDataDTO();
                    dto.setItsId(rs.getString("itsId"));
                    dto.setEnglishName(rs.getString("englishCardName"));
                    dto.setArabicName(rs.getString("arabicCardName"));
//                    dto.setPhoto(rs.getString("itsId") + ".jpg");
                    
                     String PHOTO_PATH = "C:/Users/A/Desktop/Photo.jpg";
                     dto.setPhoto(PHOTO_PATH);
                    
                    list.add(dto);
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            AppLog.logError("Failed to get card data for batch number: " + batchNo, ex);
        }
        return list;
    }
}
