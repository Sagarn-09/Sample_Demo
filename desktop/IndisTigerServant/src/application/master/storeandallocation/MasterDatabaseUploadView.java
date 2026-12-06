package application.master.storeandallocation;


import application.bean.FileHeaderDTO;
import application.common.AppLog;
import application.common.Common;
import application.helper.EqualSplitPanel;
import application.helper.GradientPanel;
import application.master.Dashboard;
import application.services.FileHeaderAndDetailsService;
import application.services.FileHeaderService;
import application.ui.AppExitHelper;
import application.ui.UIHelper;
import application.ui.UserManualManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

public class MasterDatabaseUploadView extends JFrame {

// Service layer responsible for database persistence and history retrieval
    private final FileHeaderAndDetailsService fileHeaderAndDetailsService = new FileHeaderAndDetailsService();
    private final FileHeaderService fileHeaderService = new FileHeaderService();

    // UI components for file selection and upload history display
    private final JTextField filePathField;
    private final DefaultTableModel historyTableModel;
    private final JTable historyTable;

    // Pagination controls and state for the Upload History Log
    private JButton btnPrevPage;
    private JButton btnNextPage;
    private JLabel lblPageInfo;

    private int currentPage = 1;
    private final int pageSize = 15;
    private int totalPages = 1;

    /**
     * Initializes the frame, layout, event listeners, and initial history table
     * data.
     */
    public MasterDatabaseUploadView() {
        setTitle("MASTER DATABASE UPLOAD - " + Common.exeTitle);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                AppExitHelper.confirmAndExit(MasterDatabaseUploadView.this, null);
            }
        });

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setMinimumSize(new Dimension(1000, 650));
        setLocationRelativeTo(null);

        // Apply gradient background to the main container
        JPanel mainBackground = new GradientPanel(new Color(240, 245, 255), new Color(224, 232, 255));
        mainBackground.setLayout(new BorderLayout());
        setContentPane(mainBackground);

        // =========================================================================
        // HEADER
        // =========================================================================
        JPanel headerBar = new JPanel(new BorderLayout());
        headerBar.setOpaque(false);
        headerBar.setBorder(new EmptyBorder(20, 30, 10, 30));

        JLabel titleLabel = new JLabel("Master Database Upload & Configuration");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(new Color(13, 110, 253));

        JPanel headerRightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        headerRightPanel.setOpaque(false);

        JButton btnBack = new JButton("← Back to Dashboard");
        UIHelper.styleButton(btnBack, new Color(108, 117, 125));
        btnBack.addActionListener(e -> navigateBackToDashboard());

        JButton infoBtn = new JButton("?");
        UIHelper.styleInfoButton(infoBtn);
        infoBtn.setToolTipText("User Manual & Help");
        infoBtn.addActionListener(e -> UserManualManager.showMasterDatabaseUploadManual(this));

        headerRightPanel.add(btnBack);
        headerRightPanel.add(infoBtn);

        headerBar.add(titleLabel, BorderLayout.WEST);
        headerBar.add(headerRightPanel, BorderLayout.EAST);
        mainBackground.add(headerBar, BorderLayout.NORTH);

        // =========================================================================
        // 2. CENTER SPLIT CONTENT (Left: CSV File Configuration | Right: History Log)
        // =========================================================================
        filePathField = new JTextField();
        filePathField.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        filePathField.setEditable(false);
        filePathField.setToolTipText("Selected CSV file path appears here");
        filePathField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));

        String[] columns = {"Sr No", "File Name", "Batch No", "Total Records", "Created By", "Created At"};
        historyTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Keep history table read-only for users
            }
        };

        historyTable = new JTable(historyTableModel);
        historyTable.setRowHeight(30);
        historyTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        historyTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        historyTable.getTableHeader().setBackground(new Color(235, 240, 250));

        JPanel leftCard = createLeftCard();
        JPanel rightCard = createRightCard();

        EqualSplitPanel centerContainer = new EqualSplitPanel(leftCard, rightCard, 20);
        centerContainer.setBorder(new EmptyBorder(10, 30, 30, 30));

        mainBackground.add(centerContainer, BorderLayout.CENTER);

        // Load initial paginated history from the database on screen open
        loadPaginatedHistory();

        setVisible(true);
    }

    /**
     * Closes the current window and returns to the Master Dashboard.
     */
    private void navigateBackToDashboard() {
        dispose();
        Dashboard dashboard = new Dashboard();
        dashboard.setExtendedState(JFrame.MAXIMIZED_BOTH);
        dashboard.setVisible(true);
    }

    private JPanel createLeftCard() {
        JPanel leftCard = new JPanel(new BorderLayout(0, 15));
        leftCard.setBackground(Color.WHITE);
        leftCard.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 220, 230), 1, true),
                new EmptyBorder(20, 20, 20, 20)
        ));

        JLabel lblLeftTitle = new JLabel("CSV File Configuration");
        lblLeftTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblLeftTitle.setForeground(new Color(40, 40, 40));
        leftCard.add(lblLeftTitle, BorderLayout.NORTH);

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBackground(Color.WHITE);

        JLabel lblCsvTitle = new JLabel("Select Master Database CSV File (.csv):");
        lblCsvTitle.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblCsvTitle.setForeground(new Color(90, 90, 90));
        lblCsvTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel csvBrowsePanel = new JPanel(new BorderLayout(10, 0));
        csvBrowsePanel.setBackground(Color.WHITE);
        csvBrowsePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        csvBrowsePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));

        csvBrowsePanel.add(filePathField, BorderLayout.CENTER);

        JButton browseCsvButton = new JButton("Browse CSV...");
        UIHelper.styleButton(browseCsvButton, new Color(0, 116, 217));
        browseCsvButton.addActionListener(e -> onBrowseCsvFile());
        csvBrowsePanel.add(browseCsvButton, BorderLayout.EAST);

        formPanel.add(Box.createVerticalStrut(10));
        formPanel.add(lblCsvTitle);
        formPanel.add(Box.createVerticalStrut(5));
        formPanel.add(csvBrowsePanel);

        leftCard.add(formPanel, BorderLayout.CENTER);

        // Bottom action buttons
        JPanel fileButtonPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        fileButtonPanel.setBackground(Color.WHITE);

        JButton uploadButton = new JButton("Read & Upload CSV");
        UIHelper.styleButton(uploadButton, new Color(0, 116, 217));
        uploadButton.addActionListener(e -> onUploadCsvData());

        JButton clearButton = new JButton("Clear");
        UIHelper.styleButton(clearButton, new Color(40, 167, 69));
        clearButton.addActionListener(e -> onClearSelectedCsv());

        fileButtonPanel.add(uploadButton);
        fileButtonPanel.add(clearButton);

        leftCard.add(fileButtonPanel, BorderLayout.SOUTH);
        return leftCard;
    }

    private JPanel createRightCard() {
        JPanel rightCard = new JPanel(new BorderLayout(0, 10));
        rightCard.setBackground(Color.WHITE);
        rightCard.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 220, 230), 1, true),
                new EmptyBorder(20, 20, 20, 20)
        ));

        JLabel lblListTitle = new JLabel("Upload History Log");
        lblListTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblListTitle.setForeground(new Color(40, 40, 40));
        rightCard.add(lblListTitle, BorderLayout.NORTH);

        JScrollPane tableScroll = new JScrollPane(historyTable);
        tableScroll.setBorder(new LineBorder(new Color(230, 230, 230), 1));
        rightCard.add(tableScroll, BorderLayout.CENTER);

        // Pagination Footer Bar inside Right Panel
        JPanel paginationPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        paginationPanel.setOpaque(false);

        btnPrevPage = new JButton("Previous");
        UIHelper.styleButton(btnPrevPage, new Color(108, 117, 125));
        btnPrevPage.addActionListener(e -> {
            if (currentPage > 1) {
                currentPage--;
                loadPaginatedHistory();
            }
        });

        lblPageInfo = new JLabel("Page 1 of 1");
        lblPageInfo.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblPageInfo.setForeground(new Color(90, 90, 90));

        btnNextPage = new JButton("Next");
        UIHelper.styleButton(btnNextPage, new Color(13, 110, 253));
        btnNextPage.addActionListener(e -> {
            if (currentPage < totalPages) {
                currentPage++;
                loadPaginatedHistory();
            }
        });

        paginationPanel.add(btnPrevPage);
        paginationPanel.add(lblPageInfo);
        paginationPanel.add(btnNextPage);

        rightCard.add(paginationPanel, BorderLayout.SOUTH);

        return rightCard;
    }

    /**
     * Clears only the currently selected CSV file path from the input field.
     */
    private void onClearSelectedCsv() {
        // Clear only the selected CSV file path; keep history table and pagination intact
        filePathField.setText("");
        AppLog.log("Cleared selected CSV file path.");
        JOptionPane.showMessageDialog(
                this,
                "Selected CSV file path has been cleared.",
                "Selection Cleared",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    /**
     * Opens a file chooser filtered to .csv files and places the selected path
     * in the text field.
     */
    private void onBrowseCsvFile() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Select Master Database CSV File");
        fileChooser.setFileFilter(new FileNameExtensionFilter("CSV Files (*.csv)", "csv"));
        fileChooser.setAcceptAllFileFilterUsed(false);

        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            filePathField.setText(selectedFile.getAbsolutePath());
        }
    }

    /**
     * Validates the selected CSV file and starts reading/printing its contents
     * first.
     */
    private void onUploadCsvData() {
        String csvPath = filePathField.getText().trim();

        // Step 1: Ensure a file path has been selected
        if (csvPath.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a CSV file (.csv) before clicking Read & Upload CSV.",
                    "No File Selected",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        File csvFile = new File(csvPath);

        // Step 2: Verify the file exists and is a regular file
        if (!csvFile.exists() || !csvFile.isFile()) {
            JOptionPane.showMessageDialog(
                    this,
                    "The selected file could not be found:\n" + csvPath,
                    "File Not Found",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        // Step 3: Verify the file has a .csv extension
        if (!csvFile.getName().toLowerCase().endsWith(".csv")) {
            JOptionPane.showMessageDialog(
                    this,
                    "Invalid file format. Please choose a valid .csv file.",
                    "Unsupported File Type",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        // Step 4: Read and print the CSV file first (and hook service processing when ready)
        readAndPrintCsvFile(csvFile);
    }

    /**
     * Fetches the total count and current page slice of upload history records
     * from the service.
     */
    private void loadPaginatedHistory() {
        int totalRecords = fileHeaderService.getTotalFileHeaderCount();
        totalPages = (int) Math.ceil((double) totalRecords / pageSize);
        if (totalPages < 1) {
            totalPages = 1;
        }

        if (currentPage > totalPages) {
            currentPage = totalPages;
        }
        if (currentPage < 1) {
            currentPage = 1;
        }

        lblPageInfo.setText("Page " + currentPage + " of " + totalPages + " (Total Records: " + totalRecords + ")");
        btnPrevPage.setEnabled(currentPage > 1);
        btnNextPage.setEnabled(currentPage < totalPages);

        historyTableModel.setRowCount(0);
        int offset = (currentPage - 1) * pageSize;

        List<FileHeaderDTO> historyList = fileHeaderService.getFileHeadersPaginated(offset, pageSize);
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
        int rowIndex = offset + 1;

        for (FileHeaderDTO dto : historyList) {
            String formattedTime = (dto.getCreatedAt() != null) ? sdf.format(dto.getCreatedAt()) : "";
            historyTableModel.addRow(new Object[]{
                rowIndex++,
                dto.getFilename() != null ? dto.getFilename() : "",
                dto.getBatchNo() != null ? dto.getBatchNo() : "",
                dto.getNoOfRecord(),
                dto.getCreatedBy() != null ? dto.getCreatedBy() : "Unknown",
                formattedTime
            });
        }
    }

    /**
     * Reads the selected CSV file in a background thread, prints all
     * rows/columns to console and log, and displays a clear summary message to
     * the user.
     *
     * @param csvFile the .csv file to read and print
     */
    private void readAndPrintCsvFile(File csvFile) {
        String fileName = csvFile.getName();

        // Modal progress dialog so the user knows background CSV reading is in progress
        JDialog progressDialog = new JDialog(this, "Reading CSV File", true);
        progressDialog.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);

        JProgressBar progressBar = new JProgressBar();
        progressBar.setIndeterminate(true);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        panel.setBackground(Color.WHITE);

        JLabel progressLabel = new JLabel("Reading and printing CSV contents from: " + fileName);
        progressLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        panel.add(progressLabel, BorderLayout.NORTH);
        panel.add(progressBar, BorderLayout.CENTER);

        progressDialog.getContentPane().add(panel);
        progressDialog.setSize(420, 120);
        progressDialog.setLocationRelativeTo(this);

        SwingWorker<List<List<String>>, Void> worker = new SwingWorker<>() {
            @Override
            protected List<List<String>> doInBackground() throws Exception {
                List<List<String>> parsedRows = parseCsvFile(csvFile);
//                printParsedCsvToConsoleAndLog(csvFile, parsedRows);

                // Optional next step once database upload is enabled:
                String currentUser = String.valueOf(Common.userId);
//                FileHeaderDTO savedHeader = 
                        fileHeaderAndDetailsService.saveFileHeaderAndDetails(csvFile, parsedRows, currentUser);

                return parsedRows;
            }

            @Override
            protected void done() {
                progressDialog.dispose();
                try {
                    loadPaginatedHistory();
                    List<List<String>> rows = get();
                    int totalLinesRead = rows.size();
                    int dataRowCount = Math.max(0, totalLinesRead - 2);
                    int columnCount = rows.isEmpty() ? 0 : rows.get(0).size();

                    JOptionPane.showMessageDialog(
                            MasterDatabaseUploadView.this,
                            "CSV file read and printed successfully.\n\n"
                            + "• File Name: " + fileName + "\n"
                            + "• Total Non-Empty Lines Read: " + totalLinesRead + "\n"
                            + "• Data Rows (excluding header): " + dataRowCount + "\n"
                            + "• Detected Columns: " + columnCount + "\n\n"
                            + "Check the console / application log for full row-by-row output.",
                            "CSV Read Complete",
                            JOptionPane.INFORMATION_MESSAGE
                    );

                } catch (Exception ex) {
                    AppLog.logError("Failed while reading CSV file: " + csvFile.getAbsolutePath(), ex);
                    String errorDetail = (ex.getCause() != null && ex.getCause().getMessage() != null)
                            ? ex.getCause().getMessage() : ex.getMessage();

                    JOptionPane.showMessageDialog(
                            MasterDatabaseUploadView.this,
                            "Unable to read the CSV file.\n\n"
                            + "• File: " + fileName + "\n"
                            + "• Reason: " + errorDetail,
                            "CSV Read Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        };

        worker.execute();
        progressDialog.setVisible(true);
    }

    /**
     * Reads all non-empty lines from a UTF-8 file and splits each line using
     * '^' as delimiter.
     *
     * @param csvFile input CSV/text file using '^' separator
     * @return list of rows, where each row is a list of '^'-separated field
     * values
     * @throws IOException if file reading fails
     */
    private List<List<String>> parseCsvFile(File csvFile) throws IOException {
        List<List<String>> allRows = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(csvFile), StandardCharsets.UTF_8))) {

            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                // Remove UTF-8 Byte Order Mark (BOM) if present at the start of line 1
                if (lineNumber == 1 && line.startsWith("\uFEFF")) {
                    line = line.substring(1);
                }

                // Skip empty or whitespace-only lines
                if (line.trim().isEmpty()) {
                    continue;
                }

                // Split line by caret '^' (-1 preserves trailing empty fields if any)
                String[] rawParts = line.split("\\^", -1);
                List<String> columns = new ArrayList<>(rawParts.length);
                for (String part : rawParts) {
                    columns.add(part.trim());
                }

                allRows.add(columns);
            }
        }

        return allRows;
    }

// -------------------
    /**
     * Validates the 'HD^<BatchNo>^<RecordCount>^DTA' header line and data row
     * count, then prints the header metadata, column titles, and each data
     * record clearly to standard output and application logs.
     *
     * @param csvFile source file
     * @param rows parsed rows from the file
     */
    private void printParsedCsvToConsoleAndLog(File csvFile, List<List<String>> rows) {
        String banner = "================ CSV FILE DUMP: " + csvFile.getName() + " ================";
        AppLog.log(banner);

        // 1. Ensure file has at least Header Metadata (row 0) and Column Titles (row 1)
        if (rows.size() < 2) {
            String errMsg = "[CSV ERROR] File must contain Header line (HD^BatchNo^Count^DTA) and Column Title line.";
            AppLog.log(errMsg);
            throw new IllegalArgumentException(errMsg);
        }

        // 2. Validate Row 0: HD ^ BatchNo ^ ExpectedRecordCount ^ DTA
        List<String> headerParts = rows.get(0);
        if (headerParts.size() != 4) {
            String errMsg = "[CSV ERROR] Invalid header format. Expected 4 '^'-separated parts (HD^BatchNo^RecordCount^DTA), got "
                    + headerParts.size() + ": " + headerParts;
            AppLog.log(errMsg);
            throw new IllegalArgumentException(errMsg);
        }

        String prefix = headerParts.get(0);
        String batchNo = headerParts.get(1);
        String expectedCountStr = headerParts.get(2);
        String fileType = headerParts.get(3);

        // Validate "HD" prefix
        if (!"HD".equals(prefix)) {
            String errMsg = "[CSV ERROR] Invalid header prefix. Expected 'HD', found '" + prefix + "'.";
            AppLog.log(errMsg);
            throw new IllegalArgumentException(errMsg);
        }

        // Validate Batch No (compulsory length 11; adjust if numeric-only check is also required)
        if (batchNo.isEmpty() || batchNo.length() != 11) {
            String errMsg = "[CSV ERROR] Invalid Batch No '" + batchNo + "'. Batch No is compulsory and must be 11 characters.";
            AppLog.log(errMsg);
            throw new IllegalArgumentException(errMsg);
        }

        // Validate Expected Record Count is a valid integer
        int expectedRecordCount;
        try {
            expectedRecordCount = Integer.parseInt(expectedCountStr);
            if (expectedRecordCount < 0) {
                throw new NumberFormatException("Negative record count");
            }
        } catch (NumberFormatException ex) {
            String errMsg = "[CSV ERROR] Invalid record count in header: '" + expectedCountStr + "'. Must be a non-negative number.";
            AppLog.log(errMsg);
            throw new IllegalArgumentException(errMsg);
        }

        // Validate "DTA" file type
        if (!"DTA".equals(fileType)) {
            String errMsg = "[CSV ERROR] Invalid file type in header. Expected 'DTA', found '" + fileType + "'.";
            AppLog.log(errMsg);
            throw new IllegalArgumentException(errMsg);
        }

        // 3. Extract Column Titles (Row 1) and Data Records (Row 2 onwards)
        List<String> columnTitles = rows.get(1);
        int actualDataRows = rows.size() - 2;

        // 4. Verify actual data row count matches header record count
        if (actualDataRows != expectedRecordCount) {
            String errMsg = "[CSV ERROR] Record count mismatch! Header expects " + expectedRecordCount
                    + " record(s), but file contains " + actualDataRows + " data row(s).";
            AppLog.log(errMsg);
            throw new IllegalArgumentException(errMsg);
        }

        // 5. Print validated header metadata and column titles
        AppLog.log("[CSV] Header Validated -> Prefix: " + prefix
                + " | Batch No: " + batchNo
                + " | Expected/Actual Records: " + actualDataRows
                + " | Type: " + fileType);
        AppLog.log("[CSV] Column Titles (" + columnTitles.size() + " columns): " + String.join(" | ", columnTitles));

        // 6. Print each data record paired with its column title
        for (int i = 2; i < rows.size(); i++) {
            int recordNumber = i - 1;
            List<String> recordValues = rows.get(i);
            String formattedRecord = formatRecordWithTitles(columnTitles, recordValues, recordNumber);
            AppLog.log(formattedRecord);
        }

        String summary = "[CSV] Completed reading & validating " + csvFile.getName()
                + " | Batch No: " + batchNo
                + " | Records Printed: " + actualDataRows;
        AppLog.log(summary);
        AppLog.log("==================================================================");
    }

    /**
     * Formats a single data record by pairing each column title with its
     * corresponding value.
     */
    private String formatRecordWithTitles(List<String> columnTitles, List<String> recordValues, int recordNumber) {
        StringBuilder sb = new StringBuilder();
        sb.append("[CSV] Record ").append(recordNumber).append(": ");

        int totalCols = Math.max(columnTitles.size(), recordValues.size());
        for (int colIndex = 0; colIndex < totalCols; colIndex++) {
            if (colIndex > 0) {
                sb.append(" ^ ");
            }
            String title = (colIndex < columnTitles.size() && !columnTitles.get(colIndex).isEmpty())
                    ? columnTitles.get(colIndex)
                    : "Column_" + (colIndex + 1);
            String value = (colIndex < recordValues.size()) ? recordValues.get(colIndex) : "";
            sb.append(title).append("=").append(value);
        }

        return sb.toString();
    }

}
