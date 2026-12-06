package application.services;

import application.bean.FileHeaderDTO;
import application.common.AppLog;
import application.common.Common;
import application.db.SqlConnection;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URI;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.imageio.ImageIO;

public class FileHeaderAndDetailsService {

    private static final String OUTPUT_EXT = "jpg";
    private static final String PHOTOS_SUBFOLDER = "Photos";
    private static final String CARD_PREVIEW_SUBFOLDER = "Card Preview";

    private static final String PROXY_HOST = "192.168.10.251";
    private static final int PROXY_PORT = 3128;

    private static final int CONNECT_TIMEOUT_MS = 15_000;
    private static final int READ_TIMEOUT_MS = 20_000;
    private static final int MAX_RETRIES = 2;

    private static final String INSERT_FILE_HEADER_SQL
            = "INSERT INTO [dbo].[FileHeader] (filename, batchNo, noOfRecord, createdBy, createdAt) "
            + "VALUES (?, ?, ?, ?, ?)";

    private static final String INSERT_FILE_DETAILS_SQL
            = "INSERT INTO [dbo].[FileDetails] ("
            + "fileHeaderId, srNo, itsId, hofId, englishCardName, arabicCardName, "
            + "jamiaat, jamaat, countryOfCurier, addressOfCourier, mobileNo, "
            + "photoLink, cardPreviewLink, createdBy, createdAt, "
            + "isProblem, problemType, isResponse, responseDate, "
            + "isCheckResponse, checkResDate, isPrint, printDate, "
            + "isProduction, productionDate, hfUID, uifReadDate, uhfTID, tidReadDate"
            + ") VALUES ("
            + "?, ?, ?, ?, ?, ?, "
            + "?, ?, ?, ?, ?, "
            + "?, ?, ?, ?, "
            + "?, ?, ?, ?, "
            + "?, ?, ?, ?, "
            + "?, ?, ?, ?, ?, ?"
            + ")";

    public FileHeaderDTO saveFileHeaderAndDetails(File csvFile, List<List<String>> parsedRows, String createdBy)
            throws SQLException {
        if (csvFile == null) {
            throw new IllegalArgumentException("CSV file cannot be null.");
        }
        if (parsedRows == null || parsedRows.size() < 2) {
            throw new IllegalArgumentException(
                    "CSV file must contain a header line (HD^BatchNo^Count^DTA) and a column title line.");
        }

        HeaderMetadata header = validateAndParseHeader(parsedRows.get(0), parsedRows.size() - 2);
        List<String> columnTitles = parsedRows.get(1);
        List<List<String>> dataRows = parsedRows.subList(2, parsedRows.size());
        Timestamp now = Timestamp.from(Instant.now());

        validateDataRows(columnTitles, dataRows);

        try (Connection conn = SqlConnection.getConnection()) {
            conn.setAutoCommit(false);

            try {
                int fileHeaderId = insertFileHeader(conn, csvFile.getName(), header, createdBy, now);
                int insertedDetailsCount = insertFileDetails(
                        conn, fileHeaderId, header.batchNo, columnTitles, dataRows, createdBy, now);

                conn.commit();

                FileHeaderDTO savedHeader = new FileHeaderDTO();
                savedHeader.setId(fileHeaderId);
                savedHeader.setFilename(csvFile.getName());
                savedHeader.setBatchNo(header.batchNo);
                savedHeader.setNoOfRecord(insertedDetailsCount);
                savedHeader.setCreatedBy(createdBy);
                savedHeader.setCreatedAt(now);
                return savedHeader;

            } catch (Exception ex) {
                try {
                    conn.rollback();
                    AppLog.logError("Rolled back FileHeader/FileDetails transaction for: " + csvFile.getName(), ex);
                } catch (SQLException rollbackEx) {
                    AppLog.logError("Failed to rollback FileHeader/FileDetails transaction.", rollbackEx);
                }
                if (ex instanceof SQLException) {
                    throw (SQLException) ex;
                }
                if (ex instanceof IllegalArgumentException) {
                    throw (IllegalArgumentException) ex;
                }
                throw new SQLException("Failed while saving FileHeader and FileDetails.", ex);
            } finally {
                try {
                    conn.setAutoCommit(true);
                } catch (SQLException ignored) {
                }
            }
        }
    }

    private void validateDataRows(List<String> columnTitles, List<List<String>> dataRows) {
        int expectedCols = columnTitles.size();
        List<String> errors = new ArrayList<>();

        for (int i = 0; i < dataRows.size(); i++) {
            int dataRowNumber = i + 1;
            int fileLineNumber = i + 3;
            List<String> row = dataRows.get(i);

            if (row == null) {
                errors.add("Data row " + dataRowNumber + " (file line " + fileLineNumber + ") is null/empty.");
                continue;
            }

            if (row.size() != expectedCols) {
                int diff = expectedCols - row.size();
                String reason = diff > 0
                        ? "missing " + diff + " '^' delimiter(s) / column(s)"
                        : "has " + Math.abs(diff) + " extra '^' delimiter(s) / column(s)";

                String preview = String.join("^", row);
                if (preview.length() > 140) {
                    preview = preview.substring(0, 140) + "...";
                }

                errors.add("Row " + dataRowNumber + " (line " + fileLineNumber + "): expected "
                        + expectedCols + " columns (" + String.join(", ", columnTitles) + ")." + "\n"
                        + "found " + row.size() + " (" + reason + "). " + "\n"
                        + "Preview: [" + preview + "]");
            }
        }

        if (!errors.isEmpty()) {
            throw new IllegalArgumentException(
                    "CSV column/delimiter mismatch detected in " + errors.size() + " row(s):\n"
                    + String.join("\n", errors));
        }
    }

    private HeaderMetadata validateAndParseHeader(List<String> headerParts, int actualDataRows) {
        if (headerParts.size() != 4) {
            throw new IllegalArgumentException(
                    "Invalid header format. Expected 4 '^'-separated parts (HD^BatchNo^RecordCount^DTA), got "
                    + headerParts.size() + ".");
        }

        String prefix = headerParts.get(0);
        String batchNo = headerParts.get(1);
        String expectedCountStr = headerParts.get(2);
        String fileType = headerParts.get(3);

        if (!"HD".equals(prefix)) {
            throw new IllegalArgumentException("Invalid header prefix. Expected 'HD', found '" + prefix + "'.");
        }
        if (batchNo.isEmpty() || batchNo.length() != 11) {
            throw new IllegalArgumentException(
                    "Invalid Batch No '" + batchNo + "'. Batch No is compulsory and must be 11 characters.");
        }

        int expectedRecordCount;
        try {
            expectedRecordCount = Integer.parseInt(expectedCountStr);
            if (expectedRecordCount < 0) {
                throw new NumberFormatException("Negative count");
            }
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(
                    "Invalid record count in header: '" + expectedCountStr + "'. Must be a non-negative integer.");
        }

        if (!"DTA".equals(fileType)) {
            throw new IllegalArgumentException("Invalid file type in header. Expected 'DTA', found '" + fileType + "'.");
        }
        if (actualDataRows != expectedRecordCount) {
            throw new IllegalArgumentException(
                    "Record count mismatch! Header expects " + expectedRecordCount
                    + " record(s), but file contains " + actualDataRows + " data row(s).");
        }

        return new HeaderMetadata(batchNo, expectedRecordCount);
    }

    private int insertFileHeader(Connection conn, String fileName, HeaderMetadata header,
            String createdBy, Timestamp createdAt) throws SQLException {

        String checkSql = "SELECT TOP 1 id FROM [dbo].[FileHeader] WHERE batchNo = ?";
        try (PreparedStatement checkPs = conn.prepareStatement(checkSql)) {
            checkPs.setString(1, header.batchNo);
            try (ResultSet rs = checkPs.executeQuery()) {
                if (rs.next()) {
                    throw new IllegalArgumentException(
                            "Batch No '" + header.batchNo + "' is already uploaded (Record ID: " + rs.getInt("id") + ").");
                }
            }
        }

        try (PreparedStatement ps = conn.prepareStatement(
                INSERT_FILE_HEADER_SQL, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, fileName);
            ps.setString(2, header.batchNo);
            ps.setInt(3, header.expectedRecordCount);
            ps.setString(4, createdBy);
            ps.setTimestamp(5, createdAt);

            int affected = ps.executeUpdate();
            if (affected == 0) {
                throw new SQLException("Inserting into [dbo].[FileHeader] affected 0 rows.");
            }

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1);
                }
                throw new SQLException("Failed to retrieve generated ID for [dbo].[FileHeader].");
            }
        }
    }

    private int insertFileDetails(Connection conn, int fileHeaderId, String batchNo,
            List<String> columnTitles, List<List<String>> dataRows, String createdBy, Timestamp createdAt)
            throws SQLException {

        if (dataRows.isEmpty()) {
            return 0;
        }

        Map<String, Integer> colMap = buildColumnIndexMap(columnTitles);
        int expectedColumnCount = columnTitles.size();

        int srNoIdx = getIndex(colMap, 0, "Sr No");
        int itsIdIdx = getIndex(colMap, 1, "ITS_ID");
        int hofIdIdx = getIndex(colMap, 2, "HOF_ID");
        int engNameIdx = getIndex(colMap, 3, "English_Card_Name");
        int arbNameIdx = getIndex(colMap, 4, "Arabic_Card_Name");
        int jamiaatIdx = getIndex(colMap, 5, "Jamiaat");
        int jamaatIdx = getIndex(colMap, 6, "Jamaat");
        int countryIdx = getIndex(colMap, 7, "Country_Of_Courier");
        int addressIdx = getIndex(colMap, 8, "Address_of_Courier");
        int mobileIdx = getIndex(colMap, 9, "Mob_No");
        int photoIdx = getIndex(colMap, 10, "PhotoLink");
        int previewIdx = getIndex(colMap, 11, "Card_Preview_Link");

        Path photosDir = resolveBatchSubDir(PHOTOS_SUBFOLDER, batchNo);
        Path cardPreviewDir = resolveBatchSubDir(CARD_PREVIEW_SUBFOLDER, batchNo);

        AppLog.log("photosDir : " + photosDir);
        AppLog.log("cardPreviewDir : " + cardPreviewDir);

        try (PreparedStatement ps = conn.prepareStatement(INSERT_FILE_DETAILS_SQL)) {
            int batchCounter = 0;
            int totalInserted = 0;

            for (int i = 0; i < dataRows.size(); i++) {
                int fallbackSrNo = i + 1;
                List<String> row = dataRows.get(i);

                if (row.size() != expectedColumnCount) {
                    throw new IllegalArgumentException(
                            "Malformed CSV row " + fallbackSrNo + ": expected " + expectedColumnCount
                            + " '^'-separated columns, but found " + row.size() + ".");
                }

                Integer srNo = parseNullableInt(getValue(row, srNoIdx));
                if (srNo == null) {
                    srNo = fallbackSrNo;
                }

                String itsId = nullIfEmpty(getValue(row, itsIdIdx));
                String mobileNo = nullIfEmpty(getValue(row, mobileIdx));
                if (mobileNo != null && mobileNo.length() > 30) {
                    throw new IllegalArgumentException(
                            "Invalid mobileNo at row " + fallbackSrNo + " (length " + mobileNo.length()
                            + " > 30): '" + mobileNo + "'");
                }

                String photoLink = nullIfEmpty(getValue(row, photoIdx));
                String previewLink = nullIfEmpty(getValue(row, previewIdx));

                ps.setInt(1, fileHeaderId);
                ps.setInt(2, srNo);
                ps.setString(3, itsId);
                ps.setString(4, nullIfEmpty(getValue(row, hofIdIdx)));
                ps.setString(5, nullIfEmpty(getValue(row, engNameIdx)));
                ps.setString(6, nullIfEmpty(getValue(row, arbNameIdx)));
                ps.setString(7, nullIfEmpty(getValue(row, jamiaatIdx)));
                ps.setString(8, nullIfEmpty(getValue(row, jamaatIdx)));
                ps.setString(9, nullIfEmpty(getValue(row, countryIdx)));
                ps.setString(10, nullIfEmpty(getValue(row, addressIdx)));
                ps.setString(11, mobileNo);

                if (photosDir != null && photoLink != null) {
                    downloadAndSaveAsJpg(itsId, photoLink, photosDir, PHOTOS_SUBFOLDER);
                }
                if (cardPreviewDir != null && previewLink != null) {
                    downloadAndSaveAsJpg(itsId, previewLink, cardPreviewDir, CARD_PREVIEW_SUBFOLDER);
                }

                ps.setString(12, photoLink);
                ps.setString(13, previewLink);
                ps.setString(14, createdBy);
                ps.setTimestamp(15, createdAt);

                ps.setBoolean(16, false);
                ps.setNull(17, java.sql.Types.VARCHAR);
                ps.setBoolean(18, false);
                ps.setNull(19, java.sql.Types.TIMESTAMP);
                ps.setBoolean(20, false);
                ps.setNull(21, java.sql.Types.TIMESTAMP);
                ps.setBoolean(22, false);
                ps.setNull(23, java.sql.Types.TIMESTAMP);
                ps.setBoolean(24, false);
                ps.setNull(25, java.sql.Types.TIMESTAMP);
                ps.setNull(26, java.sql.Types.VARCHAR);
                ps.setNull(27, java.sql.Types.TIMESTAMP);
                ps.setNull(28, java.sql.Types.VARCHAR);
                ps.setNull(29, java.sql.Types.TIMESTAMP);

                ps.addBatch();
                batchCounter++;

                if (batchCounter == 500) {
                    int[] counts = ps.executeBatch();
                    totalInserted += sumBatchCounts(counts);
                    batchCounter = 0;
                }
            }

            if (batchCounter > 0) {
                int[] counts = ps.executeBatch();
                totalInserted += sumBatchCounts(counts);
            }

            return totalInserted;
        }
    }

    private Path resolveBatchSubDir(String subFolder, String batchNo) {
        if (Common.photoPath == null || Common.photoPath.trim().isEmpty()) {
            AppLog.log("Common.photosPath is not configured; skipping " + subFolder + " download.");
            return null;
        }
        try {
            Path baseDir = Paths.get(Common.photoPath.trim()).resolve(subFolder);
            String cleanBatch = sanitizeFileNamePart(batchNo == null ? "" : batchNo);
            Path targetDir = cleanBatch.isEmpty() ? baseDir : baseDir.resolve(cleanBatch);
            Files.createDirectories(targetDir);
            return targetDir;
        } catch (IOException ex) {
            AppLog.logError("Failed to create " + subFolder + " directory for batchNo: " + batchNo, ex);
            return null;
        }
    }

    private Map<String, Integer> buildColumnIndexMap(List<String> columnTitles) {
        Map<String, Integer> map = new HashMap<>();
        for (int i = 0; i < columnTitles.size(); i++) {
            String key = normalizeKey(columnTitles.get(i));
            if (!key.isEmpty() && !map.containsKey(key)) {
                map.put(key, i);
            }
        }
        return map;
    }

    private int getIndex(Map<String, Integer> map, int fallbackIndex, String... aliases) {
        for (String alias : aliases) {
            Integer idx = map.get(normalizeKey(alias));
            if (idx != null) {
                return idx;
            }
        }
        return fallbackIndex;
    }

    private String normalizeKey(String name) {
        if (name == null) {
            return "";
        }
        return name.replaceAll("[_\\s]+", "").trim().toLowerCase();
    }

    private int sumBatchCounts(int[] counts) {
        int sum = 0;
        for (int c : counts) {
            if (c >= 0) {
                sum += c;
            } else if (c == Statement.SUCCESS_NO_INFO) {
                sum += 1;
            }
        }
        return sum;
    }

    private String getValue(List<String> row, int index) {
        if (row == null || index < 0 || index >= row.size()) {
            return null;
        }
        return row.get(index);
    }

    private String nullIfEmpty(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        if (trimmed.isEmpty() || "null".equalsIgnoreCase(trimmed)) {
            return null;
        }
        return trimmed;
    }

    private Integer parseNullableInt(String value) {
        String cleaned = nullIfEmpty(value);
        if (cleaned == null) {
            return null;
        }
        try {
            return Integer.parseInt(cleaned);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Invalid integer value in CSV: '" + cleaned + "'.", ex);
        }
    }

    private static final class HeaderMetadata {

        private final String batchNo;
        private final int expectedRecordCount;

        private HeaderMetadata(String batchNo, int expectedRecordCount) {
            this.batchNo = batchNo;
            this.expectedRecordCount = expectedRecordCount;
        }
    }

    private static void downloadAndSaveAsJpg(String itsId, String imageLink, Path targetDir, String mediaLabel) {
        String cleanId = sanitizeFileNamePart(itsId == null ? "" : itsId);
        String cleanUrl = imageLink == null ? "" : imageLink.trim();

        if (cleanId.isEmpty() || cleanUrl.isEmpty()
                || !(cleanUrl.startsWith("http://") || cleanUrl.startsWith("https://"))) {
            return;
        }

        Path destination = targetDir.resolve(cleanId + "." + OUTPUT_EXT);
        if (alreadyExistsValidJpg(destination)) {
            return;
        }

        HttpURLConnection conn = null;
        Path tempFile = null;
        try {
            conn = openConnectionWithRetry(cleanUrl, MAX_RETRIES);
            if (conn.getResponseCode() != HttpURLConnection.HTTP_OK) {
                return;
            }

            String contentType = conn.getContentType();
            if (contentType != null && !contentType.toLowerCase(Locale.ROOT).startsWith("image/")) {
                return;
            }

            tempFile = Files.createTempFile(targetDir, "tmp_" + cleanId + "_", ".bin");
            try (InputStream in = conn.getInputStream()) {
                Files.copy(in, tempFile, StandardCopyOption.REPLACE_EXISTING);
            }

            if (hasJpegHeader(tempFile)) {
                Files.move(tempFile, destination, StandardCopyOption.REPLACE_EXISTING);
                return;
            }

            BufferedImage image = ImageIO.read(tempFile.toFile());
            if (image == null || image.getWidth() <= 0 || image.getHeight() <= 0) {
                return;
            }

            BufferedImage rgbImage = new BufferedImage(image.getWidth(), image.getHeight(), BufferedImage.TYPE_INT_RGB);
            Graphics2D g = rgbImage.createGraphics();
            try {
                g.setColor(Color.WHITE);
                g.fillRect(0, 0, rgbImage.getWidth(), rgbImage.getHeight());
                g.drawImage(image, 0, 0, null);
            } finally {
                g.dispose();
            }

            if (ImageIO.write(rgbImage, OUTPUT_EXT, destination.toFile()) && alreadyExistsValidJpg(destination)) {
                AppLog.log("Saved " + mediaLabel + " JPG: " + destination);
            } else {
                Files.deleteIfExists(destination);
            }
        } catch (Exception e) {
            AppLog.logError(mediaLabel + " download for ITS_ID " + cleanId + " failed.", e);
        } finally {
            if (tempFile != null) {
                try {
                    Files.deleteIfExists(tempFile);
                } catch (IOException ignored) {
                }
            }
            if (conn != null) {
                conn.disconnect();
            }
        }
    }

    private static boolean alreadyExistsValidJpg(Path file) {
        try {
            return Files.exists(file) && Files.size(file) > 0 && hasJpegHeader(file);
        } catch (IOException e) {
            return false;
        }
    }

    private static boolean hasJpegHeader(Path file) throws IOException {
        byte[] header = new byte[3];
        int read = 0;
        try (InputStream in = Files.newInputStream(file)) {
            while (read < header.length) {
                int n = in.read(header, read, header.length - read);
                if (n == -1) {
                    break;
                }
                read += n;
            }
        }
        return read >= 3 && (header[0] & 0xFF) == 0xFF && (header[1] & 0xFF) == 0xD8 && (header[2] & 0xFF) == 0xFF;
    }

    private static HttpURLConnection openConnectionWithRetry(String imageLink, int maxRetries) throws IOException {
        IOException lastException = null;
        Proxy proxy = new Proxy(Proxy.Type.HTTP, new InetSocketAddress(PROXY_HOST, PROXY_PORT));

        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            HttpURLConnection conn = null;
            try {
                URL url = URI.create(imageLink).toURL();
                conn = (HttpURLConnection) url.openConnection(proxy);
                conn.setRequestMethod("GET");
                conn.setConnectTimeout(CONNECT_TIMEOUT_MS);
                conn.setReadTimeout(READ_TIMEOUT_MS);
                conn.setInstanceFollowRedirects(true);
                conn.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64)");
                conn.setRequestProperty("Accept", "image/*,*/*;q=0.8");
                conn.connect();
                return conn;
            } catch (IOException e) {
                lastException = e;
                if (conn != null) {
                    conn.disconnect();
                }
                if (attempt < maxRetries) {
                    try {
                        Thread.sleep(500L * attempt);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        throw new IOException("Interrupted during retry backoff", ie);
                    }
                }
            }
        }
        throw lastException != null ? lastException : new IOException("Failed to connect after " + maxRetries + " attempts");
    }

    private static String sanitizeFileNamePart(String value) {
        return value.replaceAll("[\\\\/:*?\"<>|]", "").trim();
    }
}
