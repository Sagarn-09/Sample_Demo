package application.master;

import application.common.Common;
import application.db.SqlConnection;
import application.helper.EqualSplitPanel;
import application.helper.GradientPanel;
import application.ui.AppExitHelper;
import application.ui.UIHelper;
import application.ui.UserManualManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class User extends JFrame {

    private JTextField txtEmpCode, txtUsername;
    private JPasswordField txtPassword;
    private JButton btnTogglePassword;
    private JComboBox<String> cmbStatus;
    private JTable table;
    private final DefaultTableModel tableModel;
    private JLabel lblFormTitle;

    // Tracks the ID of the user currently being edited (null if adding new)
    private Integer selectedUserId = null;
    private boolean isPasswordVisible = false;

    public User() {
        setTitle("User Management - " + Common.exeTitle);

        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                AppExitHelper.confirmAndExit(User.this, null);
            }
        });

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setMinimumSize(new Dimension(1000, 650));
        setLocationRelativeTo(null);

        // Main Background Gradient
        JPanel mainBackground = new GradientPanel(new Color(240, 245, 255), new Color(224, 232, 255));
        mainBackground.setLayout(new BorderLayout());
        setContentPane(mainBackground);

        // =========================================================================
        // HEADER
        // =========================================================================
        JPanel headerBar = new JPanel(new BorderLayout());
        headerBar.setOpaque(false);
        headerBar.setBorder(new EmptyBorder(20, 30, 10, 30));

        JLabel titleLabel = new JLabel("User Management");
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
        infoBtn.addActionListener(e -> UserManualManager.showUserManual(this));

        headerRightPanel.add(btnBack);
        headerRightPanel.add(infoBtn);

        headerBar.add(titleLabel, BorderLayout.WEST);
        headerBar.add(headerRightPanel, BorderLayout.EAST);
        mainBackground.add(headerBar, BorderLayout.NORTH);

        // =========================================================================
        // INITIALIZE TABLE MODEL FIRST
        // =========================================================================
        String[] columns = {"ID", "Emp Code", "Username", "Password", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Read-only table grid
            }
        };

        table = new JTable(tableModel);
        table.setRowHeight(30);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.getTableHeader().setBackground(new Color(235, 240, 250));

        // Hide the ID column visually from the user grid
        table.getColumnModel().getColumn(0).setMinWidth(0);
        table.getColumnModel().getColumn(0).setMaxWidth(0);
        table.getColumnModel().getColumn(0).setWidth(0);

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && table.getSelectedRow() != -1) {
                    loadSelectedRowIntoForm();
                }
            }
        });

        // =========================================================================
        // CENTER CONTENT (Strict Pixel-Guaranteed 50/50 Equal Split Blocks)
        // =========================================================================
        JPanel leftCard = createLeftCard();
        JPanel rightCard = createRightCard();

        EqualSplitPanel centerContainer = new EqualSplitPanel(leftCard, rightCard, 20);
        centerContainer.setBorder(new EmptyBorder(10, 30, 30, 30));

        mainBackground.add(centerContainer, BorderLayout.CENTER);

        // Load data from SQL database
        loadUserData();

        setVisible(true);
    }

    private JPanel createLeftCard() {
        JPanel leftCard = new JPanel(new BorderLayout(0, 15));
        leftCard.setBackground(Color.WHITE);
        leftCard.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 220, 230), 1, true),
                new EmptyBorder(20, 20, 20, 20)
        ));

        lblFormTitle = new JLabel("Add / Edit User");
        lblFormTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblFormTitle.setForeground(new Color(40, 40, 40));
        leftCard.add(lblFormTitle, BorderLayout.NORTH);

        JPanel configPanel = new JPanel(new GridBagLayout());
        configPanel.setBackground(Color.WHITE);

        GridBagConstraints gbcForm = new GridBagConstraints();
        gbcForm.gridx = 0;
        gbcForm.gridy = 0;
        gbcForm.fill = GridBagConstraints.HORIZONTAL;
        gbcForm.weightx = 1.0;
        gbcForm.insets = new Insets(0, 0, 5, 0);

        configPanel.add(UIHelper.createInputLabel("Employee Code*"), gbcForm);
        gbcForm.gridy++;
        gbcForm.insets = new Insets(0, 0, 15, 0);
        txtEmpCode = new JTextField(15);
        UIHelper.styleTextField(txtEmpCode);
        configPanel.add(txtEmpCode, gbcForm);

        gbcForm.gridy++;
        gbcForm.insets = new Insets(0, 0, 5, 0);
        configPanel.add(UIHelper.createInputLabel("Username*"), gbcForm);
        gbcForm.gridy++;
        gbcForm.insets = new Insets(0, 0, 15, 0);
        txtUsername = new JTextField(15);
        UIHelper.styleTextField(txtUsername);
        configPanel.add(txtUsername, gbcForm);

        gbcForm.gridy++;
        gbcForm.insets = new Insets(0, 0, 5, 0);
        configPanel.add(UIHelper.createInputLabel("Password*"), gbcForm);
        gbcForm.gridy++;
        gbcForm.insets = new Insets(0, 0, 15, 0);

        JPanel passwordWrapper = new JPanel(new BorderLayout(5, 0));
        passwordWrapper.setOpaque(false);

        txtPassword = new JPasswordField(12);
        UIHelper.styleTextField(txtPassword);

        btnTogglePassword = new JButton("👁");
        btnTogglePassword.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btnTogglePassword.setFocusPainted(false);
        btnTogglePassword.setBackground(new Color(240, 240, 245));
        btnTogglePassword.setBorder(new LineBorder(new Color(200, 200, 210), 1, true));
        btnTogglePassword.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnTogglePassword.setPreferredSize(new Dimension(40, 0));
        btnTogglePassword.addActionListener(e -> togglePasswordVisibility());

        passwordWrapper.add(txtPassword, BorderLayout.CENTER);
        passwordWrapper.add(btnTogglePassword, BorderLayout.EAST);
        configPanel.add(passwordWrapper, gbcForm);

        gbcForm.gridy++;
        gbcForm.insets = new Insets(0, 0, 5, 0);
        configPanel.add(UIHelper.createInputLabel("Status"), gbcForm);
        gbcForm.gridy++;
        gbcForm.insets = new Insets(0, 0, 15, 0);
        cmbStatus = new JComboBox<>(new String[]{"Active", "Disabled"});
        cmbStatus.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        cmbStatus.setBackground(Color.WHITE);
        configPanel.add(cmbStatus, gbcForm);

        // Vertical Glue
        gbcForm.gridy++;
        gbcForm.weighty = 1.0;
        gbcForm.fill = GridBagConstraints.BOTH;
        configPanel.add(Box.createVerticalGlue(), gbcForm);

        leftCard.add(configPanel, BorderLayout.CENTER);

        // Action Buttons inside form south
        JPanel btnPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        btnPanel.setOpaque(false);

        JButton btnSave = new JButton("Save User");
        UIHelper.styleButton(btnSave, new Color(13, 110, 253));
        btnSave.addActionListener(e -> saveUser());

        JButton btnClear = new JButton("Clear / New");
        UIHelper.styleButton(btnClear, new Color(108, 117, 125));
        btnClear.addActionListener(e -> clearForm());

        btnPanel.add(btnSave);
        btnPanel.add(btnClear);
        leftCard.add(btnPanel, BorderLayout.SOUTH);

        return leftCard;
    }

    private JPanel createRightCard() {
        JPanel rightCard = new JPanel(new BorderLayout(0, 10));
        rightCard.setBackground(Color.WHITE);
        rightCard.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 220, 230), 1, true),
                new EmptyBorder(20, 20, 20, 20)
        ));

        JLabel lblListTitle = new JLabel("Assigned Records History (Double-click any row to edit)");
        lblListTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblListTitle.setForeground(new Color(40, 40, 40));
        rightCard.add(lblListTitle, BorderLayout.NORTH);

        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBorder(new LineBorder(new Color(230, 230, 230), 1));
        rightCard.add(tableScroll, BorderLayout.CENTER);

        return rightCard;
    }

    private void togglePasswordVisibility() {
        if (isPasswordVisible) {
            txtPassword.setEchoChar('•');
            btnTogglePassword.setText("👁");
            isPasswordVisible = false;
        } else {
            txtPassword.setEchoChar((char) 0);
            btnTogglePassword.setText("👁‍🗨");
            isPasswordVisible = true;
        }
    }

    private void loadUserData() {
        tableModel.setRowCount(0);
        String query = "SELECT id, emp_code, username, password, status FROM [user]";
        try (Connection conn = SqlConnection.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                String id = rs.getString("id");
                String empCode = rs.getString("emp_code");
                String username = rs.getString("username");
                boolean statusBit = rs.getBoolean("status");
                String statusText = statusBit ? "Active" : "Disabled";

                tableModel.addRow(new Object[]{id, empCode, username, "**********", statusText});
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading users: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadSelectedRowIntoForm() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            selectedUserId = Integer.parseInt(tableModel.getValueAt(selectedRow, 0).toString());
            lblFormTitle.setText("Edit User (ID: " + selectedUserId + ")");
            txtEmpCode.setText(tableModel.getValueAt(selectedRow, 1).toString());
            txtUsername.setText(tableModel.getValueAt(selectedRow, 2).toString());
            cmbStatus.setSelectedItem(tableModel.getValueAt(selectedRow, 4).toString());

            String query = "SELECT password FROM [user] WHERE id = ?";
            try (Connection conn = SqlConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
                ps.setInt(1, selectedUserId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        txtPassword.setText(rs.getString("password"));
                    }
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error loading password for editing: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void clearForm() {
        selectedUserId = null;
        lblFormTitle.setText("Add / Edit User");
        txtEmpCode.setText("");
        txtUsername.setText("");
        txtPassword.setText("");
        cmbStatus.setSelectedIndex(0);
        table.clearSelection();
        if (isPasswordVisible) {
            togglePasswordVisibility();
        }
        txtEmpCode.requestFocusInWindow();
    }

    private void saveUser() {
        String empCode = txtEmpCode.getText().trim();
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();
        boolean status = cmbStatus.getSelectedItem().toString().equals("Active");

        if (empCode.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Employee Code cannot be empty.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            txtEmpCode.requestFocusInWindow();
            return;
        }

        if (username.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username cannot be empty.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            txtUsername.requestFocusInWindow();
            return;
        }

        if (password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Password cannot be empty.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            txtPassword.requestFocusInWindow();
            return;
        }

        try (Connection conn = SqlConnection.getConnection()) {
            if (selectedUserId == null) {
                String query = "INSERT INTO [user] (emp_code, username, password, status) VALUES (?, ?, ?, ?)";
                try (PreparedStatement ps = conn.prepareStatement(query)) {
                    ps.setString(1, empCode);
                    ps.setString(2, username);
                    ps.setString(3, password);
                    ps.setBoolean(4, status);
                    ps.executeUpdate();
                }
                JOptionPane.showMessageDialog(this, "User added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                String query = "UPDATE [user] SET emp_code = ?, username = ?, password = ?, status = ? WHERE id = ?";
                try (PreparedStatement ps = conn.prepareStatement(query)) {
                    ps.setString(1, empCode);
                    ps.setString(2, username);
                    ps.setString(3, password);
                    ps.setBoolean(4, status);
                    ps.setInt(5, selectedUserId);
                    ps.executeUpdate();
                }
                JOptionPane.showMessageDialog(this, "User updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            }

            clearForm();
            loadUserData();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error saving user: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
