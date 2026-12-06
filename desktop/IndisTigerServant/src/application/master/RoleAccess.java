package application.master;

import application.common.Common;
import application.db.SqlConnection;
import application.helper.GradientPanel;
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
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class RoleAccess extends JFrame {

    // Modules Enum / List
// Comprehensive Modules Enum matching Dashboard features
    public enum SystemModule {
        // Block 1: System & User Management
        USER_MASTER("USER_MASTER"),
        ROLE_ACCESS("ROLE_ACCESS"),
        LIVE_PROCESS_DASHBOARD("LIVE_PROCESS_DASHBOARD"),
        // Block 2: Database & Allocation Setup
        MASTER_DB_UPLOAD("MASTER_DB_UPLOAD"),
        RESPONSE_FILE("RESPONSE_FILE"),
        SHEET_25UPS_FILE("SHEET_25UPS_FILE"),
        WELCOME_LETTER("WELCOME_LETTER"),
        
        // Block 3: QC Inlay Testing & Labeling
        INLAY_TESTING_2UPS("INLAY_TESTING_2UPS"),
        // Block 6: Production Stock, Store, Dispatch & Lot Reports
        PRODUCTION_STOCK_REPORT("PRODUCTION_STOCK_REPORT");

        private final String displayName;

        SystemModule(String displayName) {
            this.displayName = displayName;
        }

        public String getDisplayName() {
            return displayName;
        }
    }

    private JComboBox<UserItem> cmbUsers;
    private final JTable tableRolePermissions;
    private final DefaultTableModel tableModel;

    public RoleAccess() {
        setTitle("Role Access Master - " + Common.exeTitle);

        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                AppExitHelper.confirmAndExit(RoleAccess.this, null);
            }
        });

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setMinimumSize(new Dimension(1000, 700));
        setLocationRelativeTo(null);

        // Main Background Gradient
        JPanel mainBackground = new GradientPanel(new Color(240, 245, 255), new Color(224, 232, 255));
        mainBackground.setLayout(new BorderLayout());
        setContentPane(mainBackground);

        // =========================================================================
        // HEADER BAR
        // =========================================================================
        JPanel headerBar = new JPanel(new BorderLayout());
        headerBar.setOpaque(false);
        headerBar.setBorder(new EmptyBorder(15, 25, 10, 25));

        JLabel titleLabel = new JLabel("Role Access & Permission Mapping");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(new Color(13, 110, 253));

        JPanel headerRightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        headerRightPanel.setOpaque(false);

        JButton btnBack = new JButton("← Back to Dashboard");
        UIHelper.styleButton(btnBack, new Color(108, 117, 125));
        btnBack.addActionListener(e -> {
            dispose();
            Dashboard dashboard = new Dashboard();
            dashboard.setExtendedState(JFrame.MAXIMIZED_BOTH);
            dashboard.setVisible(true);
        });

        JButton infoBtn = new JButton("?");
        UIHelper.styleInfoButton(infoBtn);
        infoBtn.setToolTipText("User Manual & Help");
        infoBtn.addActionListener(e -> UserManualManager.showRoleAccessManual(this));

        headerRightPanel.add(btnBack);
        headerRightPanel.add(infoBtn);

        headerBar.add(titleLabel, BorderLayout.WEST);
        headerBar.add(headerRightPanel, BorderLayout.EAST);
        mainBackground.add(headerBar, BorderLayout.NORTH);

        // =========================================================================
        // CENTER CONTAINER
        // =========================================================================
        JPanel centerContainer = new JPanel(new BorderLayout(0, 15));
        centerContainer.setOpaque(false);
        centerContainer.setBorder(new EmptyBorder(5, 25, 25, 25));

        // --- TOP SELECTION PANEL (User Selector) ---
        JPanel topSelectPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        topSelectPanel.setBackground(Color.WHITE);
        topSelectPanel.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 220, 230), 1, true),
                new EmptyBorder(10, 15, 10, 15)
        ));

        JLabel lblSelectUser = new JLabel("Select Employee / User:");
        lblSelectUser.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblSelectUser.setForeground(new Color(70, 70, 70));

        cmbUsers = new JComboBox<>();
        cmbUsers.setPreferredSize(new Dimension(300, 32));
        cmbUsers.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cmbUsers.setBackground(Color.WHITE);
        cmbUsers.addActionListener(e -> {
            UserItem selectedUser = (UserItem) cmbUsers.getSelectedItem();
            if (selectedUser != null && selectedUser.getId() != -1) {
                loadUserPermissions(selectedUser.getId());
            } else {
                clearPermissionsTable();
            }
        });

        topSelectPanel.add(lblSelectUser);
        topSelectPanel.add(cmbUsers);
        centerContainer.add(topSelectPanel, BorderLayout.NORTH);

        // --- CENTER TABLE PANEL (Modules & Checkbox Permissions) ---
        JPanel tablePanel = new JPanel(new BorderLayout(0, 10));
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 220, 230), 1, true),
                new EmptyBorder(15, 15, 15, 15)
        ));

        JLabel lblTableTitle = new JLabel("Module Permissions");
        lblTableTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblTableTitle.setForeground(new Color(40, 40, 40));
        tablePanel.add(lblTableTitle, BorderLayout.NORTH);

        String[] columns = {"Module Name", "Access Granted"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 1) {
                    return Boolean.class; // Renders checkboxes in column 1
                }
                return String.class;
            }

            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 1; // Only checkbox column is editable
            }
        };

        tableRolePermissions = new JTable(tableModel);
        tableRolePermissions.setRowHeight(35);
        tableRolePermissions.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tableRolePermissions.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));

        JScrollPane scrollPane = new JScrollPane(tableRolePermissions);
        scrollPane.setBorder(null);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        // --- BOTTOM ACTION PANEL (Centered Save & Clear Buttons) ---
        JPanel bottomActionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        bottomActionPanel.setOpaque(false);

        JButton btnSaveRoles = new JButton("Save Role Access");
        UIHelper.styleButton(btnSaveRoles, new Color(13, 110, 253));
        btnSaveRoles.addActionListener(e -> saveRoleAccess());

        JButton btnClearRoles = new JButton("Clear");
        UIHelper.styleButton(btnClearRoles, new Color(108, 117, 125));
        btnClearRoles.addActionListener(e -> clearForm());

        bottomActionPanel.add(btnSaveRoles);
        bottomActionPanel.add(btnClearRoles);

        tablePanel.add(bottomActionPanel, BorderLayout.SOUTH);
        centerContainer.add(tablePanel, BorderLayout.CENTER);

        mainBackground.add(centerContainer, BorderLayout.CENTER);

        // Initialize Data
        loadUsersIntoDropdown();

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setVisible(true);
    }

    /**
     * Loads users from database into the top combo box in format: emp_code -
     * username
     */
    private void loadUsersIntoDropdown() {
        cmbUsers.removeAllItems();
        cmbUsers.addItem(new UserItem(-1, "-- Select Employee / User --"));

        String query = "SELECT id, emp_code, username FROM [user] ORDER BY emp_code";
        try (Connection conn = SqlConnection.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String empCode = rs.getString("emp_code");
                String username = rs.getString("username");
                String display = empCode + " - " + username;
                cmbUsers.addItem(new UserItem(id, display));
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading users: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Clears and resets the permissions table with default unchecked modules.
     */
    private void clearPermissionsTable() {
        tableModel.setRowCount(0);
        for (SystemModule mod : SystemModule.values()) {
            tableModel.addRow(new Object[]{mod.getDisplayName(), false});
        }
    }

    /**
     * Resets the form by selecting the default prompt in the dropdown and
     * clearing table checks.
     */
    private void clearForm() {
        if (cmbUsers.getItemCount() > 0) {
            cmbUsers.setSelectedIndex(0);
        }
        clearPermissionsTable();
    }

    /**
     * Loads permissions for the selected user from the database.
     */
    private void loadUserPermissions(int userId) {
        tableModel.setRowCount(0);

        // Pre-populate with all modules set to false initially
        java.util.Map<String, Boolean> permissionsMap = new java.util.HashMap<>();
        for (SystemModule mod : SystemModule.values()) {
            permissionsMap.put(mod.getDisplayName(), false);
        }

        // Fetch existing permissions from database table [role_access]
        String query = "SELECT role_name, permission FROM role_access WHERE user_id = ?";
        try (Connection conn = SqlConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String roleName = rs.getString("role_name");
                    boolean permission = rs.getBoolean("permission");
                    permissionsMap.put(roleName, permission);
                }
            }
        } catch (Exception ex) {
            // If table doesn't exist yet or query fails, defaults remain false
        }

        // Populate table model
        for (SystemModule mod : SystemModule.values()) {
            tableModel.addRow(new Object[]{
                mod.getDisplayName(),
                permissionsMap.getOrDefault(mod.getDisplayName(), false)
            });
        }
    }

    /**
     * Saves or updates role permissions for the selected user into the
     * [role_access] table.
     */
    private void saveRoleAccess() {
        UserItem selectedUser = (UserItem) cmbUsers.getSelectedItem();
        if (selectedUser == null || selectedUser.getId() == -1) {
            JOptionPane.showMessageDialog(this, "Please select a valid user first.", "Validation Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int userId = selectedUser.getId();

        try (Connection conn = SqlConnection.getConnection()) {
            // Upsert / Delete & Insert strategy for role permissions
            String deleteQuery = "DELETE FROM role_access WHERE user_id = ?";
            try (PreparedStatement psDel = conn.prepareStatement(deleteQuery)) {
                psDel.setInt(1, userId);
                psDel.executeUpdate();
            }

            String insertQuery = "INSERT INTO role_access (user_id, role_name, permission) VALUES (?, ?, ?)";
            try (PreparedStatement psIns = conn.prepareStatement(insertQuery)) {
                for (int i = 0; i < tableModel.getRowCount(); i++) {
                    String roleName = tableModel.getValueAt(i, 0).toString();
                    Boolean hasPermission = (Boolean) tableModel.getValueAt(i, 1);

                    psIns.setInt(1, userId);
                    psIns.setString(2, roleName);
                    psIns.setBoolean(3, hasPermission != null && hasPermission);
                    psIns.addBatch();
                }
                psIns.executeBatch();
            }

            JOptionPane.showMessageDialog(this, "Role access permissions updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error saving role access: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Helper class for JComboBox items
    private static class UserItem {

        private final int id;
        private final String displayText;

        public UserItem(int id, String displayText) {
            this.id = id;
            this.displayText = displayText;
        }

        public int getId() {
            return id;
        }

        @Override
        public String toString() {
            return displayText;
        }
    }
}
