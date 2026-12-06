package application.master.storeandallocation;

import application.bean.ResponseFileItem;
import application.common.Common;
import application.helper.GradientPanel;
import application.helper.ResponseFileDownloadSupport;
import application.master.Dashboard;
import application.services.ResponseFileService;
import application.services.ResponseFileService.BatchOption;
import application.services.ResponseFileService.SaveResult;
import application.ui.AppExitHelper;
import application.ui.UIHelper;
import application.ui.UserManualManager;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.event.TableModelEvent;
import javax.swing.table.DefaultTableModel;

import java.io.File;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;

public class ResponseFileView extends JFrame {

    public enum SystemModule {
        RES("RES"),
        CHK("CHK"),
        PRN("PRN"),
        PRD("PRD"),
        STS("STS");

        private final String processName;

        SystemModule(String displayName) {
            this.processName = displayName;
        }

        public String getDisplayName() {
            return processName;
        }
    }

    // Response Codes Reference for CHK Stage
    public enum ResponseCode {
        OK("OK", "Ok Data"),
        ITM("ITM", "ITS ID Missing/Problematic"),
        HOF("HOF", "HOF ID Missing/Problematic"),
        NME("NME", "English Name Problem"),
        NMA("NMA", "Arabic Name Problem"),
        PHO("PHO", "Photo Problem/Missing/Other"),
        PRV("PRV", "Card Preview Image Problem/Missing/Other"),
        ADD("ADD", "Address Missing"),
        JMI("JMI", "Jamiaat Missing"),
        JMA("JMA", "Jamaat Missing"),
        CNT("CNT", "Country of Dispatch Missing");

        private final String code;
        private final String meaning;

        ResponseCode(String code, String meaning) {
            this.code = code;
            this.meaning = meaning;
        }

        public String getCode() {
            return code;
        }

        public String getMeaning() {
            return meaning;
        }
    }

    private final ResponseFileService responseFileService = new ResponseFileService();

    private static final int COL_PROCESS = 0;
    private static final int COL_ACCESS_GRANTED = 1;
    private static final int COL_DOWNLOAD = 2;

    private final JComboBox<ResponseFileItem> cmbBatchs;
    private final JTable tableResponses;
    private final DefaultTableModel tableModel;
    private final JLabel lblTableTitle;

    // Tracks completed processes from DB for the selected batch
    private final Map<String, Boolean> completedStatus = new HashMap<>();
    private boolean isUpdatingTable = false;

    public ResponseFileView() {
        setTitle("Response File - " + Common.exeTitle);

        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                AppExitHelper.confirmAndExit(ResponseFileView.this, null);
            }
        });

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setMinimumSize(new Dimension(1000, 700));
        setLocationRelativeTo(null);

        // Main Background Gradient
        JPanel mainBackground = new GradientPanel(new Color(240, 245, 255), new Color(224, 232, 255));
        mainBackground.setLayout(new BorderLayout());
        setContentPane(mainBackground);

        // =====================================================================
        // HEADER BAR
        // =====================================================================
        JPanel headerBar = new JPanel(new BorderLayout());
        headerBar.setOpaque(false);
        headerBar.setBorder(new EmptyBorder(15, 25, 10, 25));

        JLabel titleLabel = new JLabel("Response File");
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
        infoBtn.addActionListener(e -> UserManualManager.showRoleAccessManual(this));

        headerRightPanel.add(btnBack);
        headerRightPanel.add(infoBtn);

        headerBar.add(titleLabel, BorderLayout.WEST);
        headerBar.add(headerRightPanel, BorderLayout.EAST);
        mainBackground.add(headerBar, BorderLayout.NORTH);

        // =====================================================================
        // CENTER CONTAINER
        // =====================================================================
        JPanel centerContainer = new JPanel(new BorderLayout(0, 15));
        centerContainer.setOpaque(false);
        centerContainer.setBorder(new EmptyBorder(5, 25, 25, 25));

        // --- TOP SELECTION PANEL (Batch Selector) ---
        JPanel topSelectPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        topSelectPanel.setBackground(Color.WHITE);
        topSelectPanel.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 220, 230), 1, true),
                new EmptyBorder(10, 15, 10, 15)
        ));

        JLabel lblSelectUser = new JLabel("Select Batch No:");
        lblSelectUser.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblSelectUser.setForeground(new Color(70, 70, 70));

        cmbBatchs = new JComboBox<>();
        cmbBatchs.setPreferredSize(new Dimension(300, 32));
        cmbBatchs.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cmbBatchs.setBackground(Color.WHITE);
        cmbBatchs.addActionListener(e -> {
            ResponseFileItem selectedBatch = (ResponseFileItem) cmbBatchs.getSelectedItem();
            if (selectedBatch != null && selectedBatch.getId() != -1) {
                loadBatchProcessStatus(selectedBatch.getId());
            } else {
                clearPermissionsTable();
            }
        });

        topSelectPanel.add(lblSelectUser);
        topSelectPanel.add(cmbBatchs);
        centerContainer.add(topSelectPanel, BorderLayout.NORTH);

        // --- CENTER TABLE PANEL (Modules, Checkbox Permissions & Download) ---
        JPanel tablePanel = new JPanel(new BorderLayout(0, 10));
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 220, 230), 1, true),
                new EmptyBorder(15, 15, 15, 15)
        ));

        lblTableTitle = new JLabel("Module Permissions (Order: RES → CHK → PRN | PRD & STS shown when RES, CHK, PRN are all true)");
        lblTableTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblTableTitle.setForeground(new Color(40, 40, 40));
        tablePanel.add(lblTableTitle, BorderLayout.NORTH);

        String[] columns = {"Process Name", "Access Granted", "Download"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == COL_ACCESS_GRANTED) {
                    return Boolean.class;
                }
                return Object.class;
            }

            @Override
            public boolean isCellEditable(int row, int column) {
                ResponseFileItem selectedBatch = getSelectedValidBatch();
                if (selectedBatch == null) {
                    return false;
                }

                String processName = String.valueOf(getValueAt(row, COL_PROCESS));

                if (column == COL_ACCESS_GRANTED) {
                    if (!isSelectableProcess(processName)) {
                        return false;
                    }
                    // Completed processes stay checked and locked
                    return !completedStatus.getOrDefault(processName, false);
                }

                if (column == COL_DOWNLOAD) {
                    return isDownloadShown(processName);
                }

                return false;
            }
        };

        tableModel.addTableModelListener(this::handleTableCheckboxChange);

        tableResponses = new JTable(tableModel);
        tableResponses.setRowHeight(36);
        tableResponses.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tableResponses.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));

        // 3rd column: Download icon renderer & editor
        tableResponses.getColumnModel().getColumn(COL_DOWNLOAD).setCellRenderer(
                ResponseFileDownloadSupport.createRenderer(COL_PROCESS, this::isDownloadShown)
        );
        tableResponses.getColumnModel().getColumn(COL_DOWNLOAD).setCellEditor(
                ResponseFileDownloadSupport.createEditor(COL_PROCESS, this::onDownloadClick)
        );
        tableResponses.getColumnModel().getColumn(COL_DOWNLOAD).setPreferredWidth(100);

        JScrollPane scrollPane = new JScrollPane(tableResponses);
        scrollPane.setBorder(null);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        // --- BOTTOM ACTION PANEL (Centered Save & Clear Buttons) ---
        JPanel bottomActionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        bottomActionPanel.setOpaque(false);

        JButton btnSaveResponse = new JButton("Save Response");
        UIHelper.styleButton(btnSaveResponse, new Color(13, 110, 253));
        btnSaveResponse.addActionListener(e -> save());

        JButton btnClearRoles = new JButton("Clear");
        UIHelper.styleButton(btnClearRoles, new Color(108, 117, 125));
        btnClearRoles.addActionListener(e -> clearForm());

        bottomActionPanel.add(btnSaveResponse);
        bottomActionPanel.add(btnClearRoles);

        tablePanel.add(bottomActionPanel, BorderLayout.SOUTH);
        centerContainer.add(tablePanel, BorderLayout.CENTER);

        mainBackground.add(centerContainer, BorderLayout.CENTER);

        // Initialize Data
        clearPermissionsTable();
        loadBatchIntoDropdown();

        setVisible(true);
    }

    /**
     * Returns true when RES, CHK, and PRN are all true (1, 1, 1) for the
     * selected batch.
     */
    private boolean areAllThreeCompleted() {
        return completedStatus.getOrDefault("RES", false)
                && completedStatus.getOrDefault("CHK", false)
                && completedStatus.getOrDefault("PRN", false);
    }

    private ResponseFileItem getSelectedValidBatch() {
        ResponseFileItem selectedBatch = (ResponseFileItem) cmbBatchs.getSelectedItem();
        if (selectedBatch == null || selectedBatch.getId() == -1) {
            return null;
        }
        return selectedBatch;
    }

    /**
     * Shows download icon when: - A valid batch is selected, AND - For RES,
     * CHK, PRN: that module is true for the batch - For PRD, STS: RES, CHK, and
     * PRN are all true for the batch
     */
    private boolean isDownloadShown(String processName) {
        if (getSelectedValidBatch() == null) {
            return false;
        }
        if ("PRD".equals(processName) || "STS".equals(processName)) {
            return areAllThreeCompleted();
        }
        if (!"RES".equals(processName) && !"CHK".equals(processName) && !"PRN".equals(processName)) {
            return false;
        }
        return completedStatus.getOrDefault(processName, false);
    }

    /**
     * PRD and STS are not used in this screen and are not auto-generated here.
     */
    private boolean isSelectableProcess(String processName) {
        return "RES".equals(processName) || "CHK".equals(processName) || "PRN".equals(processName);
    }

    /**
     * Enforces: 1. PRD and STS cannot be selected. 2. Only one non-completed
     * checkbox can be selected at a time. 3. Sequential order: RES -> CHK ->
     * PRN.
     */
    private void handleTableCheckboxChange(TableModelEvent e) {
        if (isUpdatingTable || e.getType() != TableModelEvent.UPDATE) {
            return;
        }

        int col = e.getColumn();
        if (col != COL_ACCESS_GRANTED) {
            return;
        }

        int changedRow = e.getFirstRow();
        if (changedRow < 0 || changedRow >= tableModel.getRowCount()) {
            return;
        }

        String processName = String.valueOf(tableModel.getValueAt(changedRow, COL_PROCESS));
        boolean isChecked = Boolean.TRUE.equals(tableModel.getValueAt(changedRow, col));

        if (isChecked && !isSelectableProcess(processName)) {
            final int rowToUncheck = changedRow;
            SwingUtilities.invokeLater(() -> {
                isUpdatingTable = true;
                try {
                    tableModel.setValueAt(false, rowToUncheck, COL_ACCESS_GRANTED);
                } finally {
                    isUpdatingTable = false;
                }
            });

            JOptionPane.showMessageDialog(
                    this,
                    processName + " is not required here and is not generated automatically in this process.",
                    "Process Not Applicable",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        if (isChecked && !canSelectProcess(processName)) {
            final int rowToUncheck = changedRow;
            SwingUtilities.invokeLater(() -> {
                isUpdatingTable = true;
                try {
                    tableModel.setValueAt(false, rowToUncheck, COL_ACCESS_GRANTED);
                } finally {
                    isUpdatingTable = false;
                }
            });

            String requiredPrev = "CHK".equals(processName) ? "RES" : "CHK";
            JOptionPane.showMessageDialog(
                    this,
                    "Please complete " + requiredPrev + " before selecting " + processName + ".",
                    "Sequential Order Required",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        // Keep only one active Access Granted selection at a time (while keeping DB-completed boxes checked)
        if (isChecked) {
            SwingUtilities.invokeLater(() -> {
                isUpdatingTable = true;
                try {
                    for (int row = 0; row < tableModel.getRowCount(); row++) {
                        if (row == changedRow) {
                            continue;
                        }
                        String otherProcess = String.valueOf(tableModel.getValueAt(row, COL_PROCESS));
                        boolean alreadyDone = completedStatus.getOrDefault(otherProcess, false);
                        tableModel.setValueAt(alreadyDone, row, COL_ACCESS_GRANTED);
                    }
                } finally {
                    isUpdatingTable = false;
                }
            });
        }
    }

    private boolean canSelectProcess(String processName) {
        if (!isSelectableProcess(processName)) {
            return false;
        }

        boolean resDone = completedStatus.getOrDefault("RES", false);
        boolean chkDone = completedStatus.getOrDefault("CHK", false);

        if ("CHK".equals(processName)) {
            return resDone;
        }
        if ("PRN".equals(processName)) {
            return resDone && chkDone;
        }
        return true;
    }

    private void loadBatchProcessStatus(int fileHeaderId) {
        completedStatus.clear();

        try {
            Map<String, Boolean> statusFromDb = responseFileService.getBatchProcessStatus(fileHeaderId);
            completedStatus.put("RES", statusFromDb.getOrDefault("RES", false));
            completedStatus.put("CHK", statusFromDb.getOrDefault("CHK", false));
            completedStatus.put("PRN", statusFromDb.getOrDefault("PRN", false));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Error loading batch status: " + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
            clearPermissionsTable();
            return;
        }

        if (areAllThreeCompleted()) {
            lblTableTitle.setText("Module Permissions (RES, CHK, PRN all true — PRD & STS download enabled)");
        } else {
            lblTableTitle.setText("Module Permissions (Order: RES → CHK → PRN | PRD & STS shown when RES, CHK, PRN are all true)");
        }

        isUpdatingTable = true;
        try {
            tableModel.setRowCount(0);
            for (SystemModule mod : SystemModule.values()) {
                String name = mod.getDisplayName();
                boolean done = isSelectableProcess(name) && completedStatus.getOrDefault(name, false);
                tableModel.addRow(new Object[]{name, done, isDownloadShown(name)});
            }
        } finally {
            isUpdatingTable = false;
        }
    }

    // =========================================================================
    // SEPARATE DOWNLOAD FUNCTIONS
    // =========================================================================
    private void onDownloadClick(int row) {
        if (row < 0 || row >= tableModel.getRowCount()) {
            return;
        }

        ResponseFileItem batch = getSelectedValidBatch();
        if (batch == null) {
            return;
        }

        String processName = String.valueOf(tableModel.getValueAt(row, COL_PROCESS));
        if (!isDownloadShown(processName)) {
            return;
        }

        switch (processName) {
            case "RES":
                handleResDownload(batch);
                break;
            case "CHK":
                handleChkDownload(batch);
                break;
            case "PRN":
                handlePrnDownload(batch);
                break;
            case "PRD":
                handlePrdDownload(batch);
                break;
            case "STS":
                handleStsDownload(batch);
                break;
            default:
                break;
        }
    }

    @FunctionalInterface
    private interface CsvExporter {

        int export(String batchNo, File targetFile) throws Exception;
    }

    private void handleResDownload(ResponseFileItem batch) {
        downloadProcessCsv(batch, "RES", responseFileService::exportResCsv);
    }

    private void handleChkDownload(ResponseFileItem batch) {
        downloadProcessCsv(batch, "CHK", responseFileService::exportChkCsv);
    }

    private void handlePrnDownload(ResponseFileItem batch) {
        downloadProcessCsv(batch, "PRN", responseFileService::exportPrnCsv);
    }
    
    private void handlePrdDownload(ResponseFileItem batch) {
        downloadProcessCsv(batch, "PRD", responseFileService::exportPrdCsv);
    }

    private void handleStsDownload(ResponseFileItem batch) {
        downloadProcessCsv(batch, "STS", responseFileService::exportStsCsv);
    }

    private void downloadProcessCsv(ResponseFileItem batch, String fileType, CsvExporter exporter) {
        if (batch == null || batch.getId() == -1 || batch.getBatchNo() == null || batch.getBatchNo().trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a valid Batch No before downloading the " + fileType + " file.",
                    "Validation",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        String batchNo = batch.getBatchNo().trim();
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Save " + fileType + " CSV File");
        chooser.setSelectedFile(new File(fileType + batchNo + ".csv"));
        chooser.setFileFilter(new FileNameExtensionFilter("CSV Files (*.csv)", "csv"));

        int selection = chooser.showSaveDialog(this);
        if (selection != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File targetFile = ensureCsvExtension(chooser.getSelectedFile());
        if (targetFile.exists()) {
            int overwrite = JOptionPane.showConfirmDialog(
                    this,
                    "File already exists:\n" + targetFile.getAbsolutePath() + "\nDo you want to overwrite it?",
                    "Confirm Overwrite",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );
            if (overwrite != JOptionPane.YES_OPTION) {
                return;
            }
        }

        try {
            int exportedCount = exporter.export(batchNo, targetFile);
            if (exportedCount == 0) {
                JOptionPane.showMessageDialog(
                        this,
                        fileType + " file saved with 0 data rows for batch " + batchNo + ":\n" + targetFile.getAbsolutePath(),
                        "Export Completed (No Records)",
                        JOptionPane.WARNING_MESSAGE
                );
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        fileType + " CSV downloaded successfully for batch " + batchNo
                        + " (" + exportedCount + " record(s) exported).\nSaved to: " + targetFile.getAbsolutePath(),
                        "Download " + fileType + " Success",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Failed to export " + fileType + " CSV for batch " + batchNo + ":\n" + ex.getMessage(),
                    "Export Error (" + fileType + ")",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private File ensureCsvExtension(File file) {
        String name = file.getName();
        if (!name.toLowerCase().endsWith(".csv")) {
            return new File(file.getParentFile(), name + ".csv");
        }
        return file;
    }

    // =========================================================================
    // SAVE & PROCESS UPDATE METHODS
    // =========================================================================
    private void save() {
        if (tableResponses.isEditing()) {
            tableResponses.getCellEditor().stopCellEditing();
        }

        ResponseFileItem selectedBatch = getSelectedValidBatch();
        if (selectedBatch == null) {
            JOptionPane.showMessageDialog(this, "Please select a Batch No first.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (areAllThreeCompleted()) {
            JOptionPane.showMessageDialog(
                    this,
                    "All processes (RES, CHK, PRN) are already complete for batch " + selectedBatch.getBatchNo() + ".",
                    "Already Completed",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        String selectedProcess = null;
        int selectedCount = 0;

        for (int row = 0; row < tableModel.getRowCount(); row++) {
            String processName = String.valueOf(tableModel.getValueAt(row, COL_PROCESS));
            boolean checked = Boolean.TRUE.equals(tableModel.getValueAt(row, COL_ACCESS_GRANTED));
            boolean alreadyCompleted = completedStatus.getOrDefault(processName, false);

            if (checked && !alreadyCompleted) {
                if (!isSelectableProcess(processName)) {
                    JOptionPane.showMessageDialog(
                            this,
                            processName + " is not required here and is not generated automatically in this process.",
                            "Process Not Applicable",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                    return;
                }
                selectedProcess = processName;
                selectedCount++;
            }
        }

        if (selectedCount == 0) {
            JOptionPane.showMessageDialog(this, "Please select one process (RES, CHK, or PRN) to save.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (selectedCount > 1) {
            JOptionPane.showMessageDialog(this, "Only one process can be selected at a time.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!canSelectProcess(selectedProcess)) {
            String requiredPrev = "CHK".equals(selectedProcess) ? "RES" : "CHK";
            JOptionPane.showMessageDialog(
                    this,
                    requiredPrev + " must be completed before running " + selectedProcess + ".",
                    "Order Check Failed",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        switch (selectedProcess) {
            case "RES":
                executeResponseSave(selectedBatch);
                break;
            case "CHK":
                executeCheckResponseSave(selectedBatch);
                break;
            case "PRN":
                executePrintSave(selectedBatch);
                break;
            default:
                JOptionPane.showMessageDialog(
                        this,
                        selectedProcess + " is not required here and is not generated automatically in this process.",
                        "Process Not Applicable",
                        JOptionPane.INFORMATION_MESSAGE
                );
                break;
        }
    }

    private void executeResponseSave(ResponseFileItem batch) {
        try {
            int updatedRows = responseFileService.saveResponseProcess(batch.getId());

            JOptionPane.showMessageDialog(
                    this,
                    "RES process completed for batch " + batch.getBatchNo() + " (" + updatedRows + " record(s) updated).",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            loadBatchProcessStatus(batch.getId());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Error saving RES process: " + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void executeCheckResponseSave(ResponseFileItem batch) {
        try {
            SaveResult result = responseFileService.saveCheckResponseProcess(batch.getId());

            StringBuilder details = new StringBuilder();
            details.append("CHK process completed for batch ").append(batch.getBatchNo()).append("\n")
                    .append("Summary: ").append(result.getProblemType())
                    .append(" (").append(result.getUpdatedRows()).append(" record(s) updated)");

            if (!result.getCodeCounts().isEmpty()) {
                details.append("\nBreakdown: ");
                result.getCodeCounts().forEach((code, count)
                        -> details.append(code).append("=").append(count).append("  "));
            }

            JOptionPane.showMessageDialog(
                    this,
                    details.toString(),
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            loadBatchProcessStatus(batch.getId());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Error saving CHK process: " + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void executePrintSave(ResponseFileItem batch) {
        try {
            int updatedRows = responseFileService.savePrintProcess(batch.getId());

            JOptionPane.showMessageDialog(
                    this,
                    "PRN process completed for batch " + batch.getBatchNo() + " (" + updatedRows + " record(s) updated).",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            loadBatchProcessStatus(batch.getId());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Error saving PRN process: " + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================================================================
    // NAVIGATION, DROPDOWN & FORM HELPERS
    // =========================================================================
    private void navigateBackToDashboard() {
        dispose();
        Dashboard dashboard = new Dashboard();
        dashboard.setExtendedState(JFrame.MAXIMIZED_BOTH);
        dashboard.setVisible(true);
    }

    private void loadBatchIntoDropdown() {
        cmbBatchs.removeAllItems();
        try {
            List<BatchOption> batches = responseFileService.getAvailableBatches();
            for (BatchOption option : batches) {
                cmbBatchs.addItem(new ResponseFileItem(option.getId(), option.getBatchNo()));
            }
        } catch (Exception ex) {
            cmbBatchs.addItem(new ResponseFileItem(-1, "-- Select Batch No --"));
            JOptionPane.showMessageDialog(this, "Error loading batches: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearPermissionsTable() {
        completedStatus.clear();
        lblTableTitle.setText("Module Permissions (Order: RES → CHK → PRN | PRD & STS shown when RES, CHK, PRN are all true)");
        isUpdatingTable = true;
        try {
            tableModel.setRowCount(0);
            for (SystemModule mod : SystemModule.values()) {
                tableModel.addRow(new Object[]{mod.getDisplayName(), false, false});
            }
        } finally {
            isUpdatingTable = false;
        }
    }

    private void clearForm() {
        if (cmbBatchs.getItemCount() > 0) {
            cmbBatchs.setSelectedIndex(0);
        }
        clearPermissionsTable();
    }

}