package application.master;

import application.common.Common;
import application.helper.GradientPanel;
import application.services.LoginService;
import application.ui.AppExitHelper;
import application.ui.UIHelper;
import application.ui.UserManualManager;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.*;
import java.net.URL;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;

public class Dashboard extends JFrame {

    private static final Map<String, ImageIcon> ICON_CACHE = new ConcurrentHashMap<>();

    public Dashboard() {
        setTitle("DASHBOARD - " + Common.exeTitle);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                AppExitHelper.confirmAndExit(Dashboard.this, null);
            }
        });

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setMinimumSize(new Dimension(950, 650));
        setLocationRelativeTo(null);

        GradientPanel mainBackground = new GradientPanel(new Color(240, 245, 255), new Color(224, 232, 255));
        mainBackground.setLayout(new BorderLayout());
        setContentPane(mainBackground);

        // =========================================================================
        // HEADER (Top Bar)
        // =========================================================================
        JPanel headerBar = new JPanel(new BorderLayout());
        headerBar.setOpaque(false);
        headerBar.setBorder(new EmptyBorder(15, 30, 10, 30));

        JLabel mainPageTitle = new JLabel("DASHBOARD");
        mainPageTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        mainPageTitle.setForeground(new Color(13, 110, 253));

        JPanel headerRightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        headerRightPanel.setOpaque(false);

        JButton btnLogout = new JButton("Logout ->");
        UIHelper.styleButton(btnLogout, new Color(108, 117, 125));
        btnLogout.setFont(btnLogout.getFont().deriveFont(Font.BOLD, 12f));

        btnLogout.addActionListener(e -> {
            btnLogout.setEnabled(false);
            if (Common.userId != null) {
                new LoginService().recordLogout(Common.userId, Common.loginHistoryId);
            }

            // Clear session state so exit or next login starts clean
            Common.userId = null;
            Common.loginHistoryId = null;
            Common.userPermissions.clear();

            // Close current frame (e.g., Dashboard) and open Login
            SwingUtilities.getWindowAncestor(btnLogout).dispose();
            new Login();
        });

        JButton infoBtn = new JButton("?");
        UIHelper.styleInfoButton(infoBtn);
        infoBtn.setToolTipText("User Manual & Help");
        infoBtn.addActionListener(e -> UserManualManager.showDashboardManual(this));
        headerRightPanel.add(infoBtn);
        headerRightPanel.add(btnLogout);

        headerBar.add(mainPageTitle, BorderLayout.WEST);
        headerBar.add(headerRightPanel, BorderLayout.EAST);
        mainBackground.add(headerBar, BorderLayout.NORTH);

        // =========================================================================
        // CENTER STAGE: Structured Category Blocks Grid
        // =========================================================================
        JPanel masterGridPanel = new JPanel(new GridBagLayout());
        masterGridPanel.setOpaque(false);
        GridBagConstraints gbcMaster = new GridBagConstraints();
        gbcMaster.fill = GridBagConstraints.BOTH;
        gbcMaster.weightx = 0.5;
        gbcMaster.weighty = 0.5;
        gbcMaster.insets = new Insets(10, 10, 10, 10);

//        block1.add(createCard("Role Access", "role.png", () -> navigateTo(this, RoleAccess::new)));
        // Block 1: System & User Management
        JPanel block1 = createCategoryBlock("1) System & Stock Management");
        addCardIfPermitted(block1, "USER_MASTER", "User Master", "user.png",
                () -> navigateTo(this, User::new));
        addCardIfPermitted(block1, "ROLE_ACCESS", "Role Access", "role.png",
                () -> navigateTo(this, RoleAccess::new));
//        addCardIfPermitted(block1, "LIVE_PROCESS_DASHBOARD", "Live Process Dashboard", "dashboard.png",
//                () -> navigateTo(this, application.master.LiveProcessDashboardView::new));

        // Block 2: Database & Allocation Setup
        JPanel block2 = createCategoryBlock("2) Database & Allocation Setup");
        addCardIfPermitted(block2, "MASTER_DB_UPLOAD", "Master DB Upload", "master_db.png",
                () -> navigateTo(this, application.master.storeandallocation.MasterDatabaseUploadView::new));
        addCardIfPermitted(block2, "RESPONSE_FILE", "Response File", "reel_dashboard.png",
                () -> navigateTo(this, application.master.storeandallocation.ResponseFileView::new));
        
        addCardIfPermitted(block2, "SHEET_25UPS_FILE", "25-Ups Card Sheet", "25_ups.png",
                () -> navigateTo(this, application.master.storeandallocation.Sheet25UpsView::new));
        addCardIfPermitted(block2, "WELCOME_LETTER", "Welcome Letter", "picture_as_pdf.png",
                () -> navigateTo(this, application.master.storeandallocation.WelcomeLetterView::new));


        // Block 3: QC Inlay Testing & Labeling / Printing
        JPanel block3 = createCategoryBlock("3) QC Inlay Testing, Final Verification & Labeling");
        addCardIfPermitted(block3, "INLAY_TESTING_2UPS", "2ups QC Final Testing", "ups_.png",
                () -> navigateTo(this, application.master.inlaytesting.InlayTesting_2Ups::new));

        // Block 6: Production Stock, Store, Dispatch & Lot Reports
        JPanel block6 = createCategoryBlock("4) Inventory, Dispatch & Lot Tracking Reports");
        addCardIfPermitted(block6, "PRODUCTION_STOCK_REPORT", "Production Stock Report", "report_production.png",
                () -> navigateTo(this, application.master.reports.ProductionStockReport::new));

        // =========================================================================
        // DYNAMIC PLACEMENT: Only add blocks that contain permitted cards
        // =========================================================================
        JPanel[] allBlocks = {block2, block3, block6, block1};
        int gridX = 0;
        int gridY = 0;

        for (JPanel block : allBlocks) {
            // Check if the block actually has cards added inside it
            if (block.getComponentCount() > 0) {
                gbcMaster.gridx = gridX;
                gbcMaster.gridy = gridY;
                masterGridPanel.add(block, gbcMaster);

                // Move to the next column (2 columns per row layout)
                gridX++;
                if (gridX > 1) {
                    gridX = 0;
                    gridY++;
                }
            }
        }

        // Wrapper container with inner padding and white card foundation
        JPanel outerDashboardBox = new JPanel(new BorderLayout());
        outerDashboardBox.setBackground(Color.WHITE);
        outerDashboardBox.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 220, 230), 1, true),
                new EmptyBorder(15, 15, 15, 15)
        ));
        outerDashboardBox.add(masterGridPanel, BorderLayout.CENTER);

        JPanel centeringWrapper = new JPanel(new GridBagLayout());
        centeringWrapper.setOpaque(false);
        GridBagConstraints gbcCenter = new GridBagConstraints();
        gbcCenter.gridx = 0;
        gbcCenter.gridy = 0;
        gbcCenter.weightx = 1.0;
        gbcCenter.weighty = 1.0;
        gbcCenter.fill = GridBagConstraints.BOTH;
        gbcCenter.insets = new Insets(10, 30, 10, 30);
        centeringWrapper.add(outerDashboardBox, gbcCenter);

        JScrollPane scrollPane = new JScrollPane(centeringWrapper);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(null);

        mainBackground.add(scrollPane, BorderLayout.CENTER);

        // =========================================================================
        // FOOTER
        // =========================================================================
        JPanel statusBar = new JPanel(new BorderLayout());
        statusBar.setBackground(Color.WHITE);
        statusBar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(220, 220, 220)),
                new EmptyBorder(8, 15, 8, 15)
        ));

        JLabel footerCopy = new JLabel("© 2026 PRINTOGRAPHY SYSTEMS (INDIA) PRIVATE LIMITED • All rights reserved");
        footerCopy.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        footerCopy.setForeground(new Color(150, 150, 150));
        statusBar.add(footerCopy, BorderLayout.EAST);

        mainBackground.add(statusBar, BorderLayout.SOUTH);

        setVisible(true);
    }

    /**
     * Checks Common.userPermissions. If the user has permission (true), the
     * card is added to the block panel. Otherwise, it is hidden.
     */
    private void addCardIfPermitted(JPanel block, String roleName, String title, String iconFileName, Runnable action) {
        // Default to false if no entry exists for this module
        boolean hasAccess = Common.userPermissions.getOrDefault(roleName, false);

        if (hasAccess) {
            block.add(createCard(title, iconFileName, action));
        }
    }

    private JPanel createCategoryBlock(String blockTitle) {
        JPanel block = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 5));
        block.setBackground(new Color(248, 250, 255));
        block.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        new LineBorder(new Color(200, 215, 240), 1, true),
                        blockTitle,
                        TitledBorder.LEFT,
                        TitledBorder.TOP,
                        new Font("Segoe UI", Font.BOLD, 14),
                        new Color(13, 110, 253)
                ),
                new EmptyBorder(10, 10, 10, 10)
        ));
        return block;
    }

    private JPanel createCard(String title, String iconFileName, Runnable action) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setPreferredSize(new Dimension(120, 150));
        card.setBackground(new Color(252, 252, 255));

        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(230, 230, 240), 1, true),
                new EmptyBorder(10, 5, 10, 5)
        ));

        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // 1. Icon Label at Top
        JLabel iconLabel = new JLabel();
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        iconLabel.setHorizontalAlignment(SwingConstants.CENTER);

        ImageIcon icon = loadIcon(iconFileName);
        if (icon != null) {
            iconLabel.setIcon(icon);
        } else {
            iconLabel.setText(title.substring(0, 1));
        }

        // 2. Text Content Panel below Icon (Using HTML for clean 2-line wrapping)
        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);
        textPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        textPanel.setBorder(new EmptyBorder(8, 0, 0, 0));

        String formattedTitle = title;
        if (title.contains(" & ")) {
            formattedTitle = title.replace(" & ", " &<br>");
        } else if (title.contains(" ")) {
            int mid = title.length() / 2;
            int splitIdx = title.indexOf(' ', mid);
            if (splitIdx == -1) {
                splitIdx = title.lastIndexOf(' ', mid);
            }
            if (splitIdx != -1) {
                formattedTitle = title.substring(0, splitIdx) + "<br>" + title.substring(splitIdx + 1);
            }
        }

        JLabel lblTitle = new JLabel("<html><div style='text-align: center;'>" + formattedTitle + "</div></html>", SwingConstants.CENTER);
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblTitle.setForeground(new Color(40, 40, 40));

        textPanel.add(lblTitle);

        card.add(Box.createVerticalGlue());
        card.add(iconLabel);
        card.add(Box.createRigidArea(new Dimension(0, 6)));
        card.add(textPanel);
        card.add(Box.createVerticalGlue());

        // Mouse hover and click events
        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                card.setBackground(new Color(235, 242, 255));
                card.setBorder(BorderFactory.createCompoundBorder(
                        new LineBorder(new Color(13, 110, 253), 1, true),
                        new EmptyBorder(10, 5, 10, 5)
                ));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                card.setBackground(new Color(252, 252, 255));
                card.setBorder(BorderFactory.createCompoundBorder(
                        new LineBorder(new Color(230, 230, 240), 1, true),
                        new EmptyBorder(10, 5, 10, 5)
                ));
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                action.run();
            }
        });

        return card;
    }

    private ImageIcon loadIcon(String iconFileName) {
        if (ICON_CACHE.containsKey(iconFileName)) {
            return ICON_CACHE.get(iconFileName);
        }
        try {
            URL url = getClass().getClassLoader().getResource("images/" + iconFileName);
            if (url != null) {
                Image img = new ImageIcon(url).getImage().getScaledInstance(46, 46, Image.SCALE_SMOOTH);
                ImageIcon icon = new ImageIcon(img);
                ICON_CACHE.put(iconFileName, icon);
                return icon;
            }
        } catch (Exception ignored) {
        }
        return null;
    }

    private static void navigateTo(JFrame from, Supplier<? extends JFrame> toSupplier) {
        SwingUtilities.invokeLater(() -> {
            try {
                JFrame next = toSupplier.get();
                if (from != null) {
                    from.dispose();
                }
                if (next != null) {
                    next.setVisible(true);
                }
            } catch (Throwable t) {
                JOptionPane.showMessageDialog(from, "Navigation Error: " + t.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(Dashboard::new);
    }
}
