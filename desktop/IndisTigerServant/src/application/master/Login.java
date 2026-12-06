package application.master;

import application.common.AppLog;
import application.common.Common;
import application.helper.GradientPanel;
import application.services.LoginService;
import application.ui.AppExitHelper;
import application.ui.UIHelper;
import application.ui.UserManualManager;
import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.*;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Properties;
import java.util.concurrent.ExecutionException;

public class Login extends JFrame {

    private final LoginService loginService = new LoginService();

    private final JTextField usernameField;
    private JPasswordField passwordField;
    private JCheckBox showPassword;
    private final JButton loginBtn, exitBtn;
    private final JLabel statusLabel, capsLabel;
    private final JProgressBar progress;

    public Login() {
        setTitle("SIGN-IN - " + Common.exeTitle);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                AppExitHelper.confirmAndExit(Login.this, null);
            }
        });

        setUndecorated(false); // keep window controls
        setLayout(new BorderLayout());
        setMinimumSize(new Dimension(950, 600));

        configFile();
        // ===== Background (soft gradient)
        GradientPanel bg = new GradientPanel(
                new Color(240, 245, 255),
                new Color(224, 232, 255)
        );
        bg.setLayout(new BorderLayout());
        add(bg, BorderLayout.CENTER);

        // ===== Top Bar for Info Button
        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        topBar.setOpaque(false);

        JButton infoBtn = new JButton("?");
        UIHelper.styleInfoButton(infoBtn);
        infoBtn.setToolTipText("User Manual & Help");
        infoBtn.addActionListener(e -> UserManualManager.showLoginManual(this));
        topBar.add(infoBtn);
        bg.add(topBar, BorderLayout.NORTH);

        // ===== Center stage that vertically centers content
        JPanel stage = new JPanel(new GridBagLayout());
        stage.setOpaque(false);
        bg.add(stage, BorderLayout.CENTER);

        // ===== Login Card (rounded with drop shadow)
        ShadowCard card = new ShadowCard();
        card.setLayout(new GridBagLayout());
        card.setOpaque(false);
        card.setPreferredSize(new Dimension(620, 520)); // compact, professional

        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(6, 16, 6, 16);
        gc.fill = GridBagConstraints.HORIZONTAL;
        gc.gridx = 0;
        gc.weightx = 1;

        // --- Logo
        JLabel logo = buildLogoLabel(320, 90);
        gc.gridy = 0;
        gc.insets = new Insets(30, 16, 2, 16);
        card.add(wrapCenter(logo), gc);

        // --- Title & subtitle
        JLabel title = new JLabel("PRINTOGRAPHY SYSTEMS (INDIA) PRIVATE LIMITED", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(new Color(13, 110, 253));
        gc.gridy = 1;
        gc.insets = new Insets(2, 16, 2, 16);
        card.add(title, gc);

        JLabel subtitle = new JLabel("Sign in to continue", SwingConstants.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(new Color(75, 75, 75));
        gc.gridy = 2;
        card.add(subtitle, gc);

        // --- Spacer
        gc.gridy = 3;
        card.add(space(6), gc);

        // --- Username
        JLabel userLbl = fieldLabel("Username");
        gc.gridy = 4;
        gc.insets = new Insets(6, 24, 2, 24);
        card.add(userLbl, gc);

        usernameField = new JTextField(24);
        installFieldUI(usernameField);
        usernameField.setToolTipText("Enter your username");
        gc.gridy = 5;
        gc.insets = new Insets(2, 24, 10, 24);
        card.add(usernameField, gc);

        // --- Password
        JLabel passLbl = fieldLabel("Password");
        gc.gridy = 6;
        gc.insets = new Insets(6, 24, 2, 24);
        card.add(passLbl, gc);

        passwordField = new JPasswordField(24);
        installFieldUI(passwordField);
        passwordField.setToolTipText("Enter your password");
        gc.gridy = 7;
        gc.insets = new Insets(2, 24, 0, 24);
        card.add(passwordField, gc);

        usernameField.setText("admin");
        passwordField.setText("123");

        // --- Show password & caps
        JPanel rowShowCaps = new JPanel(new BorderLayout());
        rowShowCaps.setOpaque(false);

        showPassword = new JCheckBox("Show password");
        showPassword.setOpaque(false);
        showPassword.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        showPassword.addActionListener(e
                -> passwordField.setEchoChar(showPassword.isSelected() ? (char) 0 : '\u2022'));
        rowShowCaps.add(showPassword, BorderLayout.WEST);

        capsLabel = new JLabel(" ");
        capsLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        capsLabel.setForeground(new Color(180, 0, 0));
        rowShowCaps.add(capsLabel, BorderLayout.EAST);

        gc.gridy = 8;
        gc.insets = new Insets(6, 24, 10, 24);
        card.add(rowShowCaps, gc);

        // --- Buttons
        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
        btnRow.setOpaque(false);

        exitBtn = new JButton("Exit");
        UIHelper.styleSecondary(exitBtn);

        loginBtn = new JButton("Sign In");
        UIHelper.stylePrimary(loginBtn);

        btnRow.add(exitBtn);
        btnRow.add(loginBtn);

        gc.gridy = 9;
        gc.insets = new Insets(6, 24, 6, 24);
        card.add(btnRow, gc);

        // --- Progress
        progress = new JProgressBar();
        progress.setIndeterminate(true);
        progress.setVisible(false);
        gc.gridy = 10;
        gc.insets = new Insets(4, 24, 4, 24);
        card.add(progress, gc);

        // --- Status
        statusLabel = new JLabel(" ");
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        statusLabel.setForeground(new Color(100, 100, 100));
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gc.gridy = 11;
        gc.insets = new Insets(2, 24, 30, 24);
        card.add(statusLabel, gc);

        GridBagConstraints stageGC = new GridBagConstraints();
        stageGC.gridx = 0;
        stageGC.gridy = 0;
        stageGC.weightx = 1;
        stageGC.weighty = 1;
        stageGC.anchor = GridBagConstraints.CENTER;
        stage.add(card, stageGC);

        // ===== Footer
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 16));
        footerPanel.setOpaque(false);
        JLabel footer = new JLabel("© 2026 PRINTOGRAPHY SYSTEMS (INDIA) PRIVATE LIMITED. • All rights reserved");
        footer.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        footer.setForeground(new Color(90, 90, 90));
        footerPanel.add(footer);
        bg.add(footerPanel, BorderLayout.SOUTH);

        // ===== Behavior
        getRootPane().setDefaultButton(loginBtn);
        getRootPane().registerKeyboardAction(e -> System.exit(0),
                KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW);

        loginBtn.addActionListener(e -> attemptLogin());
        exitBtn.addActionListener(e -> System.exit(0));

        KeyAdapter capsWatcher = new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                checkCaps();
            }

            @Override
            public void keyReleased(KeyEvent e) {
                checkCaps();
            }
        };
        passwordField.addKeyListener(capsWatcher);
        usernameField.addKeyListener(capsWatcher);
        checkCaps();

        // Ensure proper sizing and layout validation before displaying
        pack();

        usernameField.requestFocusInWindow();

        setExtendedState(getExtendedState() | JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // ----- Login flow (safe & responsive)
    private void attemptLogin() {
        String user = usernameField.getText() == null ? "" : usernameField.getText().trim();
        char[] pass = passwordField.getPassword();
        String passStr = new String(pass);

        if (user.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter username.", "Validation", JOptionPane.WARNING_MESSAGE);
            usernameField.requestFocusInWindow();
            return;
        }
        if (passStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter password.", "Validation", JOptionPane.WARNING_MESSAGE);
            passwordField.requestFocusInWindow();
            return;
        }

        setBusy(true, "Signing in...");
        new SwingWorker<LoginService.AuthResult, Void>() {

            @Override
            protected LoginService.AuthResult doInBackground() {
                return loginService.authenticate(user, pass);
            }

            @Override
            protected void done() {
                setBusy(false, "");
                LoginService.AuthResult auth = LoginService.AuthResult.error("Unable to sign in.");
                try {
                    auth = get();
                } catch (InterruptedException | ExecutionException ex) {
                    auth = LoginService.AuthResult.error(ex.getMessage());
                }

                switch (auth.status()) {
                    case SUCCESS -> {
                        Common.userId = auth.userId();
                        Common.loginHistoryId = auth.loginHistoryId();
                        Common.userPermissions.clear();
                        Common.userPermissions.putAll(auth.permissions());

                        AppLog.log("LOGIN SUCCESS | User: " + user);
                        navigateTo(Dashboard::new);
                    }

                    case INVALID_CREDENTIALS -> {
                        AppLog.log("LOGIN FAILED | User: " + user + " | Reason: Invalid username or password");
                        JOptionPane.showMessageDialog(Login.this,
                                "Invalid username or password. Please try again.",
                                "Sign In Failed", JOptionPane.WARNING_MESSAGE);
                    }

                    case USER_DISABLED -> {
                        AppLog.log("LOGIN FAILED | User: " + user + " | Reason: Account disabled");
                        JOptionPane.showMessageDialog(Login.this,
                                "Your account has been disabled. Please contact the administrator.",
                                "Account Disabled", JOptionPane.ERROR_MESSAGE);
                    }

                    case ERROR -> {
                        JOptionPane.showMessageDialog(Login.this,
                                "Unable to sign in. Please try again.\n" + auth.errorMessage(),
                                "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        }.execute();

    }

    // Enum helper for distinct login feedback outcomes
    private enum LoginResult {
        SUCCESS,
        INVALID_CREDENTIALS,
        USER_DISABLED,
        ERROR
    }

    private void setBusy(boolean busy, String msg) {
        loginBtn.setEnabled(!busy);
        exitBtn.setEnabled(!busy);
        usernameField.setEnabled(!busy);
        passwordField.setEnabled(!busy);
        showPassword.setEnabled(!busy);
        progress.setVisible(busy);
        statusLabel.setText(busy ? msg : " ");
    }

    private void checkCaps() {
        try {
            boolean on = Toolkit.getDefaultToolkit().getLockingKeyState(KeyEvent.VK_CAPS_LOCK);
            capsLabel.setText(on ? "Caps Lock is ON" : " ");
        } catch (UnsupportedOperationException ex) {
            capsLabel.setText(" ");
        }
    }

    private void navigateTo(SupplierWithEx<JFrame> supplier) {
        try {
            JFrame next = supplier.get();
            next.setVisible(true);
            dispose();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Unable to open next page.\n" + e.getMessage(),
                    "Navigation Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ----- Small helpers / styling
    private static JLabel fieldLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        l.setForeground(new Color(50, 50, 50));
        return l;
    }

    private static Component space(int h) {
        JPanel p = new JPanel();
        p.setOpaque(false);
        p.setPreferredSize(new Dimension(1, h));
        return p;
    }

    private static JPanel wrapCenter(JComponent c) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        p.setOpaque(false);
        p.add(c);
        return p;
    }

    private static void installFieldUI(JTextField f) {
        f.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        f.setBorder(new CompoundBorder(
                new LineBorder(new Color(210, 220, 245), 1, true),
                new EmptyBorder(10, 12, 10, 12)
        ));
        f.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                f.setBorder(new CompoundBorder(
                        new LineBorder(new Color(13, 110, 253), 2, true),
                        new EmptyBorder(9, 11, 9, 11)
                ));
            }

            @Override
            public void focusLost(FocusEvent e) {
                f.setBorder(new CompoundBorder(
                        new LineBorder(new Color(210, 220, 245), 1, true),
                        new EmptyBorder(10, 12, 10, 12)
                ));
            }
        });
    }

    private static JLabel buildLogoLabel(int width, int height) {
        JLabel logo = new JLabel();
        logo.setHorizontalAlignment(SwingConstants.CENTER);
        try {
            URL url = Login.class.getClassLoader().getResource("images/logo.png");
            if (url != null) {
                ImageIcon raw = new ImageIcon(url);
                Image img = raw.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
                logo.setIcon(new ImageIcon(img));
            } else {
                logo.setText("IMG");
                logo.setFont(new Font("Segoe UI", Font.BOLD, 18));
                logo.setForeground(new Color(80, 80, 80));
            }
        } catch (Exception ignore) {
            logo.setText("IMG");
            logo.setFont(new Font("Segoe UI", Font.BOLD, 18));
            logo.setForeground(new Color(80, 80, 80));
        }
        return logo;
    }

    @FunctionalInterface
    private interface SupplierWithEx<T> {

        T get() throws Exception;
    }

    private static class ShadowCard extends JPanel {

        private final int arc = 28;
        private final int shadow = 16;
        private final Color shadowColor = new Color(0, 0, 0, 28);
        private final Color bg = Color.WHITE;

        @Override
        protected void paintComponent(Graphics g) {
            int w = getWidth(), h = getHeight();
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(shadowColor);
            g2.fillRoundRect(shadow, shadow, w - shadow * 2, h - shadow * 2, arc, arc);

            g2.setColor(bg);
            g2.fillRoundRect(0, 0, w - shadow, h - shadow, arc, arc);

            g2.dispose();
            super.paintComponent(g);
        }

        @Override
        public boolean isOpaque() {
            return false;
        }

        @Override
        public Insets getInsets() {
            return new Insets(8, 8, 24, 24);
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(Login::new);
    }

    private void configFile() {
        try (InputStream input = new FileInputStream("application.properties")) {
            Properties prop = new Properties();
            prop.load(input);

            Common.loggingPath = prop.getProperty("loggingPath");
            Common.loggingEnableFlag = prop.getProperty("loggingEnableFlag");
            Common.photoPath = prop.getProperty("photoPath");
        } catch (IOException ex) {
            System.err.println("Error: Could not find or read application.properties file.");
        }
    }
}
