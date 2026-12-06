package application.services;

import application.common.Common;
import application.db.SqlConnection;
import application.master.storeandallocation.ResponseFileView.ResponseCode;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ResponseFileService {

    public static class BatchOption {

        private final int id;
        private final String batchNo;

        public BatchOption(int id, String batchNo) {
            this.id = id;
            this.batchNo = batchNo;
        }

        public int getId() {
            return id;
        }

        public String getBatchNo() {
            return batchNo;
        }

        @Override
        public String toString() {
            return batchNo;
        }
    }

    public static class SaveResult {

        private final String problemType;
        private final int updatedRows;
        private final int okCount;
        private final int problemCount;
        private final Map<String, Integer> codeCounts;

        public SaveResult(String problemType, int updatedRows) {
            this(problemType, updatedRows, 0, 0, new LinkedHashMap<>());
        }

        public SaveResult(
                String problemType,
                int updatedRows,
                int okCount,
                int problemCount,
                Map<String, Integer> codeCounts) {
            this.problemType = problemType;
            this.updatedRows = updatedRows;
            this.okCount = okCount;
            this.problemCount = problemCount;
            this.codeCounts = codeCounts != null ? codeCounts : new LinkedHashMap<>();
        }

        public String getProblemType() {
            return problemType;
        }

        public int getUpdatedRows() {
            return updatedRows;
        }

        public int getOkCount() {
            return okCount;
        }

        public int getProblemCount() {
            return problemCount;
        }

        public Map<String, Integer> getCodeCounts() {
            return codeCounts;
        }
    }

    private static class FileDetailRecord {

        final long id;
        final String batchNo;
        final String srNo;
        final String itsId;
        final String hofId;
        final String englishCardName;
        final String arabicCardName;
        final String jamiaat;
        final String jamaat;
        final String countryOfCurier;
        final String addressOfCourier;
        final String photoLink;
        final String cardPreviewLink;

        FileDetailRecord(
                long id,
                String batchNo,
                String srNo,
                String itsId,
                String hofId,
                String englishCardName,
                String arabicCardName,
                String jamiaat,
                String jamaat,
                String countryOfCurier,
                String addressOfCourier,
                String photoLink,
                String cardPreviewLink) {
            this.id = id;
            this.batchNo = batchNo;
            this.srNo = srNo;
            this.itsId = itsId;
            this.hofId = hofId;
            this.englishCardName = englishCardName;
            this.arabicCardName = arabicCardName;
            this.jamiaat = jamiaat;
            this.jamaat = jamaat;
            this.countryOfCurier = countryOfCurier;
            this.addressOfCourier = addressOfCourier;
            this.photoLink = photoLink;
            this.cardPreviewLink = cardPreviewLink;
        }
    }

    public List<BatchOption> getAvailableBatches() throws SQLException {
        List<BatchOption> batches = new ArrayList<>();
        batches.add(new BatchOption(-1, "-- Select Batch No --"));

        String query = "SELECT id, batchNo FROM [dbo].[FileHeader] ORDER BY id DESC";
        try (Connection conn = SqlConnection.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                int id = rs.getInt("id");
                String batchNo = rs.getString("batchNo");
                batches.add(new BatchOption(id, batchNo));
            }
        }
        return batches;
    }

    public Map<String, Boolean> getBatchProcessStatus(int fileHeaderId) throws SQLException {
        Map<String, Boolean> statusMap = new HashMap<>();

        String query
                = "SELECT "
                + "    CAST(MIN(CAST(FD.isResponse AS INT)) AS BIT) AS isResponse, "
                + "    CAST(MIN(CAST(FD.isCheckResponse AS INT)) AS BIT) AS isCheckResponse, "
                + "    CAST(MIN(CAST(FD.isPrint AS INT)) AS BIT) AS isPrint "
                + "FROM [dbo].[FileDetails] FD "
                + "JOIN [dbo].[FileHeader] FH ON FD.fileHeaderId = FH.id "
                + "WHERE FH.id = ?";

        boolean isRes = false;
        boolean isChk = false;
        boolean isPrn = false;

        try (Connection conn = SqlConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, fileHeaderId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    isRes = rs.getBoolean("isResponse");
                    isChk = rs.getBoolean("isCheckResponse");
                    isPrn = rs.getBoolean("isPrint");
                }
            }
        }

        statusMap.put("RES", isRes);
        statusMap.put("CHK", isChk);
        statusMap.put("PRN", isPrn);
        return statusMap;
    }

    public int saveResponseProcess(int fileHeaderId) throws SQLException {
        String updateSql
                = "UPDATE [dbo].[FileDetails] "
                + "SET isResponse = 1, "
                + "    responseDate = GETDATE() "
                + "WHERE fileHeaderId = ?";

        try (Connection conn = SqlConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(updateSql)) {
            pstmt.setInt(1, fileHeaderId);
            return pstmt.executeUpdate();
        }
    }

    public SaveResult saveCheckResponseProcess(int fileHeaderId) throws SQLException {
        String selectSql
                = "SELECT FD.id, FH.batchNo, FD.srNo, FD.itsId, FD.hofId, "
                + "       FD.englishCardName, FD.arabicCardName, FD.jamiaat, FD.jamaat, "
                + "       FD.countryOfCurier, FD.addressOfCourier, FD.photoLink, FD.cardPreviewLink "
                + "FROM [dbo].[FileDetails] FD "
                + "JOIN [dbo].[FileHeader] FH ON FD.fileHeaderId = FH.id "
                + "WHERE FD.fileHeaderId = ? "
                + "ORDER BY FD.id";

        String updateRowSql
                = "UPDATE [dbo].[FileDetails] "
                + "SET isProblem = ?, "
                + "    problemType = ?, "
                + "    isCheckResponse = 1, "
                + "    checkResDate = GETDATE() "
                + "WHERE id = ?";

        List<FileDetailRecord> records = new ArrayList<>();

        try (Connection conn = SqlConnection.getConnection(); PreparedStatement selectStmt = conn.prepareStatement(selectSql)) {
            selectStmt.setInt(1, fileHeaderId);
            try (ResultSet rs = selectStmt.executeQuery()) {
                while (rs.next()) {
                    records.add(new FileDetailRecord(
                            rs.getLong("id"),
                            rs.getString("batchNo"),
                            rs.getString("srNo"),
                            rs.getString("itsId"),
                            rs.getString("hofId"),
                            rs.getString("englishCardName"),
                            rs.getString("arabicCardName"),
                            rs.getString("jamiaat"),
                            rs.getString("jamaat"),
                            rs.getString("countryOfCurier"),
                            rs.getString("addressOfCourier"),
                            rs.getString("photoLink"),
                            rs.getString("cardPreviewLink")
                    ));
                }
            }

            int updatedRows = 0;
            int okCount = 0;
            int problemCount = 0;
            Map<String, Integer> codeCounts = new LinkedHashMap<>();

            try (PreparedStatement updateStmt = conn.prepareStatement(updateRowSql)) {
                for (FileDetailRecord rec : records) {
                    ResponseCode code = evaluateRow(rec);
                    boolean isProblem = (code != ResponseCode.OK);
                    String problemType = code.getCode();

                    if (isProblem) {
                        problemCount++;
                    } else {
                        okCount++;
                    }
                    codeCounts.put(problemType, codeCounts.getOrDefault(problemType, 0) + 1);

                    updateStmt.setBoolean(1, isProblem);
                    updateStmt.setString(2, problemType);
                    updateStmt.setLong(3, rec.id);
                    updatedRows += updateStmt.executeUpdate();
                }
            }

            String summaryStatus;
            if (records.isEmpty()) {
                summaryStatus = "NO_RECORDS";
            } else if (problemCount == 0) {
                summaryStatus = ResponseCode.OK.getCode();
            } else {
                summaryStatus = problemCount + " Problem / " + okCount + " OK";
            }

            return new SaveResult(summaryStatus, updatedRows, okCount, problemCount, codeCounts);
        }
    }

    public int savePrintProcess(int fileHeaderId) throws SQLException {
        String updateSql
                = "UPDATE [dbo].[FileDetails] "
                + "SET isPrint = 1, "
                + "    printDate = GETDATE() "
                + "WHERE fileHeaderId = ?";

        try (Connection conn = SqlConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(updateSql)) {
            pstmt.setInt(1, fileHeaderId);
            return pstmt.executeUpdate();
        }
    }

    public int exportResCsv(String batchNo, File targetFile) throws SQLException, IOException {
        String sql
                = "SELECT FD.srNo, FD.itsId "
                + "FROM [dbo].[FileDetails] FD "
                + "JOIN [dbo].[FileHeader] FH ON FD.fileHeaderId = FH.id "
                + "WHERE FH.batchNo = ? "
                + "ORDER BY FD.srNo";

        List<String> rows = new ArrayList<>();
        try (Connection conn = SqlConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, batchNo);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    String srNo = nullToEmpty(rs.getString("srNo"));
                    String itsId = nullToEmpty(rs.getString("itsId"));
                    rows.add(srNo + "^" + itsId);
                }
            }
        }

        writeDelimitedFile(targetFile, batchNo, rows.size(), "RES", rows);
        return rows.size();
    }

    public int exportChkCsv(String batchNo, File targetFile) throws SQLException, IOException {
        String sql
                = "SELECT FD.srNo, FD.itsId, FD.problemType "
                + "FROM [dbo].[FileDetails] FD "
                + "JOIN [dbo].[FileHeader] FH ON FD.fileHeaderId = FH.id "
                + "WHERE FH.batchNo = ? "
                + "ORDER BY FD.srNo";

        List<String> rows = new ArrayList<>();
        try (Connection conn = SqlConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, batchNo);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    String srNo = nullToEmpty(rs.getString("srNo"));
                    String itsId = nullToEmpty(rs.getString("itsId"));
                    String problemType = nullToEmpty(rs.getString("problemType"));
                    rows.add(srNo + "^" + itsId + "^" + problemType);
                }
            }
        }

        writeDelimitedFile(targetFile, batchNo, rows.size(), "CHK", rows);
        return rows.size();
    }

    public int exportPrnCsv(String batchNo, File targetFile) throws SQLException, IOException {
        String sql
                = "SELECT FD.srNo, FD.itsId "
                + "FROM [dbo].[FileDetails] FD "
                + "JOIN [dbo].[FileHeader] FH ON FD.fileHeaderId = FH.id "
                + "WHERE FH.batchNo = ? AND FD.isProblem = 0 AND FD.isCheckResponse = 1 "
                + "ORDER BY FD.srNo";

        List<String> rows = new ArrayList<>();
        try (Connection conn = SqlConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, batchNo);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    String srNo = nullToEmpty(rs.getString("srNo"));
                    String itsId = nullToEmpty(rs.getString("itsId"));
                    rows.add(srNo + "^" + itsId);
                }
            }
        }

        writeDelimitedFile(targetFile, batchNo, rows.size(), "PRN", rows);
        return rows.size();
    }

    public int exportPrdCsv(String batchNo, File targetFile) throws SQLException, IOException {
        String sql
                = "SELECT FD.srNo, FD.itsId, FD.hfUID, FD.uhfTID "
                + "FROM [dbo].[FileDetails] FD "
                + "JOIN [dbo].[FileHeader] FH ON FD.fileHeaderId = FH.id "
                + "WHERE FD.isProblem = 0 AND FD.problemType = 'OK' "
                + "AND FD.isCheckResponse = 1 AND FH.batchNo = ? "
                + "ORDER BY FD.srNo";

        List<String> rows = new ArrayList<>();
        try (Connection conn = SqlConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, batchNo);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    String srNo = nullToEmpty(rs.getString("srNo"));
                    String itsNo = nullToEmpty(rs.getString("itsId"));
                    String uid = nullToEmpty(rs.getString("hfUID"));
                    String hid = nullToEmpty(rs.getString("uhfTID"));
                    rows.add(srNo + "^" + itsNo + "^" + uid + "^" + hid);
                }
            }
        }

        writeDelimitedFile(targetFile, batchNo, rows.size(), "PRD", rows);
        return rows.size();
    }

    public int exportStsCsv(String batchNo, File targetFile) throws SQLException, IOException {
        String sql
                = "SELECT FD.srNo, FD.itsId, '' AS pkg, '' AS awbNo, '' AS date, '' AS status "
                + "FROM [dbo].[FileDetails] FD "
                + "JOIN [dbo].[FileHeader] FH ON FD.fileHeaderId = FH.id "
                + "WHERE FD.isProblem = 0 AND FD.problemType = 'OK' "
                + "AND FD.isCheckResponse = 1 AND FH.batchNo = ? "
                + "ORDER BY FD.srNo";

        List<String> rows = new ArrayList<>();
        try (Connection conn = SqlConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, batchNo);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    String srNo = nullToEmpty(rs.getString("srNo"));
                    String itsNo = nullToEmpty(rs.getString("itsId"));
                    String pkg = nullToEmpty(rs.getString("pkg"));
                    String awb = nullToEmpty(rs.getString("awbNo"));
                    String date = nullToEmpty(rs.getString("date"));
                    String status = nullToEmpty(rs.getString("status"));
                    rows.add(srNo + "^" + itsNo + "^" + pkg + "^" + awb + "^" + date + "^" + status);
                }
            }
        }

        writeDelimitedFile(targetFile, batchNo, rows.size(), "STS", rows);
        return rows.size();
    }

    private ResponseCode evaluateRow(FileDetailRecord rec) {
        String itsId = safeTrim(rec.itsId);
        if (!isValidEightDigitId(itsId)) {
            return ResponseCode.ITM;
        }

        String hofId = safeTrim(rec.hofId);
        if (!isValidEightDigitId(hofId)) {
            return ResponseCode.HOF;
        }

        String englishName = safeTrim(rec.englishCardName);
        if (!isValidEnglishName(englishName)) {
            return ResponseCode.NME;
        }

        String arabicName = safeTrim(rec.arabicCardName);
        if (!isValidArabicName(arabicName)) {
            return ResponseCode.NMA;
        }

        if (!isValidPhoto(rec.batchNo, itsId, rec.photoLink)) {
            return ResponseCode.PHO;
        }

        if (!isValidPreview(rec.cardPreviewLink)) {
            return ResponseCode.PRV;
        }

        if (safeTrim(rec.addressOfCourier).isEmpty()) {
            return ResponseCode.ADD;
        }

        if (safeTrim(rec.jamiaat).isEmpty()) {
            return ResponseCode.JMI;
        }

        if (safeTrim(rec.jamaat).isEmpty()) {
            return ResponseCode.JMA;
        }

        if (safeTrim(rec.countryOfCurier).isEmpty()) {
            return ResponseCode.CNT;
        }

        return ResponseCode.OK;
    }

    private boolean isValidEightDigitId(String value) {
        return value != null && value.matches("\\d{8}");
    }

    private boolean isValidEnglishName(String name) {
        if (name == null || name.isEmpty()) {
            return false;
        }
        return name.matches("[A-Za-z][A-Za-z0-9 .,'()-]*");
    }

    private boolean isValidArabicName(String name) {
        if (name == null || name.isEmpty()) {
            return false;
        }
        boolean hasArabic = false;
        for (int i = 0; i < name.length(); i++) {
            char ch = name.charAt(i);
            if (Character.isISOControl(ch)) {
                return false;
            }
            Character.UnicodeBlock block = Character.UnicodeBlock.of(ch);
            if (block == Character.UnicodeBlock.ARABIC
                    || block == Character.UnicodeBlock.ARABIC_SUPPLEMENT
                    || block == Character.UnicodeBlock.ARABIC_EXTENDED_A
                    || block == Character.UnicodeBlock.ARABIC_PRESENTATION_FORMS_A
                    || block == Character.UnicodeBlock.ARABIC_PRESENTATION_FORMS_B) {
                hasArabic = true;
            }
        }
        return hasArabic;
    }

    private boolean isValidPhoto(String batchNo, String itsId, String photoLink) {
        String link = safeTrim(photoLink);
        if (isHttpOrHttpsUrl(link)) {
            return isValidHttpUrl(link);
        }

        String cleanBatch = safeTrim(batchNo);
        if (!cleanBatch.isEmpty() && isValidEightDigitId(itsId)) {
            File expectedPhoto = new File(new File(Common.photoPath, cleanBatch), itsId + ".jpg");
            if (expectedPhoto.exists() && expectedPhoto.isFile() && expectedPhoto.length() > 0) {
                return true;
            }
        }

        if (!link.isEmpty()) {
            File linkedFile = new File(link);
            return linkedFile.exists() && linkedFile.isFile() && linkedFile.length() > 0;
        }

        return false;
    }

    private boolean isValidPreview(String cardPreviewLink) {
        String link = safeTrim(cardPreviewLink);
        if (link.isEmpty()) {
            return false;
        }
        if (isHttpOrHttpsUrl(link)) {
            return isValidHttpUrl(link);
        }
        File previewFile = new File(link);
        return previewFile.exists() && previewFile.isFile() && previewFile.length() > 0;
    }

    private boolean isHttpOrHttpsUrl(String value) {
        if (value == null) {
            return false;
        }
        String lower = value.toLowerCase();
        return lower.startsWith("http://") || lower.startsWith("https://");
    }

    private boolean isValidHttpUrl(String url) {
        try {
            URI uri = URI.create(url);
            String scheme = uri.getScheme();
            String host = uri.getHost();
            return ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme))
                    && host != null && !host.trim().isEmpty();
        } catch (Exception ex) {
            return false;
        }
    }

    private void writeDelimitedFile(
            File targetFile,
            String batchNo,
            int recordCount,
            String fileType,
            List<String> dataLines) throws IOException {
        File parent = targetFile.getParentFile();
        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }

        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(targetFile), StandardCharsets.UTF_8))) {
            writer.write("HD^" + nullToEmpty(batchNo) + "^" + recordCount + "^" + fileType);
            writer.newLine();
            for (String line : dataLines) {
                writer.write(line);
                writer.newLine();
            }
            writer.flush();
        }
    }

    private String nullToEmpty(String value) {
        return value == null ? "" : value.trim();
    }

    private String safeTrim(String value) {
        return value == null ? "" : value.trim();
    }
}
