package application.master.inlaytesting;

import application.common.Common;
import application.helper.EqualSplitPanel;
import application.helper.GradientPanel;
import application.services.DataMappingService;
import application.services.DataMappingService.ScannedRecordDTO;
import application.ui.AppExitHelper;
import application.ui.UIHelper;
import application.ui.UserManualManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class InlayTesting_2Ups extends JFrame {

    private final DataMappingService mappingService = new DataMappingService();

    // Configurable Box/Lot Quantity Limit
    private final int BOX_BATCH_LIMIT = 5;

    private JLabel lblBatchCount;
    private JLabel lblRemainingQuota;
    private JTextField txtQr;
    private JTextField txtPid1;
    private JTextField txtPid2;

    // Right-side Table view components
    private JTable scannedTable;
    private DefaultTableModel tableModel;

    // 2 HF Card slots (Indexed 1 and 2)
    private final JTextField[] txtHfCards = new JTextField[3];
    private final JPanel[] slotCards = new JPanel[3];
    private final JLabel[] lblSlotStatuses = new JLabel[3];

    // Color Constants for States
    private static final Color COLOR_IDLE = new Color(225, 228, 232);      // Gray
    private static final Color COLOR_PASS = new Color(209, 231, 221);      // Green
    private static final Color COLOR_FAIL = new Color(248, 215, 218);      // Red
    private static final Color BORDER_IDLE = new Color(180, 185, 190);
    private static final Color BORDER_PASS = new Color(25, 135, 84);
    private static final Color BORDER_FAIL = new Color(220, 53, 69);

    public InlayTesting_2Ups() {
        setTitle("Antenna Laying - Final Testing - " + Common.exeTitle);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                AppExitHelper.confirmAndExit(InlayTesting_2Ups.this, null);
            }
        });

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setMinimumSize(new Dimension(1050, 700));
        setLocationRelativeTo(null);

        GradientPanel mainBackground = new GradientPanel(new Color(240, 245, 255), new Color(224, 232, 255));
        mainBackground.setLayout(new BorderLayout());
        setContentPane(mainBackground);

        // Header
        JPanel headerBar = new JPanel(new BorderLayout());
        headerBar.setOpaque(false);
        headerBar.setBorder(new EmptyBorder(20, 30, 10, 30));

        JLabel titleLabel = new JLabel("Antenna Laying - Final Testing (User ID: " + Common.userId + " | Target Lot: " + BOX_BATCH_LIMIT + ")");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(new Color(13, 110, 253));

        JPanel headerRightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        headerRightPanel.setOpaque(false);

        JButton btnBack = new JButton("← Back to Dashboard");
        UIHelper.styleButton(btnBack, new Color(108, 117, 125));
        btnBack.addActionListener(e -> {
            dispose();
            application.master.Dashboard dashboard = new application.master.Dashboard();
            dashboard.setExtendedState(JFrame.MAXIMIZED_BOTH);
            dashboard.setVisible(true);
        });

        JButton infoBtn = new JButton("?");
        UIHelper.styleInfoButton(infoBtn);
        infoBtn.setToolTipText("User Manual & Help");
        infoBtn.addActionListener(e -> UserManualManager.showInlayTesting2UpsManual(this));

        headerRightPanel.add(btnBack);
        headerRightPanel.add(infoBtn);

        headerBar.add(titleLabel, BorderLayout.WEST);
        headerBar.add(headerRightPanel, BorderLayout.EAST);
        mainBackground.add(headerBar, BorderLayout.NORTH);

        JPanel leftCard = createLeftCard();
        JPanel rightCard = createRightCard();

        EqualSplitPanel splitContentPanel = new EqualSplitPanel(leftCard, rightCard, 20);

        JPanel centerContainer = new JPanel(new BorderLayout(0, 15));
        centerContainer.setOpaque(false);
        centerContainer.setBorder(new EmptyBorder(10, 30, 30, 30));
        centerContainer.add(splitContentPanel, BorderLayout.CENTER);

        mainBackground.add(centerContainer, BorderLayout.CENTER);

        refreshTableAndCounters();
        SwingUtilities.invokeLater(() -> txtQr.requestFocusInWindow());
        setVisible(true);
    }

    private JPanel createLeftCard() {
        JPanel leftCard = new JPanel(new BorderLayout(0, 15));
        leftCard.setBackground(Color.WHITE);
        leftCard.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 220, 230), 1, true),
                new EmptyBorder(20, 20, 20, 20)
        ));

        JPanel workflowPanel = new JPanel();
        workflowPanel.setLayout(new BoxLayout(workflowPanel, BoxLayout.Y_AXIS));
        workflowPanel.setBackground(Color.WHITE);
        workflowPanel.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 220, 230), 1, true),
                new EmptyBorder(15, 20, 15, 20)
        ));

        // --- Row 1: QR ID & Search ---
        JPanel pnlBarcode = new JPanel(new BorderLayout(5, 5));
        pnlBarcode.setOpaque(false);
        pnlBarcode.setMaximumSize(new Dimension(Integer.MAX_VALUE, 70));

        JLabel lblQr = new JLabel("QR ID (Scan & Search):");
        lblQr.setFont(new Font("Segoe UI", Font.BOLD, 12));

        JPanel searchBarWrapper = new JPanel(new BorderLayout(8, 0));
        searchBarWrapper.setOpaque(false);

        txtQr = new JTextField();
        txtQr.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtQr.setPreferredSize(new Dimension(0, 32));

        JButton btnSearchQr = new JButton("Search");
        UIHelper.styleButton(btnSearchQr, new Color(13, 110, 253));
        btnSearchQr.addActionListener(e -> searchQrAction());

        searchBarWrapper.add(txtQr, BorderLayout.CENTER);
        searchBarWrapper.add(btnSearchQr, BorderLayout.EAST);

        pnlBarcode.add(lblQr, BorderLayout.NORTH);
        pnlBarcode.add(searchBarWrapper, BorderLayout.CENTER);

        // --- Row 2: Retrieved Product IDs ---
        JPanel pnlPidRow = new JPanel(new GridLayout(1, 2, 15, 0));
        pnlPidRow.setOpaque(false);
        pnlPidRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 65));

        JPanel pnlPid1 = new JPanel(new BorderLayout(3, 3));
        pnlPid1.setOpaque(false);
        JLabel lblPid1Title = new JLabel("P-ID 1 (Retrieved):");
        lblPid1Title.setFont(new Font("Segoe UI", Font.BOLD, 11));
        txtPid1 = new JTextField();
        txtPid1.setEditable(false);
        txtPid1.setBackground(new Color(245, 247, 250));
        txtPid1.setPreferredSize(new Dimension(0, 38));
        txtPid1.setFont(new Font("Segoe UI", Font.BOLD, 13));
        pnlPid1.add(lblPid1Title, BorderLayout.NORTH);
        pnlPid1.add(txtPid1, BorderLayout.CENTER);

        JPanel pnlPid2 = new JPanel(new BorderLayout(3, 3));
        pnlPid2.setOpaque(false);
        JLabel lblPid2Title = new JLabel("P-ID 2 (Retrieved):");
        lblPid2Title.setFont(new Font("Segoe UI", Font.BOLD, 11));
        txtPid2 = new JTextField();
        txtPid2.setEditable(false);
        txtPid2.setBackground(new Color(245, 247, 250));
        txtPid2.setPreferredSize(new Dimension(0, 38));
        txtPid2.setFont(new Font("Segoe UI", Font.BOLD, 13));
        pnlPid2.add(lblPid2Title, BorderLayout.NORTH);
        pnlPid2.add(txtPid2, BorderLayout.CENTER);

        pnlPidRow.add(pnlPid1);
        pnlPidRow.add(pnlPid2);

        // --- Row 3: HF Cards Input Row (Slot 1 & Slot 2) ---
        JPanel pnlHfCardsRow = new JPanel(new GridLayout(1, 2, 15, 0));
        pnlHfCardsRow.setOpaque(false);
        pnlHfCardsRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));

        for (int i = 1; i <= 2; i++) {
            slotCards[i] = new JPanel(new BorderLayout(5, 5));
            slotCards[i].setBackground(COLOR_IDLE);
            slotCards[i].setBorder(BorderFactory.createCompoundBorder(
                    new LineBorder(BORDER_IDLE, 2, true),
                    new EmptyBorder(8, 10, 8, 10)
            ));

            JPanel topCardHeader = new JPanel(new BorderLayout());
            topCardHeader.setOpaque(false);

            JLabel lblSlotCoord = new JLabel("HF Card " + i + " (UID)");
            lblSlotCoord.setFont(new Font("Segoe UI", Font.BOLD, 12));

            lblSlotStatuses[i] = new JLabel("IDLE", SwingConstants.RIGHT);
            lblSlotStatuses[i].setFont(new Font("Segoe UI", Font.BOLD, 11));
            lblSlotStatuses[i].setForeground(Color.GRAY);

            topCardHeader.add(lblSlotCoord, BorderLayout.WEST);
            topCardHeader.add(lblSlotStatuses[i], BorderLayout.EAST);
            slotCards[i].add(topCardHeader, BorderLayout.NORTH);

            txtHfCards[i] = new JTextField();
            txtHfCards[i].setFont(new Font("Segoe UI", Font.PLAIN, 14));
            txtHfCards[i].setPreferredSize(new Dimension(0, 38));
            slotCards[i].add(txtHfCards[i], BorderLayout.CENTER);
        }

        pnlHfCardsRow.add(slotCards[1]);
        pnlHfCardsRow.add(slotCards[2]);

        txtQr.addActionListener(e -> searchQrAction());

        txtHfCards[1].addActionListener(e -> {
            evaluateSlot(1);
            if (!txtHfCards[1].getText().trim().isEmpty()) {
                txtHfCards[2].requestFocusInWindow();
            }
        });
        txtHfCards[1].addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                evaluateSlot(1);
            }
        });

        txtHfCards[2].addActionListener(e -> {
            evaluateSlot(2);
            processAndRecordInspection();
        });
        txtHfCards[2].addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                evaluateSlot(2);
            }
        });

        workflowPanel.add(pnlBarcode);
        workflowPanel.add(Box.createVerticalStrut(15));
        workflowPanel.add(pnlPidRow);
        workflowPanel.add(Box.createVerticalStrut(20));
        workflowPanel.add(pnlHfCardsRow);

        leftCard.add(workflowPanel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 1, 10, 0));
        buttonPanel.setBackground(Color.WHITE);

        JButton btnClearAllInputs = new JButton("Reset Form Inputs");
        UIHelper.styleButton(btnClearAllInputs, new Color(108, 117, 125));
        btnClearAllInputs.addActionListener(e -> {
            resetAllFields();
            txtQr.requestFocusInWindow();
        });

        buttonPanel.add(btnClearAllInputs);
        leftCard.add(buttonPanel, BorderLayout.SOUTH);

        return leftCard;
    }

    private JPanel createRightCard() {
        JPanel rightCard = new JPanel(new BorderLayout(0, 10));
        rightCard.setBackground(Color.WHITE);
        rightCard.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 220, 230), 1, true),
                new EmptyBorder(20, 20, 20, 20)
        ));

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);

        JLabel lblListTitle = new JLabel("User Scanned Records & Batch Quota");
        lblListTitle.setFont(new Font("Segoe UI", Font.BOLD, 15));
        headerPanel.add(lblListTitle, BorderLayout.WEST);

        JPanel countersPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        countersPanel.setOpaque(false);

        lblBatchCount = new JLabel("Current Lot Scanned: 0/" + BOX_BATCH_LIMIT);
        lblBatchCount.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblBatchCount.setForeground(new Color(13, 110, 253));

        lblRemainingQuota = new JLabel("Remaining: " + BOX_BATCH_LIMIT);
        lblRemainingQuota.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblRemainingQuota.setForeground(new Color(40, 167, 69));

        countersPanel.add(lblBatchCount);
        countersPanel.add(lblRemainingQuota);
        headerPanel.add(countersPanel, BorderLayout.EAST);

        rightCard.add(headerPanel, BorderLayout.NORTH);

        String[] columns = {"ID", "QR Code", "UID 1", "UID 2", "Label No", "Time"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        scannedTable = new JTable(tableModel);
        scannedTable.setRowHeight(26);
        scannedTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        scannedTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        scannedTable.getColumnModel().getColumn(0).setPreferredWidth(40);

        JScrollPane tableScroll = new JScrollPane(scannedTable);
        tableScroll.setBorder(new LineBorder(new Color(220, 220, 230), 1));
        rightCard.add(tableScroll, BorderLayout.CENTER);

        return rightCard;
    }

    private void refreshTableAndCounters() {
        tableModel.setRowCount(0);

        int currentCount = mappingService.getUserCurrentBatchCount(Common.userId);
        int remaining = Math.max(0, BOX_BATCH_LIMIT - currentCount);

        lblBatchCount.setText("Current Lot Scanned: " + currentCount + "/" + BOX_BATCH_LIMIT);
        lblRemainingQuota.setText("Remaining: " + remaining);

        List<ScannedRecordDTO> records = mappingService.getUserScannedRecords(Common.userId);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        for (ScannedRecordDTO rec : records) {
            String timeStr = rec.createdAt != null ? sdf.format(rec.createdAt) : "";
            tableModel.addRow(new Object[]{
                rec.id,
                rec.qr,
                rec.uid1,
                rec.uid2,
                (rec.labelNo != null && !rec.labelNo.trim().isEmpty() ? rec.labelNo : "Pending Lot..."),
                timeStr
            });
        }
    }

    private void searchQrAction() {
        String qr = txtQr.getText().trim();
        if (qr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter or scan a QR ID first.", "Input Required", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (mappingService.isQrAlreadyScanned(qr)) {
            JOptionPane.showMessageDialog(this, "QR ID '" + qr + "' already exists in database!", "Duplicate Error", JOptionPane.ERROR_MESSAGE);
            resetAllFields();
            return;
        }

        RecordEntry result = searchByQr(qr);
        if (result == null) {
            JOptionPane.showMessageDialog(this, "QR ID format invalid or not recognized.", "Not Found", JOptionPane.ERROR_MESSAGE);
            resetAllFields();
            return;
        }

        txtPid1.setText(result.pid1);
        txtPid2.setText(result.pid2);
        txtHfCards[1].setText("");
        txtHfCards[2].setText("");
        resetSlotStates();

        txtHfCards[1].requestFocusInWindow();
    }

    private void evaluateSlot(int slotNumber) {
        String val = txtHfCards[slotNumber].getText().trim();
        if (!val.isEmpty()) {
            boolean pass = !val.toLowerCase().contains("fail");
            setSlotState(slotNumber, pass, pass ? "PASS" : "FAIL");
        }
    }

    private void processAndRecordInspection() {
        String qr = txtQr.getText().trim();
        String pid1 = txtPid1.getText().trim();
        String pid2 = txtPid2.getText().trim();
        String card1 = txtHfCards[1].getText().trim();
        String card2 = txtHfCards[2].getText().trim();

        if (qr.isEmpty() || pid1.isEmpty() || pid2.isEmpty() || card1.isEmpty() || card2.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields (QR and both HF cards) must be filled.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            if (mappingService.isQrAlreadyScanned(qr) || mappingService.isUidAlreadyScanned(card1) || mappingService.isUidAlreadyScanned(card2)) {
                JOptionPane.showMessageDialog(this, "Duplicate QR or Card UID detected in database!", "Duplicate Error", JOptionPane.ERROR_MESSAGE);
                resetAllFields();
                return;
            }

            String[] uids = {"", card1, card2};
            List<Integer> dbMissing = mappingService.validateDatabaseBatchSlots(uids);
            if (!dbMissing.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Card UIDs not found in master database or reel assignment.", "Database Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int currentBatchCount = mappingService.getUserCurrentBatchCount(Common.userId);
            String labelNoToAssign = null;

            // When reaching the 50 limit, prompt for box label number
            if (currentBatchCount + 1 >= BOX_BATCH_LIMIT) {
                while (true) {
                    labelNoToAssign = JOptionPane.showInputDialog(this,
                            "Lot limit of " + BOX_BATCH_LIMIT + " reached for User ID: " + Common.userId + "!\nPlease enter/scan a unique Box Label No:",
                            "Mandatory Box Label Assignment",
                            JOptionPane.QUESTION_MESSAGE);

                    if (labelNoToAssign == null || labelNoToAssign.trim().isEmpty()) {
                        JOptionPane.showMessageDialog(this, "Box Label Number is compulsory to complete the lot. Scan cancelled.", "Label Required", JOptionPane.WARNING_MESSAGE);
                        return;
                    }

                    labelNoToAssign = labelNoToAssign.trim();
                    
                    // FORMAT VALIDATION: Check if label starts with "EP_"
                    if (!labelNoToAssign.startsWith("EP_")) {
                        JOptionPane.showMessageDialog(this,
                                "Invalid Label Format!\nScanned barcode/label must start with 'EP_' (e.g., EP_121126_0001).\nPlease scan a valid box label.",
                                "Format Error",
                                JOptionPane.ERROR_MESSAGE);
                        continue; // Re-prompt user
                    }

                    // CRITICAL DUPLICATE CHECK: Prevent using an already assigned label number
                    if (mappingService.isLabelNoAlreadyExists(labelNoToAssign)) {
                        JOptionPane.showMessageDialog(this,
                                "Error: Label Number '" + labelNoToAssign + "' already exists in the database!\nYou cannot assign the same label number to multiple lots.",
                                ", Duplicate Label Error",
                                JOptionPane.ERROR_MESSAGE);
                        // Loop continues to let the user re-enter a valid unique label number
                    } else {
                        break; // Valid unique label, proceed
                    }
                }
            }

            boolean success = mappingService.saveScannedItemAndUpdateMaster(qr, pid1, pid2, card1, card2, Common.userId, labelNoToAssign);

            if (success) {
                setSlotState(1, true, "PASS");
                setSlotState(2, true, "PASS");

                if (labelNoToAssign != null) {
                    JOptionPane.showMessageDialog(this, "Lot successfully completed and assigned to Label No: " + labelNoToAssign, "Lot Completed", JOptionPane.INFORMATION_MESSAGE);
                }

                refreshTableAndCounters();
                resetAllFields();
                txtQr.requestFocusInWindow();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to save record.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error during processing: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void resetAllFields() {
        txtQr.setText("");
        txtPid1.setText("");
        txtPid2.setText("");
        txtHfCards[1].setText("");
        txtHfCards[2].setText("");
        resetSlotStates();
    }

    private void setSlotState(int slotNumber, boolean isPass, String statusText) {
        JPanel targetCard = slotCards[slotNumber];
        JLabel targetStatusLbl = lblSlotStatuses[slotNumber];
        targetCard.setBackground(isPass ? COLOR_PASS : COLOR_FAIL);
        targetStatusLbl.setForeground(isPass ? new Color(25, 135, 84) : Color.RED);
        targetStatusLbl.setText(statusText);
    }

    private void resetSlotStates() {
        for (int i = 1; i <= 2; i++) {
            slotCards[i].setBackground(COLOR_IDLE);
            slotCards[i].setBorder(BorderFactory.createCompoundBorder(
                    new LineBorder(BORDER_IDLE, 2, true),
                    new EmptyBorder(6, 10, 6, 10)
            ));
            lblSlotStatuses[i].setForeground(Color.GRAY);
            lblSlotStatuses[i].setText("IDLE");
        }
    }

    public static class RecordEntry {

        public String qrId, pid1, pid2, timestamp;

        public RecordEntry(String qrId, String pid1, String pid2, String hfUid1, String hfUid2, String timestamp) {
            this.qrId = qrId;
            this.pid1 = pid1;
            this.pid2 = pid2;
            this.timestamp = timestamp;
        }
    }

    public RecordEntry searchByQr(String qrId) {
        if (qrId == null || qrId.trim().isEmpty()) {
            return null;
        }
        String trimmedId = qrId.trim().toUpperCase();
        if (trimmedId.startsWith("EPP") && trimmedId.length() >= 15) {
            try {
                String[] parts = trimmedId.split("_");
                if (parts.length >= 3) {
                    String datePart = parts[1];
                    int seqNum = Integer.parseInt(parts[2]);
                    String firstCode = String.format("PG_EP_%s_%06d", datePart, (2 * seqNum) - 1);
                    String secondCode = String.format("PG_EP_%s_%06d", datePart, 2 * seqNum);
                    return new RecordEntry(qrId, firstCode, secondCode, "", "", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
                }
            } catch (NumberFormatException ignored) {
            }
        }
        return null;
    }

}
