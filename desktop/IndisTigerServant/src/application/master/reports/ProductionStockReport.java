package application.master.reports;

import application.common.AppLog;
import application.common.Common;
import application.helper.GradientPanel;
import application.services.ReportService;
import application.services.ReportService.StockRecordDTO;
import application.ui.AppExitHelper;
import application.ui.CalendarFrame;
import application.ui.UIHelper;
import application.ui.UserManualManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.FileOutputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

public class ProductionStockReport extends JFrame {

    private final ReportService reportTrackingService = new ReportService();

    private final JTable stockTable;
    private final DefaultTableModel stockTableModel;
    private JButton btnPrevPage, btnNextPage;
    private JLabel lblPageInfo;
    
    private JTextField txtFromDate, txtToDate;
    private JButton btnLoadReport, btnExport, btnClear;

    private int currentPage = 1;
    private final int pageSize = 15;
    private int totalPages = 1;
    
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");

    public ProductionStockReport() {
        setTitle("Final Stock Available in Production - " + Common.exeTitle);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                AppExitHelper.confirmAndExit(ProductionStockReport.this, null);
            }
        });

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setMinimumSize(new Dimension(1000, 650));
        setLocationRelativeTo(null);

        JPanel mainBackground = new GradientPanel(new Color(240, 245, 255), new Color(224, 232, 255));
        mainBackground.setLayout(new BorderLayout());
        setContentPane(mainBackground);

        // Header
        JPanel headerBar = new JPanel(new BorderLayout());
        headerBar.setOpaque(false);
        headerBar.setBorder(new EmptyBorder(20, 30, 10, 30));

        JLabel titleLabel = new JLabel("Final Stock Available in Production");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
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
        infoBtn.addActionListener(e -> UserManualManager.showProductionStockReportManual(this));

        headerRightPanel.add(btnBack);
        headerRightPanel.add(infoBtn);

        headerBar.add(titleLabel, BorderLayout.WEST);
        headerBar.add(headerRightPanel, BorderLayout.EAST);
        mainBackground.add(headerBar, BorderLayout.NORTH);
        
        // ================= CENTER CONTENT =================
        JPanel centerContainer = new JPanel(new BorderLayout(0, 15));
        centerContainer.setOpaque(false);
        centerContainer.setBorder(new EmptyBorder(10, 30, 30, 30));

        // --- Control Toolbar / Filter Panel ---
        JPanel controlToolbar = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        controlToolbar.setBackground(Color.WHITE);
        controlToolbar.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 220, 230), 1, true),
                new EmptyBorder(12, 20, 12, 20)
        ));

        // From Date Field with Calendar Picker Button
        controlToolbar.add(new JLabel("From Date:"));
        txtFromDate = new JTextField(10);
        txtFromDate.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtFromDate.setPreferredSize(new Dimension(100, 34));
        txtFromDate.setText(DATE_FORMAT.format(new Date()));
        
        JButton btnPickFrom = new JButton("📅");
        btnPickFrom.setPreferredSize(new Dimension(40, 34));
        btnPickFrom.setMargin(new Insets(0, 0, 0, 0));
        btnPickFrom.setToolTipText("Select From Date");
        btnPickFrom.addActionListener(e -> CalendarFrame.openCalendarDialog(btnPickFrom, txtFromDate));
        controlToolbar.add(txtFromDate);
        controlToolbar.add(btnPickFrom);

        // To Date Field with Calendar Picker Button
        controlToolbar.add(new JLabel("To Date:"));
        txtToDate = new JTextField(10);
        txtToDate.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtToDate.setPreferredSize(new Dimension(100, 34));
        txtToDate.setText(DATE_FORMAT.format(new Date()));
        
        JButton btnPickTo = new JButton("📅");
        btnPickTo.setPreferredSize(new Dimension(40, 34));
        btnPickTo.setMargin(new Insets(0, 0, 0, 0));
        btnPickTo.setToolTipText("Select To Date");
        btnPickTo.addActionListener(e -> CalendarFrame.openCalendarDialog(btnPickTo, txtToDate));
        controlToolbar.add(txtToDate);
        controlToolbar.add(btnPickTo);

        btnLoadReport = new JButton("Load Verified Report");
        UIHelper.styleButton(btnLoadReport, new Color(13, 110, 253));
        btnLoadReport.addActionListener(e -> {
            currentPage = 1;
            loadPaginatedData();
        });
        controlToolbar.add(btnLoadReport);

        btnExport = new JButton("Export Verified to Excel");
        UIHelper.styleButton(btnExport, new Color(40, 167, 69));
        btnExport.addActionListener(e -> exportToExcel());
        controlToolbar.add(btnExport);

        btnClear = new JButton("Clear");
        UIHelper.styleButton(btnClear, new Color(108, 117, 125));
        btnClear.addActionListener(e -> clearReportFields());
        controlToolbar.add(btnClear);

        centerContainer.add(controlToolbar, BorderLayout.NORTH);

        // Table Model Setup matching columns
        String[] tableColumns = {"ID", "Label No", "status", "Created By", "Created At"};
        stockTableModel = new DefaultTableModel(tableColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        stockTable = new JTable(stockTableModel);
        stockTable.setRowHeight(30);
        stockTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        stockTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        stockTable.getTableHeader().setBackground(new Color(235, 240, 250));
        stockTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        stockTable.getColumnModel().getColumn(0).setPreferredWidth(60);
        stockTable.getColumnModel().getColumn(1).setPreferredWidth(150);

        JPanel centerCard = createTableCard();
        centerCard.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 220, 230), 1, true),
                new EmptyBorder(20, 20, 20, 20)
        ));

        centerContainer.add(centerCard, BorderLayout.CENTER);
        mainBackground.add(centerContainer, BorderLayout.CENTER);

        loadPaginatedData();
        setVisible(true);
    }

    private JPanel createTableCard() {
        JPanel tableCard = new JPanel(new BorderLayout(0, 15));
        tableCard.setBackground(Color.WHITE);

        JLabel lblListTitle = new JLabel("Production Stock Inventory Items (Status: PRODUCTION)");
        lblListTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblListTitle.setForeground(new Color(40, 40, 40));
        tableCard.add(lblListTitle, BorderLayout.NORTH);

        JScrollPane tableScroll = new JScrollPane(stockTable);
        tableScroll.setBorder(new LineBorder(new Color(230, 230, 230), 1));
        tableCard.add(tableScroll, BorderLayout.CENTER);

        JPanel paginationPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        paginationPanel.setOpaque(false);

        btnPrevPage = new JButton("Previous");
        UIHelper.styleButton(btnPrevPage, new Color(108, 117, 125));
        btnPrevPage.addActionListener(e -> {
            if (currentPage > 1) {
                currentPage--;
                loadPaginatedData();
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
                loadPaginatedData();
            }
        });

        paginationPanel.add(btnPrevPage);
        paginationPanel.add(lblPageInfo);
        paginationPanel.add(btnNextPage);

        tableCard.add(paginationPanel, BorderLayout.SOUTH);

        return tableCard;
    }

    private void loadPaginatedData() {
        String fromDateStr = txtFromDate.getText().trim();
        String toDateStr = txtToDate.getText().trim();

        if (fromDateStr.isEmpty() || toDateStr.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Both 'From Date' and 'To Date' are compulsory fields!",
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            DATE_FORMAT.setLenient(false);
            Date parsedFromDate = DATE_FORMAT.parse(fromDateStr);
            Date parsedToDate = DATE_FORMAT.parse(toDateStr);

            if (parsedFromDate.after(parsedToDate)) {
                JOptionPane.showMessageDialog(this,
                        "'From Date' cannot be after 'To Date'.",
                        "Invalid Range", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int totalRecords = reportTrackingService.getTotalProductionStockCount(fromDateStr, toDateStr);
            totalPages = (int) Math.ceil((double) totalRecords / pageSize);
            if (totalPages == 0) {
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

            stockTableModel.setRowCount(0);
            int offset = (currentPage - 1) * pageSize;

            List<StockRecordDTO> availableList = reportTrackingService.getProductionStockList(fromDateStr, toDateStr, offset, pageSize);

            for (StockRecordDTO dto : availableList) {
                stockTableModel.addRow(new Object[]{
                    dto.id,
                    dto.labelNo,
                    dto.statusCode,
                    dto.createdBy,
                    dto.createdAt
                });
            }
            
        } catch (ParseException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid dates in 'yyyy-MM-dd' format.", "Invalid Date Format", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            e.printStackTrace();
            AppLog.logError("Report Load Table Data by Date", e);
            JOptionPane.showMessageDialog(this, "Error loading report data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void clearReportFields() {
        String today = DATE_FORMAT.format(new Date());
        txtFromDate.setText(today);
        txtToDate.setText(today);
        stockTableModel.setRowCount(0);
        currentPage = 1;
        lblPageInfo.setText("Page 1 of 1 (Total Records: 0)");
        btnPrevPage.setEnabled(false);
        btnNextPage.setEnabled(false);
        txtFromDate.requestFocusInWindow();
    }
      
    private void exportToExcel() {
        String fromDateStr = txtFromDate.getText().trim();
        String toDateStr = txtToDate.getText().trim();

        if (fromDateStr.isEmpty() || toDateStr.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please specify 'From Date' and 'To Date' before exporting.",
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            DATE_FORMAT.setLenient(false);
            Date parsedFromDate = DATE_FORMAT.parse(fromDateStr);
            Date parsedToDate = DATE_FORMAT.parse(toDateStr);

            if (parsedFromDate.after(parsedToDate)) {
                JOptionPane.showMessageDialog(this, "'From Date' cannot be after 'To Date'.", "Invalid Range", JOptionPane.ERROR_MESSAGE);
                return;
            }

            JFileChooser fc = new JFileChooser();
            fc.setDialogTitle("Save Verified Date Range Excel File");

            String defaultFileName = "Production_Stock_Report_" + fromDateStr + "_to_" + toDateStr + "_"
                    + new SimpleDateFormat("yyyyMMdd_HHmm").format(new Date()) + ".xls";
            fc.setSelectedFile(new File(defaultFileName));

            if (fc.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
                return;
            }

            File file = fc.getSelectedFile();
            if (!file.getName().toLowerCase().endsWith(".xls")) {
                file = new File(file.getAbsolutePath() + ".xls");
            }

            int totalRecords = reportTrackingService.getTotalProductionStockCount(fromDateStr, toDateStr);
            List<StockRecordDTO> allRecords = reportTrackingService.getProductionStockList(fromDateStr, toDateStr, 0, Math.max(1, totalRecords));

            if (allRecords.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No successfully verified records found between " + fromDateStr + " and " + toDateStr + " for export.", "Empty Export", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            try (HSSFWorkbook wb = new HSSFWorkbook()) {
                HSSFSheet sheet = wb.createSheet("Verified Dates Report");

                String[] columns = {"ID", "Label No", "status", "Created By", "Created At"};
                HSSFRow header = sheet.createRow(0);
                for (int i = 0; i < columns.length; i++) {
                    header.createCell(i).setCellValue(columns[i]);
                }

                int rowIndex = 1;
                for (StockRecordDTO dto : allRecords) {
                    HSSFRow row = sheet.createRow(rowIndex++);
                    row.createCell(0).setCellValue(dto.id);
                    row.createCell(1).setCellValue(dto.labelNo != null ? dto.labelNo : "");
                    row.createCell(2).setCellValue(dto.statusCode != null ? dto.statusCode : "");
                    row.createCell(3).setCellValue(dto.createdBy != null ? dto.createdBy : "");
                    row.createCell(4).setCellValue(dto.createdAt != null ? dto.createdAt.toString() : "");
                }

                for (int i = 0; i < columns.length; i++) {
                    sheet.autoSizeColumn(i);
                }

                try (FileOutputStream fos = new FileOutputStream(file)) {
                    wb.write(fos);
                }

                JOptionPane.showMessageDialog(this,
                        "Verified Excel Exported Successfully!\nSaved at: " + file.getAbsolutePath() + "\nTotal Verified Records Exported: " + allRecords.size());
            }

        } catch (ParseException e) {
            JOptionPane.showMessageDialog(this, "Please verify dates are in 'yyyy-MM-dd' format before exporting.", "Invalid Date Format", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            ex.printStackTrace();
            AppLog.logError("Report Export to Excel by Date", ex);
            JOptionPane.showMessageDialog(this, "Export Failed: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}