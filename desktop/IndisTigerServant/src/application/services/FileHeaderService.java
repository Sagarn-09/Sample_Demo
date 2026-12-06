package application.services;
// or application.dao

import application.bean.FileHeaderDTO;
import application.common.AppLog;
import application.db.SqlConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class FileHeaderService {

    public int getTotalFileHeaderCount() {
        int count = 0;
        String query = "SELECT COUNT(*) FROM [dbo].[FileHeader]";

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

    public List<FileHeaderDTO> getFileHeadersPaginated(int offset, int pageSize) {
        List<FileHeaderDTO> list = new ArrayList<>();
        String query = "SELECT fh.id, fh.filename, fh.batchNo, fh.noOfRecord, "
                + "COALESCE(u.username, CAST(fh.createdBy AS VARCHAR(100))) AS createdBy, "
                + "fh.createdAt "
                + "FROM [dbo].[FileHeader] fh "
                + "LEFT JOIN [dbo].[user] u ON fh.createdBy = u.id "
                + "ORDER BY fh.id DESC "
                + "OFFSET ? ROWS FETCH NEXT ? ROWS ONLY;";

        try (Connection conn = SqlConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, offset);
            ps.setInt(2, pageSize);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    FileHeaderDTO dto = new FileHeaderDTO();
                    dto.setId(rs.getInt("id"));
                    dto.setFilename(rs.getString("filename"));
                    dto.setBatchNo(rs.getString("batchNo"));
                    dto.setNoOfRecord(rs.getInt("noOfRecord"));
                    dto.setCreatedBy(rs.getString("createdBy"));
                    dto.setCreatedAt(rs.getTimestamp("createdAt"));
                    list.add(dto);
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            AppLog.logError("Failed to load paginated FileHeader records.", ex);
        }
        return list;
    }

}
