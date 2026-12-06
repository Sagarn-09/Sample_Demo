package application.master.storeandallocation;

import application.bean.CardDataDTO;
import application.bean.ResponseFileItem;
import application.bean.Sheet25UpsDTO;
import application.common.Common;
import application.helper.EqualSplitPanel;
import application.helper.GradientPanel;
import application.master.Dashboard;
import application.services.ResponseFileService;
import application.services.Sheet25UpsService;
import application.ui.AppExitHelper;
import application.ui.UIHelper;
import application.ui.UserManualManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.text.SimpleDateFormat;

import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Image;
import com.lowagie.text.Phrase;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.BaseFont;
import com.lowagie.text.pdf.ColumnText;
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfWriter;

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

public class Sheet25UpsView extends JFrame {

    // Services
    private final ResponseFileService responseFileService = new ResponseFileService();
    private final Sheet25UpsService sheet25UpsService = new Sheet25UpsService();

    // Batch selection
    private JComboBox<ResponseFileItem> cmbBatchs;

    // Process status table
    private DefaultTableModel statusTableModel;
    private JTable statusTable;

    // History table
    private DefaultTableModel historyTableModel;
    private JTable historyTable;

    // Buttons
    private JButton btnDownloadPDF;
    private JButton btnPrevPage;
    private JButton btnNextPage;

    private JLabel lblPageInfo;
    private JLabel lblTableTitle;

    // Pagination
    private int currentPage = 1;
    private final int pageSize = 15;
    private int totalPages = 1;

    // Process status
    private boolean resCompleted = false;
    private boolean chkCompleted = false;
    private boolean prnCompleted = false;

    public Sheet25UpsView() {
        setTitle("25 UPS SHEET - " + Common.exeTitle);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                AppExitHelper.confirmAndExit(Sheet25UpsView.this, null);
            }
        });

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setMinimumSize(new Dimension(1000, 650));
        setLocationRelativeTo(null);

        JPanel mainBackground = new GradientPanel(new Color(240, 245, 255), new Color(224, 232, 255));
        mainBackground.setLayout(new BorderLayout());
        setContentPane(mainBackground);

        // HEADER
        JPanel headerBar = new JPanel(new BorderLayout());
        headerBar.setOpaque(false);
        headerBar.setBorder(new EmptyBorder(20, 30, 10, 30));

        JLabel titleLabel = new JLabel("25 UPS Sheet Management");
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

        // CENTER PANELS
        JPanel leftCard = createLeftCard();
        JPanel rightCard = createRightCard();

        EqualSplitPanel centerContainer = new EqualSplitPanel(leftCard, rightCard, 20);
        centerContainer.setBorder(new EmptyBorder(10, 30, 30, 30));
        mainBackground.add(centerContainer, BorderLayout.CENTER);

        // INITIAL LOAD
        loadBatchIntoDropdown();
        loadPaginatedHistory();

        setVisible(true);
    }

    // BACK TO DASHBOARD
    private void navigateBackToDashboard() {
        dispose();
        Dashboard dashboard = new Dashboard();
        dashboard.setExtendedState(JFrame.MAXIMIZED_BOTH);
        dashboard.setVisible(true);
    }

    // LEFT PANEL
    private JPanel createLeftCard() {
        JPanel leftCard = new JPanel(new BorderLayout(0, 15));
        leftCard.setBackground(Color.WHITE);

        leftCard.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(new Color(220, 220, 230), 1, true),
                        new EmptyBorder(20, 20, 20, 20)
                )
        );

        JLabel lblTitle = new JLabel("Batch Selection & Process Status");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitle.setForeground(new Color(40, 40, 40));

        leftCard.add(lblTitle, BorderLayout.NORTH);

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBackground(Color.WHITE);

        // BATCH DROPDOWN
        JLabel lblBatch = new JLabel("Select Batch No:");
        lblBatch.setFont(new Font("Segoe UI", Font.BOLD, 13));

        cmbBatchs = new JComboBox<>();
        cmbBatchs.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cmbBatchs.setPreferredSize(new Dimension(300, 35));
        cmbBatchs.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        cmbBatchs.setBackground(Color.WHITE);

        cmbBatchs.addActionListener(e -> {
            ResponseFileItem selectedBatch = (ResponseFileItem) cmbBatchs.getSelectedItem();
            if (selectedBatch != null && selectedBatch.getId() != -1) {
                loadBatchProcessStatus(selectedBatch.getId());
            } else {
                clearProcessStatus();
            }
        });

        formPanel.add(lblBatch);
        formPanel.add(Box.createVerticalStrut(8));
        formPanel.add(cmbBatchs);
        formPanel.add(Box.createVerticalStrut(25));

        // PROCESS STATUS TITLE
        lblTableTitle = new JLabel("Module Process Status");
        lblTableTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));

        formPanel.add(lblTableTitle);
        formPanel.add(Box.createVerticalStrut(10));

        // STATUS TABLE
        String[] statusColumns = {"Module", "Status"};
        statusTableModel = new DefaultTableModel(statusColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        statusTable = new JTable(statusTableModel);
        statusTable.setRowHeight(32);
        statusTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        statusTable.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 13)
        );

        statusTableModel.addRow(new Object[]{"RES", "Pending"});
        statusTableModel.addRow(new Object[]{"CHK", "Pending"});
        statusTableModel.addRow(new Object[]{"PRN", "Pending"});

        JScrollPane statusScroll = new JScrollPane(statusTable);
        statusScroll.setPreferredSize(new Dimension(300, 180));
        formPanel.add(statusScroll);
        leftCard.add(formPanel, BorderLayout.CENTER);

        // DOWNLOAD PDF BUTTON
        btnDownloadPDF = new JButton("Download PDF");
        UIHelper.styleButton(btnDownloadPDF, new Color(13, 110, 253));
        btnDownloadPDF.setEnabled(false);
        btnDownloadPDF.addActionListener(e -> showDownloadPopup());

        JPanel bottomPanel = new JPanel(new GridLayout(1, 1));
        bottomPanel.setBackground(Color.WHITE);
        bottomPanel.add(btnDownloadPDF);

        leftCard.add(bottomPanel, BorderLayout.SOUTH);

        return leftCard;
    }

    // RIGHT PANEL
    private JPanel createRightCard() {
        JPanel rightCard = new JPanel(new BorderLayout(0, 10));
        rightCard.setBackground(Color.WHITE);
        rightCard.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(new Color(220, 220, 230), 1, true),
                        new EmptyBorder(20, 20, 20, 20)
                )
        );

        JLabel lblTitle = new JLabel("25 UPS Upload History");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));

        rightCard.add(lblTitle, BorderLayout.NORTH);

        String[] columns = {"Sr No", "Batch No", "Total Records", "Correct Records", "Created By", "Created At"};
        historyTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        historyTable = new JTable(historyTableModel);
        historyTable.setRowHeight(30);
        historyTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        historyTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        historyTable.getTableHeader().setBackground(new Color(235, 240, 250));

        historyTable.getColumnModel().getColumn(0).setPreferredWidth(50);
        historyTable.getColumnModel().getColumn(5).setPreferredWidth(150);

        JScrollPane tableScroll = new JScrollPane(historyTable);
        rightCard.add(tableScroll, BorderLayout.CENTER);

        // PAGINATION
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

    // LOAD BATCH DROPDOWN
    private void loadBatchIntoDropdown() {
        cmbBatchs.removeAllItems();
        try {
            List<ResponseFileService.BatchOption> batches = responseFileService.getAvailableBatches();
            for (ResponseFileService.BatchOption option : batches) {
                cmbBatchs.addItem(new ResponseFileItem(
                        option.getId(), option.getBatchNo()));
            }
            cmbBatchs.setSelectedIndex(0);
        } catch (SQLException ex) {
            clearProcessStatus();
            JOptionPane.showMessageDialog(
                    this,
                    "Error loading batches: " + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // CHECK SELECTED BATCH PROCESS STATUS
    private void loadBatchProcessStatus(int fileHeaderId) {
        clearProcessStatus();
        try {
            Map<String, Boolean> statusFromDb = responseFileService.getBatchProcessStatus(fileHeaderId);
            resCompleted = Boolean.TRUE.equals(statusFromDb.get("RES"));
            chkCompleted = Boolean.TRUE.equals(statusFromDb.get("CHK"));
            prnCompleted = Boolean.TRUE.equals(statusFromDb.get("PRN"));

            updateStatusTable();
            updateDownloadButton();
        } catch (SQLException ex) {
            clearProcessStatus();
            JOptionPane.showMessageDialog(
                    this,
                    "Error loading batch process status: " + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // UPDATE STATUS TABLE
    private void updateStatusTable() {
        statusTableModel.setRowCount(0);
        statusTableModel.addRow(new Object[]{"RES", resCompleted ? "Completed" : "Pending"});
        statusTableModel.addRow(new Object[]{"CHK", chkCompleted ? "Completed" : "Pending"});
        statusTableModel.addRow(new Object[]{"PRN", prnCompleted ? "Completed" : "Pending"});

        boolean allCompleted = areAllThreeCompleted();
        if (allCompleted) {
            lblTableTitle.setText("Module Process Status - All Completed");
        } else {
            lblTableTitle.setText("Module Process Status - Processing Pending");
        }
    }

    // CHECK ALL THREE STATUS
    private boolean areAllThreeCompleted() {
        return resCompleted && chkCompleted && prnCompleted;
    }

    // ENABLE / DISABLE DOWNLOAD BUTTON
    private void updateDownloadButton() {
        btnDownloadPDF.setEnabled(areAllThreeCompleted());
    }

    // CLEAR PROCESS STATUS
    private void clearProcessStatus() {
        resCompleted = false;
        chkCompleted = false;
        prnCompleted = false;

        if (statusTableModel != null) {
            statusTableModel.setRowCount(0);
            statusTableModel.addRow(new Object[]{"RES", "Pending"});
            statusTableModel.addRow(new Object[]{"CHK", "Pending"});
            statusTableModel.addRow(new Object[]{"PRN", "Pending"});
        }

        if (lblTableTitle != null) {
            lblTableTitle.setText("Module Process Status");
        }

        if (btnDownloadPDF != null) {
            btnDownloadPDF.setEnabled(false);
        }
    }

// LOAD PAGINATED HISTORY
    private void loadPaginatedHistory() {
        int totalRecords = sheet25UpsService.getTotalSheet25UpsCount();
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
        List<Sheet25UpsDTO> historyList = sheet25UpsService.getSheet25UpsPaginated(offset, pageSize);
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
        int rowIndex = offset + 1;

        for (Sheet25UpsDTO dto : historyList) {
            String formattedTime = dto.getCreatedAt() != null ? sdf.format(dto.getCreatedAt()) : "";
            historyTableModel.addRow(new Object[]{
                rowIndex++,
                dto.getBatchNo() != null ? dto.getBatchNo() : "",
                dto.getNoOfTotalRecord(),
                dto.getNoOfCorrectRecord(),
                dto.getCreatedBy() != null ? dto.getCreatedBy() : "Unknown",
                formattedTime
            });
        }
    }

    private void showDownloadPopup() {
        // 1. Check all three processes
        if (!areAllThreeCompleted()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please complete all processes before downloading PDF.",
                    "Process Pending",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        // 2. Check selected batch
        ResponseFileItem selectedBatch = (ResponseFileItem) cmbBatchs.getSelectedItem();
        if (selectedBatch == null || selectedBatch.getId() == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select Batch No.",
                    "Warning",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        // 3. Fetch correct card data
        String batchNo = selectedBatch.getBatchNo();
        List<CardDataDTO> cardList = sheet25UpsService.getCardDataByBatchNo(batchNo);

        if (cardList == null || cardList.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "No correct card records found for Batch No: " + batchNo,
                    "No Records Found",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        // 4. Select PDF save location
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save PDF File");
        fileChooser.setSelectedFile(new File("Batch_" + batchNo + "_25UPS.pdf"));
        fileChooser.setFileFilter(
                new javax.swing.filechooser.FileNameExtensionFilter(
                        "PDF Files (*.pdf)", "pdf"
                )
        );

        int result = fileChooser.showSaveDialog(this);
        if (result != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File selectedFile = fileChooser.getSelectedFile();
        String outputPath = selectedFile.getAbsolutePath();

        if (!outputPath.toLowerCase().endsWith(".pdf")) {
            outputPath += ".pdf";
        }

        File pdfFile = new File(outputPath);

        // 5. Confirm overwrite
        if (pdfFile.exists()) {
            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "File already exists. Do you want to replace it?",
                    "Confirm Overwrite",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );

            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }
        }

        // 6. Show progress dialog
        final JDialog progressDialog = new JDialog(this, "Generating PDF", true);
        progressDialog.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);

        JProgressBar progressBar = new JProgressBar();
        progressBar.setIndeterminate(true);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        panel.setBackground(Color.WHITE);

        JLabel progressLabel = new JLabel("Generating PDF. Please wait...");
        progressLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        panel.add(progressLabel, BorderLayout.NORTH);
        panel.add(progressBar, BorderLayout.CENTER);

        progressDialog.add(panel);
        progressDialog.setSize(420, 120);
        progressDialog.setLocationRelativeTo(this);

        // 7. Generate PDF in background
        SwingWorker<Void, Void> worker = new SwingWorker<Void, Void>() {
            private long startMillis;
            private long endMillis;
            private String startTime;
            private String endTime;
            private String difference;
            private final java.text.SimpleDateFormat dateFormat = new java.text.SimpleDateFormat("dd/MM/yyyy hh:mm:ss");

            @Override
            protected Void doInBackground() throws Exception {
                // Start time
                startMillis = System.currentTimeMillis();
                startTime = dateFormat.format(new java.util.Date(startMillis));
                generatePdf(cardList, pdfFile.getAbsolutePath());

                // End time
                endMillis = System.currentTimeMillis();
                endTime = dateFormat.format(new java.util.Date(endMillis));

                // Time difference
                long totalSeconds = (endMillis - startMillis) / 1000;
                long hours = totalSeconds / 3600;
                long minutes = (totalSeconds % 3600) / 60;
                long seconds = totalSeconds % 60;

                difference = String.format("%02d:%02d:%02d", hours, minutes, seconds);
                return null;
            }

            @Override
            protected void done() {
                progressDialog.dispose();

                try {
                    get();
                    JOptionPane.showMessageDialog(
                            Sheet25UpsView.this,
                            "PDF Generated Successfully!\n\n"
                            + "Batch No: " + batchNo
                            + "\nTotal Correct Cards: " + cardList.size()
                            + "\nStart Time: " + startTime
                            + "\nEnd Time: " + endTime
                            + "\nTime Difference: " + difference
                            + "\nSaved File: " + pdfFile.getAbsolutePath(),
                            "PDF Generated",
                            JOptionPane.INFORMATION_MESSAGE
                    );

                } catch (HeadlessException | InterruptedException | ExecutionException ex) {
                    ex.printStackTrace();
                    String errorMessage = ex.getCause() != null ? ex.getCause().getMessage() : ex.getMessage();

                    JOptionPane.showMessageDialog(
                            Sheet25UpsView.this,
                            "PDF generation failed:\n" + errorMessage,
                            "PDF Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        };

        worker.execute();
        progressDialog.setVisible(true);
    }

    // ==========================================
    // SHEET & CARD CONFIGURATION (in mm)
    // ==========================================
    private static final float PAGE_WIDTH = 468.0f;
    private static final float PAGE_HEIGHT = 313.0f;

    private static final float CARD_WIDTH = 85.0f;
    private static final float CARD_HEIGHT = 54.57f;

    // Exact X start (from left edge of sheet) for 5 columns
    private static final float[] CARD_X_COORDS = {14.26f, 102.76f, 191.26f, 279.76f, 368.26f};

    // Exact Y start (from top edge of sheet) for 5 rows
    private static final float[] CARD_Y_COORDS = {11.87f, 70.37f, 128.87f, 187.37f, 245.875f};

    private static final int COLS = CARD_X_COORDS.length; // 5
    private static final int ROWS = CARD_Y_COORDS.length; // 5
    private static final int CARDS_PER_SHEET = COLS * ROWS; // 25

    // Set true to draw card & photo guide borders for alignment testing
    private static final boolean SHOW_DEBUG_BOXES = false;

    // ==========================================
    // PHOTO CONFIGURATION (in mm, inside each card)
    // ==========================================
    private static final float PHOTO_LEFT = 5.0f; // Distance from card left edge
    private static final float PHOTO_TOP = 6.0f; // Distance from card top edge
    private static final float PHOTO_WIDTH = 24.977f;
    private static final float PHOTO_HEIGHT = 29.972f;

    // ==========================================
    // TEXT POSITION CONFIGURATION (in mm)
    // ==========================================
    private static final float ID_GAP = 3.5f; // Below photo bottom
    private static final float ARABIC_GAP = 5.0f; // Below ITS ID
    private static final float ENGLISH_GAP = 5.0f; // Below Arabic Name

    private static final float ARABIC_RIGHT = 5.0f; // Padding from card right edge
    private static final float ENGLISH_LEFT = 5.0f; // Padding from card left edge

    // ==========================================
    // FONT SIZES (in pt)
    // ==========================================
    private static final float ID_FONT_SIZE = 7f;
    private static final float ARABIC_FONT_SIZE = 8f;
    private static final float ENGLISH_FONT_SIZE = 8f;

    // ==========================================
    // FILE PATHS
    // ==========================================
    private static final String ARABIC_FONT_PATH
            = "application/master/storeandallocation/NotoNaskhArabic-Regular.ttf";

    // ==========================================
    // MM TO POINT CONVERSION (1 inch = 25.4 mm = 72 pt)
    // ==========================================
    private static float mm(float value) {
        return value * 72f / 25.4f;
    }

    // ==========================================
    // GENERATE PDF
    // ==========================================
    public static void generatePdf(List<CardDataDTO> records, String outputPath) throws Exception {
        if (records == null || records.isEmpty()) {
            throw new Exception("No card records available.");
        }

        Rectangle sheetSize = new Rectangle(
                mm(PAGE_WIDTH),
                mm(PAGE_HEIGHT)
        );

        Document document = new Document(sheetSize, 0, 0, 0, 0);
        PdfWriter writer = PdfWriter.getInstance(
                document,
                new FileOutputStream(outputPath)
        );

        writer.setFullCompression();
        writer.setCompressionLevel(9);

        boolean documentOpened = false;

        try {
            document.open();
            documentOpened = true;

            // Initialize the first PDF page
            document.add(new com.lowagie.text.Paragraph(" "));
            PdfContentByte cb = writer.getDirectContent();

            // 1. ITS ID FONT
            BaseFont idBaseFont = BaseFont.createFont(
                    BaseFont.HELVETICA_BOLD,
                    BaseFont.WINANSI,
                    BaseFont.NOT_EMBEDDED
            );

            // 2. ENGLISH FONT
            BaseFont englishBaseFont = BaseFont.createFont(
                    BaseFont.HELVETICA,
                    BaseFont.WINANSI,
                    BaseFont.NOT_EMBEDDED
            );

            java.io.InputStream fontStream = Sheet25UpsView.class.getClassLoader().getResourceAsStream(ARABIC_FONT_PATH);
            if (fontStream == null) {
                throw new Exception("Arabic font file not found: " + ARABIC_FONT_PATH);
            }
            byte[] fontBytes;
            try {
                fontBytes = fontStream.readAllBytes();
            } finally {
                fontStream.close();
            }

            BaseFont arabicBaseFont = BaseFont.createFont(
                    "NotoNaskhArabic-Regular.ttf",
                    BaseFont.IDENTITY_H,
                    BaseFont.EMBEDDED,
                    true,
                    fontBytes,
                    null
            );

            com.lowagie.text.Font idFont
                    = new com.lowagie.text.Font(idBaseFont, ID_FONT_SIZE);

            com.lowagie.text.Font englishNameFont
                    = new com.lowagie.text.Font(englishBaseFont, ENGLISH_FONT_SIZE);

            com.lowagie.text.Font arabicNameFont
                    = new com.lowagie.text.Font(arabicBaseFont, ARABIC_FONT_SIZE);

            Map<String, Image> imageCache = new HashMap<>();

            float cardW = mm(CARD_WIDTH);
            float cardH = mm(CARD_HEIGHT);

//            for (int i = 0; i < records.size(); i++) {
//
//                int position = i % CARDS_PER_SHEET;
//
//                // Start a new sheet after every 25 cards
//                if (i > 0 && position == 0) {
//                    document.newPage();
//                }
//
//                int row = position / COLS;
//                int col = position % COLS;
//
//                float cardX = mm(CARD_X_COORDS[col]);
//
//                float cardTop = mm(PAGE_HEIGHT - CARD_Y_COORDS[row]);
//                float cardY = cardTop - cardH;
//
//                drawCard(
//                        cb, cardX, cardY,
//                        cardW, cardH,
//                        records.get(i),
//                        idFont,
//                        englishNameFont,
//                        arabicNameFont,
//                        imageCache
//                );
//            }


//int totalRecords = records.size();
//
//int totalSheets = (int) Math.ceil(totalRecords / 25.0);
//
//for (int sheet = 0; sheet < totalSheets; sheet++) {
//
//    if (sheet > 0) {
//        document.newPage();
//    }
//
//    for (int row = 0; row < ROWS; row++) {
//
//        for (int col = 0; col < COLS; col++) {
//
//            // Record mapping: 25 UPS sheet-wise order
//            int recordIndex = (sheet * COLS)
//                    + (row * 50)
//                    + col;
//
//            // Do not print missing records
//            if (recordIndex >= totalRecords) {
//                continue;
//            }
//
//            float cardX = mm(CARD_X_COORDS[col]);
//
//            float cardTop = mm(PAGE_HEIGHT - CARD_Y_COORDS[row]);
//
//            float cardY = cardTop - cardH;
//
//            drawCard(
//                    cb,
//                    cardX,
//                    cardY,
//                    cardW,
//                    cardH,
//                    records.get(recordIndex),
//                    idFont,
//                    englishNameFont,
//                    arabicNameFont,
//                    imageCache
//            );
//        }
//    }
//}



int totalRecords = records.size();

int totalSheets = (int) Math.ceil(totalRecords / 25.0);

for (int sheet = 0; sheet < totalSheets; sheet++) {

    if (sheet > 0) {
        document.newPage();
    }

    for (int row = 0; row < ROWS; row++) {

        for (int col = 0; col < COLS; col++) {

            int recordIndex;

            // First 250 records: special 10-sheet printing sequence
            if (sheet < 10) {

                recordIndex = (sheet * 5)
                        + (row * 50)
                        + col;

            } 
            // After 250 records: normal serial-wise printing
            else {

                recordIndex = (sheet * 25)
                        + (row * 5)
                        + col;
            }

            // Check available records
            if (recordIndex >= totalRecords) {
                continue;
            }

            float cardX = mm(CARD_X_COORDS[col]);

            float cardTop = mm(PAGE_HEIGHT - CARD_Y_COORDS[row]);

            float cardY = cardTop - cardH;

            drawCard(
                    cb,
                    cardX,
                    cardY,
                    cardW,
                    cardH,
                    records.get(recordIndex),
                    idFont,
                    englishNameFont,
                    arabicNameFont,
                    imageCache
            );
        }
    }
}


        } finally {
            if (documentOpened && document.isOpen()) {
                document.close();
            }
        }
    }

    // ==========================================
    // DRAW INDIVIDUAL CARD
    // ==========================================
    private static void drawCard(PdfContentByte cb, float x, float y, float width, float height,
            CardDataDTO record,
            com.lowagie.text.Font idFont, com.lowagie.text.Font englishNameFont, com.lowagie.text.Font arabicNameFont,
            Map<String, Image> imageCache
    ) throws Exception {

        float cardTop = y + height;

        // Optional alignment guide boxes
        if (SHOW_DEBUG_BOXES) {
            cb.saveState();
            cb.setColorStroke(Color.LIGHT_GRAY);
            cb.setLineWidth(0.35f);
            cb.rectangle(x, y, width, height);
            cb.stroke();
            cb.restoreState();
        }

        // 1. PHOTO PATCH (24.977mm x 29.972mm)
        float photoW = mm(PHOTO_WIDTH);
        float photoH = mm(PHOTO_HEIGHT);
        float photoX = x + mm(PHOTO_LEFT);
        float photoY = cardTop - mm(PHOTO_TOP) - photoH;

        Image photo = imageCache.get(record.getPhoto());
        if (photo == null) {
            File photoFile = new File(record.getPhoto());
            if (!photoFile.exists() || !photoFile.isFile()) {
                throw new Exception("Photo not found: " + record.getPhoto());
            }
            photo = Image.getInstance(record.getPhoto());
            imageCache.put(record.getPhoto(), photo);
        }

        // Preserve original aspect ratio inside the exact photo patch
        float scale = Math.min(photoW / photo.getWidth(), photoH / photo.getHeight());
        float drawW = photo.getWidth() * scale;
        float drawH = photo.getHeight() * scale;
        float imageX = photoX + (photoW - drawW) / 2f;
        float imageY = photoY + (photoH - drawH) / 2f;

        cb.addImage(photo, drawW, 0, 0, drawH, imageX, imageY);

        if (SHOW_DEBUG_BOXES) {
            cb.saveState();
            cb.setColorStroke(Color.RED);
            cb.setLineWidth(0.35f);
            cb.rectangle(photoX, photoY, photoW, photoH);
            cb.stroke();
            cb.restoreState();
        }

        // 2. ITS ID - Centered below photo
        float idY = photoY - mm(ID_GAP);
        ColumnText.showTextAligned(
                cb,
                Element.ALIGN_CENTER,
                new Phrase(record.getItsId(), idFont),
                photoX + (photoW / 2f),
                idY,
                0
        );

        // 3. ARABIC NAME - Right aligned, RTL
        float arabicY = idY - mm(ARABIC_GAP);
        ColumnText.showTextAligned(
                cb,
                Element.ALIGN_RIGHT,
                new Phrase(record.getArabicName(), arabicNameFont),
                x + width - mm(ARABIC_RIGHT),
                arabicY,
                0,
                PdfWriter.RUN_DIRECTION_RTL,
                0
        );

        // 4. ENGLISH NAME - Left aligned
        float englishY = arabicY - mm(ENGLISH_GAP);
        ColumnText.showTextAligned(
                cb,
                Element.ALIGN_LEFT,
                new Phrase(record.getEnglishName(), englishNameFont),
                x + mm(ENGLISH_LEFT),
                englishY,
                0
        );
    }
}
