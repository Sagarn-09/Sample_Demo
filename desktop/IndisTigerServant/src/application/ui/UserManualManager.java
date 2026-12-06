package application.ui;

import javax.swing.*;
import java.awt.*;

public class UserManualManager {

    public static void showLoginManual(Component parent) {
        JEditorPane infoPane = new JEditorPane();
        infoPane.setContentType("text/html");
        infoPane.setEditable(false);
        infoPane.setOpaque(false);
        infoPane.setText(
                "<html><body style='font-family: Segoe UI; font-size: 13px; color: #333; padding: 0 10px;'>"
                + "<h2 style='color: #0d6efd; margin-top: 0;'>User Manual & Sign-In Guide</h2>"
                + "<hr style='border: 0; border-top: 1px solid #ccc;'>"
                + "<p><b>1. Sign-In Requirements:</b></p>"
                + "<ul>"
                + "<li><b>Username </b> is required.</li>"
                + "<li><b>Password </b> is required.</li>"
                + "</ul>"
                + "<p><b>2. Features:</b></p>"
                + "<ul>"
                + "<li><b>Show Password:</b> Check the box below the password field to view your input.</li>"
                + "<li><b>Caps Lock Warning:</b> A notice will appear if your Caps Lock key is active.</li>"
                + "</ul>"
                + "<p><b>3. Shortcuts:</b></p>"
                + "<ul>"
                + "<li>Press <b>Enter</b> to Sign In.</li>"
                + "<li>Press <b>Esc</b> to Exit application.</li>"
                + "</ul>"
                + "</body></html>"
        );

        JScrollPane scrollPane = new JScrollPane(infoPane);
        scrollPane.setPreferredSize(new Dimension(850, 550));
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        SwingUtilities.invokeLater(() -> scrollPane.getVerticalScrollBar().setValue(0));

        JOptionPane.showMessageDialog(
                parent,
                scrollPane,
                "Sign-In User Manual",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public static void showDashboardManual(Component parent) {
        JEditorPane infoPane = new JEditorPane();
        infoPane.setContentType("text/html");
        infoPane.setEditable(false);
        infoPane.setOpaque(false);
        infoPane.setText(
                "<html><body style='font-family: Segoe UI; font-size: 13px; color: #333; padding: 0 10px;'>"
                + "<h2 style='color: #0d6efd; margin-top: 0;'>Dashboard User Manual & Guide</h2>"
                + "<hr style='border: 0; border-top: 1px solid #ccc;'>"
                + "<p><b>1. Overview:</b><br>Central hub for managing users, roles, master data, reels, inlay testing, labeling, store operations, client dispatch, and system reports based on your assigned permissions.</p>"
                + "<p><b>2. Category Modules:</b></p>"
                + "<ul>"
                + "<li><b>1) System & Stock Management:</b>"
                + "<ul>"
                + "<li><b>User Master:</b> Create, update, and manage application user accounts.</li>"
                + "<li><b>Role Access:</b> Configure and assign module permissions by role.</li>"
                + "<li><b>Live Process Dashboard:</b> Monitor real-time production and operational process status.</li>"
                + "</ul></li>"
                + "<li><b>2) Database & Allocation Setup:</b>"
                + "<ul>"
                + "<li><b>Master DB Upload:</b> Upload and import master database records into the system.</li>"
                + "<li><b>Reel Assign:</b> Assign reels to jobs, lines, or batches.</li>"
                + "<li><b>Reel Available:</b> View available reels ready for allocation or production.</li>"
                + "<li><b>Reel Dashboard:</b> Track overall reel status, usage, and allocation summary.</li>"
                + "</ul></li>"
                + "<li><b>3) QC Inlay Testing, Final Verification & Labeling:</b>"
                + "<ul>"
                + "<li><b>8ups Inlay Testing:</b> Perform quality control inlay testing on 8-up layouts.</li>"
                + "<li><b>2ups QC Final Testing:</b> Perform final quality control verification on 2-up layouts.</li>"
                + "<li><b>Labeling & ID Mapping:</b> Print labels and map card/item IDs to records.</li>"
                + "</ul></li>"
                + "<li><b>4) Store & Inventory Operations:</b>"
                + "<ul>"
                + "<li><b>Store Inward:</b> Record incoming stock and materials into the store.</li>"
                + "<li><b>Store Outward:</b> Record outgoing stock issues and transfers from the store.</li>"
                + "<li><b>Store Lot Inspection:</b> Inspect store lots for quality and inventory accuracy.</li>"
                + "</ul></li>"
                + "<li><b>5) Client Dispatch & Logistics:</b>"
                + "<ul>"
                + "<li><b>Client Dispatch:</b> Manage outward shipments and dispatches to clients.</li>"
                + "</ul></li>"
                + "<li><b>6) Inventory, Dispatch & Lot Tracking Reports:</b>"
                + "<ul>"
                + "<li><b>Production Stock Report:</b> View and export production stock summaries.</li>"
                + "<li><b>Store Stock Inventory:</b> View current store inventory balances and movement.</li>"
                + "<li><b>Dispatch Stock Report:</b> Track dispatched stock quantities and records.</li>"
                + "<li><b>Client Dispatch Report:</b> Review client-wise dispatch history and details.</li>"
                + "<li><b>Lot-wise Full Data Export:</b> Export complete lot-level tracking and process data.</li>"
                + "</ul></li>"
                + "</ul>"
                + "<p><b>3. Navigation & Controls:</b></p>"
                + "<ul>"
                + "<li>Only modules permitted for your account appear on the dashboard.</li>"
                + "<li>Click any module card to open that screen.</li>"
                + "<li>Click <b>Logout -&gt;</b> in the top-right corner to return to the Sign-In screen.</li>"
                + "<li>Click the window close button (<b>X</b>) to confirm and exit the application.</li>"
                + "</ul>"
                + "<p><b>4. Support:</b><br>© 2026 Printography Systems (India) Private Limited. All rights reserved.</p>"
                + "</body></html>"
        );

        JScrollPane scrollPane = new JScrollPane(infoPane);
        scrollPane.setPreferredSize(new Dimension(850, 500));
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        SwingUtilities.invokeLater(() -> scrollPane.getVerticalScrollBar().setValue(0));

        JOptionPane.showMessageDialog(
                parent,
                scrollPane,
                "Dashboard Master Manual",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // -------------------------------------------------------------------------
    public static void showUserManual(Component parent) {
        JEditorPane infoPane = new JEditorPane();
        infoPane.setContentType("text/html");
        infoPane.setEditable(false);
        infoPane.setOpaque(false);
        infoPane.setText(
                "<html><body style='font-family: Segoe UI; font-size: 13px; color: #333; padding: 0 10px;'>"
                + "<h2 style='color: #0d6efd; margin-top: 0;'>User Master Manual & Guide</h2>"
                + "<hr style='border: 0; border-top: 1px solid #ccc;'>"
                + "<p><b>1. Overview:</b><br>The User Master module allows administrators to create, update, and manage system user credentials, employee codes, and account statuses.</p>"
                + "<p><b>2. Form Fields:</b></p>"
                + "<ul>"
                + "<li><b>Employee Code:</b> Unique identification code assigned to the employee.</li>"
                + "<li><b>Username:</b> Login username for the system.</li>"
                + "<li><b>Password:</b> Account security key (use the eye icon 👁 to toggle visibility).</li>"
                + "<li><b>Status:</b> Sets account access level to either <b>Active</b> or <b>Disabled</b>.</li>"
                + "</ul>"
                + "<p><b>3. Assigned Records History Table:</b></p>"
                + "<ul>"
                + "<li><b>View Records:</b> Displays all existing user accounts, employee codes, usernames, and statuses in a structured grid.</li>"
                + "<li><b>Edit via Double-Click:</b> <u>Double-click any row</u> in the table to instantly load that user's data into the left form for editing.</li>"
                + "<li><b>Data Security:</b> Passwords are securely masked (`**********`) within the grid view.</li>"
                + "</ul>"
                + "<p><b>4. Actions & Management:</b></p>"
                + "<ul>"
                + "<li><b>Save User:</b> Inserts a new user or updates an existing record.</li>"
                + "<li><b>Clear:</b> Resets the form inputs and clears table selection.</li>"
                + "</ul>"
                + "</body></html>"
        );

        JScrollPane scrollPane = new JScrollPane(infoPane);
        scrollPane.setPreferredSize(new Dimension(850, 500));
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        SwingUtilities.invokeLater(() -> scrollPane.getVerticalScrollBar().setValue(0));

        JOptionPane.showMessageDialog(
                parent,
                scrollPane,
                "User Master Manual",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public static void showRoleAccessManual(Component parent) {
        JEditorPane infoPane = new JEditorPane();
        infoPane.setContentType("text/html");
        infoPane.setEditable(false);
        infoPane.setOpaque(false);
        infoPane.setText(
                "<html><body style='font-family: Segoe UI; font-size: 13px; color: #333; padding: 0 10px;'>"
                + "<h2 style='color: #0d6efd; margin-top: 0;'>Role Access Manual & Guide</h2>"
                + "<hr style='border: 0; border-top: 1px solid #ccc;'>"
                + "<p><b>1. Overview:</b><br>The Role Access module allows administrators to configure and map module-level permissions for each system user or employee.</p>"
                + "<p><b>2. Form Fields & Controls:</b></p>"
                + "<ul>"
                + "<li><b>Select Employee / User:</b> Dropdown menu to choose the specific user whose permissions you want to view or modify.</li>"
                + "<li><b>Module Permissions Table:</b> Displays all system modules alongside an <b>Access Granted</b> checkbox column.</li>"
                + "</ul>"
                + "<p><b>3. Managing Permissions:</b></p>"
                + "<ul>"
                + "<li><b>Grant/Revoke Access:</b> Check or uncheck the box next to any module name to enable or disable access for the selected user.</li>"
                + "<li><b>Automatic Loading:</b> Selecting a user from the dropdown instantly loads their existing permissions from the database.</li>"
                + "</ul>"
                + "<p><b>4. Actions & Management:</b></p>"
                + "<ul>"
                + "<li><b>Save Role Access:</b> Saves or updates the permission mapping for the selected user into the system database.</li>"
                + "<li><b>Clear:</b> Resets the user selection dropdown back to the default prompt and unchecks all module permissions.</li>"
                + "</ul>"
                + "</body></html>"
        );

        JScrollPane scrollPane = new JScrollPane(infoPane);
        scrollPane.setPreferredSize(new Dimension(850, 500));
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        SwingUtilities.invokeLater(() -> scrollPane.getVerticalScrollBar().setValue(0));

        JOptionPane.showMessageDialog(
                parent,
                scrollPane,
                "Role Access Manual",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public static void showLiveProcessDashboardManual(Component parent) {
        JEditorPane infoPane = new JEditorPane();
        infoPane.setContentType("text/html");
        infoPane.setEditable(false);
        infoPane.setOpaque(false);

        infoPane.setText(
                "<html><body style='font-family: Segoe UI; font-size: 13px; color: #333; padding: 0 10px;'>"
                + "<h2 style='color: #0d6efd; margin-top: 0;'>Live Process Dashboard User Manual</h2>"
                + "<hr style='border: 0; border-top: 1px solid #ccc;'>"
                + "<p><b>1. Overview:</b><br>Displays real-time summary counts for shipment stages and reel inventory directly from the database.</p>"
                + "<p><b>2. Shipment Status Summary:</b></p>"
                + "<ul>"
                + "<li><b>In Production:</b> Count of shipments currently in production (<code>PRODUCTION</code>).</li>"
                + "<li><b>In Store:</b> Count of shipments currently held in store (<code>IN_STORE</code>).</li>"
                + "<li><b>In Dispatch:</b> Count of shipments currently dispatched (<code>DISPATCHED</code>).</li>"
                + "<li><b>Sent to Client:</b> Count of shipments delivered or sent directly to clients (<code>DELIVERED_CLIENT</code>, <code>DIRECT_CLIENT</code>).</li>"
                + "</ul>"
                + "<p><b>3. Reel Inventory Summary:</b></p>"
                + "<ul>"
                + "<li><b>Total Reels:</b> Total distinct reels in the master database.</li>"
                + "<li><b>Assigned Count:</b> Total reel assignment records currently created.</li>"
                + "<li><b>Available Count:</b> Distinct reels in the master database that have not yet been assigned.</li>"
                + "</ul>"
                + "<p><b>4. Controls &amp; Navigation:</b></p>"
                + "<ul>"
                + "<li><b>Refresh Data:</b> Click <b>Refresh Data</b> to reload the latest counts from the database.</li>"
                + "<li><b>Back to Dashboard:</b> Click <b>&larr; Back to Dashboard</b> to return to the main dashboard.</li>"
                + "<li><b>Exit:</b> Click the window close button (<b>X</b>) to confirm and exit the application.</li>"
                + "</ul>"
                + "</body></html>"
        );

        JScrollPane scrollPane = new JScrollPane(infoPane);
        scrollPane.setPreferredSize(new Dimension(850, 500));
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        SwingUtilities.invokeLater(() -> scrollPane.getVerticalScrollBar().setValue(0));

        JOptionPane.showMessageDialog(
                parent,
                scrollPane,
                "Role Access Manual",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // -------------------------------------------------------------------------
    public static void showMasterDatabaseUploadManual(Component parent) {
        JEditorPane infoPane = new JEditorPane();
        infoPane.setContentType("text/html");
        infoPane.setEditable(false);
        infoPane.setOpaque(false);
        infoPane.setText(
                "<html><body style='font-family: Segoe UI; font-size: 13px; color: #333; padding: 0 10px;'>"
                + "<h2 style='color: #0d6efd; margin-top: 0;'>Master Database Upload &amp; Configuration &ndash; User Manual</h2>"
                + "<hr style='border: 0; border-top: 1px solid #ccc;'>"
                + "<p><b>1. Overview:</b><br>"
                + "Upload master database records from Excel files, download a sample template, and review upload history with pagination.</p>"
                + "<p><b>2. Required Excel Structure &amp; Headers:</b></p>"
                + "<ul>"
                + "<li><b>Supported Formats:</b> <code>.xlsx</code> and <code>.xls</code> files only.</li>"
                + "<li><b>Row 1 (Headers):</b> Must contain <code>SRNO</code>, <code>UID</code>, and <code>REEL NO</code>.</li>"
                + "<li><b>Column A (Index 0):</b> <code>SRNO</code> &ndash; Serial Number.</li>"
                + "<li><b>Column B (Index 1):</b> <code>UID</code> &ndash; Unique Identifier.</li>"
                + "<li><b>Column C (Index 2):</b> <code>REEL NO</code> &ndash; Reel Number (for example, <code>NXP_051126_PSIPL/0127/26-27_000001</code>).</li>"
                + "</ul>"
                + "<p><b>3. Excel File Configuration (Left Panel):</b></p>"
                + "<ul>"
                + "<li><b>Browse File...:</b> Select an Excel file to validate, parse, save new records, skip duplicates, and log upload history.</li>"
                + "<li><b>Download Sample Excel:</b> Save a pre-formatted <code>Master_Database_Sample.xlsx</code> template with sample rows.</li>"
                + "<li><b>Selected Path Field:</b> Displays the file path of the selected Excel file.</li>"
                + "</ul>"
                + "<p><b>4. Upload History Log &amp; Pagination (Right Panel):</b></p>"
                + "<ul>"
                + "<li><b>History Table:</b> Displays <b>File Name</b>, <b>Total Records</b>, <b>New Records</b>, <b>Duplicates</b>, <b>Created By</b>, and <b>Created At</b>.</li>"
                + "<li><b>Pagination Controls:</b> Use <b>Previous</b> and <b>Next</b> to browse pages (15 records per page).</li>"
                + "</ul>"
                + "<p><b>5. Navigation &amp; Troubleshooting:</b></p>"
                + "<ul>"
                + "<li><b>Back to Dashboard:</b> Click <b>&larr; Back to Dashboard</b> to return to the main dashboard.</li>"
                + "<li><b>File Lock Error:</b> Close the Excel file in Microsoft Excel or other programs before uploading.</li>"
                + "<li><b>Header / Format Error:</b> Verify that your sheet headers and data types match the sample template.</li>"
                + "</ul>"
                + "</body></html>"
        );

        JScrollPane scrollPane = new JScrollPane(infoPane);
        scrollPane.setPreferredSize(new Dimension(850, 480));
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        SwingUtilities.invokeLater(() -> scrollPane.getVerticalScrollBar().setValue(0));

        JOptionPane.showMessageDialog(
                parent,
                scrollPane,
                "Master Database Upload User Manual",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public static void showRelayAssignmentManual(Component parent) {
        JEditorPane infoPane = new JEditorPane();
        infoPane.setContentType("text/html");
        infoPane.setEditable(false);
        infoPane.setOpaque(false);
        infoPane.setText(
                "<html><body style='font-family: Segoe UI; font-size: 13px; color: #333; padding: 0 10px;'>"
                + "<h2 style='color: #0d6efd; margin-top: 0;'>Reel Assignment &amp; Allocation &ndash; User Manual</h2>"
                + "<hr style='border: 0; border-top: 1px solid #ccc;'>"
                + "<p><b>1. Overview:</b><br>"
                + "Assign available Master Database reels to active operators, auto-calculate batch quantities, and review or edit existing assignment history.</p>"
                + "<p><b>2. Adding a New Assignment (Left Panel):</b></p>"
                + "<ul>"
                + "<li><b>Select Operator (Emp Code &amp; Username)*:</b> Choose an active operator from the dropdown list.</li>"
                + "<li><b>Reel/Barcode No*:</b> Enter or scan the reel/barcode number.</li>"
                + "<li><b>Sync / Fetch Quantity (&#128260;):</b> Click the refresh/sync button or leave the Reel/Barcode field to automatically fetch the matching record count from the Master Database.</li>"
                + "<li><b>Batch Quantity (Auto-Calculated)*:</b> Read-only field populated automatically; must be greater than 0.</li>"
                + "<li><b>Save Assignment:</b> Validates that the operator is selected, the reel exists in the Master Database, and the reel is not already assigned, then saves the record.</li>"
                + "</ul>"
                + "<p><b>3. Editing an Existing Assignment:</b></p>"
                + "<ul>"
                + "<li><b>Double-click</b> any row in the <b>Assigned Records History</b> table on the right to load it into the form.</li>"
                + "<li>Modify the operator, reel, or quantity as needed and click <b>Update Assignment</b>.</li>"
                + "<li>Click <b>Clear / New</b> at any time to reset the form and start a new entry.</li>"
                + "</ul>"
                + "<p><b>4. Assigned Records History &amp; Pagination (Right Panel):</b></p>"
                + "<ul>"
                + "<li>Displays <b>Reel/Barcode No</b>, <b>Batch Qty</b>, <b>Assign To</b>, <b>Assign By</b>, and <b>Assigned Date/Time</b>.</li>"
                + "<li>Use <b>Previous</b> and <b>Next</b> at the bottom to navigate through paginated records (15 rows per page).</li>"
                + "</ul>"
                + "<p><b>5. Navigation &amp; Support:</b></p>"
                + "<ul>"
                + "<li>Click <b>&larr; Back to Dashboard</b> in the top-right corner to return to the main dashboard.</li>"
                + "<li>Click the window close button (<b>X</b>) to confirm and exit the application.</li>"
                + "</ul>"
                + "</body></html>"
        );

        JScrollPane scrollPane = new JScrollPane(infoPane);
        scrollPane.setPreferredSize(new Dimension(850, 480));
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        SwingUtilities.invokeLater(() -> scrollPane.getVerticalScrollBar().setValue(0));

        JOptionPane.showMessageDialog(
                parent,
                scrollPane,
                "Reel Assignment User Manual",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public static void showRelayAvailableManual(Component parent) {
        JEditorPane infoPane = new JEditorPane();
        infoPane.setContentType("text/html");
        infoPane.setEditable(false);
        infoPane.setOpaque(false);
        infoPane.setText(
                "<html><body style='font-family: Segoe UI; font-size: 13px; color: #333; padding: 0 10px;'>"
                + "<h2 style='color: #0d6efd; margin-top: 0;'>Reel Available in Stock &ndash; User Manual</h2>"
                + "<hr style='border: 0; border-top: 1px solid #ccc;'>"
                + "<p><b>1. Overview:</b><br>"
                + "View reels currently available in stock along with their date and UID count, and browse paginated records.</p>"
                + "<p><b>2. Available Reel List &amp; Pagination (Left Panel):</b></p>"
                + "<ul>"
                + "<li><b>Reel/Barcode No:</b> Displays the available reel or barcode number.</li>"
                + "<li><b>Date:</b> Shows the associated date for the available reel record.</li>"
                + "<li><b>Uids Count:</b> Displays the number of UIDs available for that reel.</li>"
                + "<li><b>Pagination Controls:</b> Use <b>Previous</b> and <b>Next</b> at the bottom to move through pages (15 records per page) and view current page/total record counts.</li>"
                + "</ul>"
                + "<p><b>3. Report Section (Right Panel):</b></p>"
                + "<ul>"
                + "<li>Displays the report panel area (currently marked as pending).</li>"
                + "</ul>"
                + "<p><b>4. Navigation &amp; Support:</b></p>"
                + "<ul>"
                + "<li>Click <b>&larr; Back to Dashboard</b> in the top-right corner to return to the main dashboard.</li>"
                + "<li>Click the window close button (<b>X</b>) to confirm and exit the application.</li>"
                + "</ul>"
                + "</body></html>"
        );

        JScrollPane scrollPane = new JScrollPane(infoPane);
        scrollPane.setPreferredSize(new Dimension(850, 500));
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        SwingUtilities.invokeLater(() -> scrollPane.getVerticalScrollBar().setValue(0));

        JOptionPane.showMessageDialog(
                parent,
                scrollPane,
                "Reel Available User Manual",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public static void showReelDashboardManual(Component parent) {
        JEditorPane infoPane = new JEditorPane();
        infoPane.setContentType("text/html");
        infoPane.setEditable(false);
        infoPane.setOpaque(false);
        infoPane.setText(
                "<html><body style='font-family: Segoe UI; font-size: 13px; color: #333; padding: 0 10px;'>"
                + "<h2 style='color: #0d6efd; margin-top: 0;'>Reel Dashboard &ndash; User Manual</h2>"
                + "<hr style='border: 0; border-top: 1px solid #ccc;'>"
                + "<p><b>1. Overview:</b><br>"
                + "Monitor live reel-wise UID counts and inlay scanning progress across 8-Ups and 2-Ups stages in a paginated table.</p>"
                + "<p><b>2. Live Process Reels List (Table Columns):</b></p>"
                + "<ul>"
                + "<li><b>Reel No:</b> Reel identifier being tracked in the live process.</li>"
                + "<li><b>Total UIDs:</b> Total number of UIDs associated with the reel.</li>"
                + "<li><b>8-Ups (Scanned):</b> Count of 8-Up items already scanned.</li>"
                + "<li><b>8-Ups (Un-Scanned):</b> Count of 8-Up items pending scan.</li>"
                + "<li><b>Total 2-Ups:</b> Total 2-Up count for the reel.</li>"
                + "<li><b>2-Ups (Scanned):</b> Count of 2-Up items already scanned.</li>"
                + "<li><b>2-Ups (Un-Scanned):</b> Count of 2-Up items pending scan.</li>"
                + "</ul>"
                + "<p><b>3. Pagination &amp; Navigation:</b></p>"
                + "<ul>"
                + "<li><b>Pagination Controls:</b> Use <b>Previous</b> and <b>Next</b> at the bottom to browse pages (15 records per page) and view the current page and total record count.</li>"
                + "<li><b>Back to Dashboard:</b> Click <b>&larr; Back to Dashboard</b> in the top-right corner to return to the main dashboard.</li>"
                + "<li><b>Exit:</b> Click the window close button (<b>X</b>) to confirm and exit the application.</li>"
                + "</ul>"
                + "</body></html>"
        );

        JScrollPane scrollPane = new JScrollPane(infoPane);
        scrollPane.setPreferredSize(new Dimension(850, 520));
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        SwingUtilities.invokeLater(() -> scrollPane.getVerticalScrollBar().setValue(0));

        JOptionPane.showMessageDialog(
                parent,
                scrollPane,
                "Reel Dashboard User Manual",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // -------------------------------------------------------------------------
    public static void showInlayTesting8UpsManual(Component parent) {
        JEditorPane infoPane = new JEditorPane();
        infoPane.setContentType("text/html");
        infoPane.setEditable(false);
        infoPane.setOpaque(false);
        infoPane.setText(
                "<html><body style='font-family: Segoe UI; font-size: 13px; color: #333; padding: 0 10px;'>"
                + "<h2 style='color: #0d6efd; margin-top: 0;'>Collation &amp; Antenna Laying &ndash; 8-Slot Inlay Testing Manual</h2>"
                + "<hr style='border: 0; border-top: 1px solid #ccc;'>"
                + "<p><b>1. Overview:</b><br>"
                + "Scan or enter card UIDs across all 8 fixture slots, validate them against batch/session rules and the database, and update passing 8-Ups records.</p>"
                + "<p><b>2. Cards Fixture Inputs (Left Panel):</b></p>"
                + "<ul>"
                + "<li><b>8 Slots (Visual Grid vs. Tab/Enter Order):</b> Slots are arranged visually in a 4&times;2 grid, while <b>Tab</b> and <b>Enter</b> move sequentially from <b>Slot 1</b> through <b>Slot 8</b>.</li>"
                + "<li><b>Slot Status Colors:</b> Gray = <b>IDLE</b>, Green = <b>PASS</b>, Red = <b>FAIL</b> (for example, when input contains <code>fail</code>).</li>"
                + "<li><b>Batch Processing:</b> Pressing <b>Enter</b> on <b>Slot 8</b> triggers full batch validation and database processing. All 8 slots must be filled before processing.</li>"
                + "</ul>"
                + "<p><b>3. Validation &amp; Database Update Rules:</b></p>"
                + "<ul>"
                + "<li><b>Checks Performed:</b> Non-empty slots, no <code>fail</code> text, no duplicate UIDs within the current batch or current session history, existence in <code>master_database</code> joined with an assigned reel in <code>reel_assignment</code>, and not already marked <code>inlay_8ups = 'Y'</code>.</li>"
                + "<li><b>Database Update:</b> For passing UIDs, sets <code>inlay_8ups = 'Y'</code>, <code>inlay_2ups = 'N'</code>, and <code>inlay_8ups_created_at = GETDATE()</code> inside a transaction. If a valid card fails to update during the transaction, the batch update rolls back.</li>"
                + "<li><b>Post-Batch Reset:</b> Clears input fields and resets slot states to <b>IDLE</b>, returning focus to <b>Slot 1</b>.</li>"
                + "</ul>"
                + "<p><b>4. Live Pairing Console &amp; Action Buttons:</b></p>"
                + "<ul>"
                + "<li><b>Batch Count:</b> Shows how many batches had at least one card saved in the current session.</li>"
                + "<li><b>Live Pairing Console:</b> Displays timestamped success and error messages.</li>"
                + "<li><b>Clear Console:</b> Clears all text from the console log.</li>"
                + "<li><b>Clear All Inputs:</b> Clears all 8 slot fields, resets slot states to <b>IDLE</b>, and focuses <b>Slot 1</b>.</li>"
                + "</ul>"
                + "<p><b>5. Navigation &amp; Support:</b></p>"
                + "<ul>"
                + "<li>Click <b>&larr; Back to Dashboard</b> to return to the main dashboard, or click <b>X</b> to confirm and exit.</li>"
                + "</ul>"
                + "</body></html>"
        );

        JScrollPane scrollPane = new JScrollPane(infoPane);
        scrollPane.setPreferredSize(new Dimension(850, 560));
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        SwingUtilities.invokeLater(() -> scrollPane.getVerticalScrollBar().setValue(0));

        JOptionPane.showMessageDialog(
                parent,
                scrollPane,
                "8-Slot Inlay Testing User Manual",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public static void showInlayTesting2UpsManual(Component parent) {
        JEditorPane infoPane = new JEditorPane();
        infoPane.setContentType("text/html");
        infoPane.setEditable(false);
        infoPane.setOpaque(false);
        infoPane.setText(
                "<html><body style='font-family: Segoe UI; font-size: 13px; color: #333; padding: 0 10px;'>"
                + "<h2 style='color: #0d6efd; margin-top: 0;'>Antenna Laying &ndash; 2-Ups Final Testing Manual</h2>"
                + "<hr style='border: 0; border-top: 1px solid #ccc;'>"
                + "<p><b>1. Overview:</b><br>"
                + "Scan or enter a QR ID to derive paired Product IDs (P-ID 1 and P-ID 2), scan two HF Card UIDs, validate and save records, and assign a box label when the lot target is reached.</p>"
                + "<p><b>2. QR Search &amp; HF Card Scanning (Left Panel):</b></p>"
                + "<ul>"
                + "<li><b>QR ID (Scan &amp; Search):</b> Enter or scan a QR ID and press <b>Enter</b> or click <b>Search</b>. Valid QR IDs start with <code>EPP</code> (length greater than or equal to 15, formatted with underscores such as <code>EPP_..._...</code>) and populate <b>P-ID 1</b> and <b>P-ID 2</b>.</li>"
                + "<li><b>P-ID 1 &amp; P-ID 2 (Retrieved):</b> Read-only paired product IDs generated automatically from the QR ID.</li>"
                + "<li><b>HF Card 1 (UID) &amp; HF Card 2 (UID):</b> Enter or scan both card UIDs. Pressing <b>Enter</b> on <b>HF Card 1</b> moves to <b>HF Card 2</b>; pressing <b>Enter</b> on <b>HF Card 2</b> starts validation and saving.</li>"
                + "<li><b>Slot Status Colors:</b> Gray = <b>IDLE</b>, Green = <b>PASS</b>, Red = <b>FAIL</b> (if the value contains <code>fail</code>).</li>"
                + "<li><b>Reset Form Inputs:</b> Clears QR, P-IDs, and both HF card inputs and returns focus to <b>QR ID</b>.</li>"
                + "</ul>"
                + "<p><b>3. Validation, Lot Limit &amp; Box Label Rules:</b></p>"
                + "<ul>"
                + "<li><b>Duplicate &amp; DB Checks:</b> Prevents duplicate QR IDs or Card UIDs and verifies that both card UIDs exist in the master database and reel assignment.</li>"
                + "<li><b>Lot Quota &amp; Box Label:</b> Tracks scans toward the target lot limit (5 per lot in this view). Reaching the lot limit prompts for a unique <b>Box Label No</b> starting with <code>EP_</code> (for example, <code>EP_121126_0001</code>) that does not already exist in the database.</li>"
                + "</ul>"
                + "<p><b>4. Scanned Records Table &amp; Navigation (Right Panel):</b></p>"
                + "<ul>"
                + "<li><b>Quota Counters:</b> Displays <b>Current Lot Scanned</b> and <b>Remaining</b> count for the current user.</li>"
                + "<li><b>Scanned Table:</b> Shows <b>ID</b>, <b>QR Code</b>, <b>UID 1</b>, <b>UID 2</b>, <b>Label No</b> (or <code>Pending Lot...</code>), and <b>Time</b>.</li>"
                + "<li><b>Back to Dashboard:</b> Click <b>&larr; Back to Dashboard</b> in the top-right corner to return to the main dashboard.</li>"
                + "</ul>"
                + "</body></html>"
        );

        JScrollPane scrollPane = new JScrollPane(infoPane);
        scrollPane.setPreferredSize(new Dimension(850, 560));
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        SwingUtilities.invokeLater(() -> scrollPane.getVerticalScrollBar().setValue(0));

        JOptionPane.showMessageDialog(
                parent,
                scrollPane,
                "2-Ups Final Testing User Manual",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public static void showPrintingDataManual(Component parent) {
        JEditorPane infoPane = new JEditorPane();
        infoPane.setContentType("text/html");
        infoPane.setEditable(false);
        infoPane.setOpaque(false);
        infoPane.setText(
                "<html><body style='font-family: Segoe UI; font-size: 13px; color: #333; padding: 0 10px;'>"
                + "<h2 style='color: #0d6efd; margin-top: 0;'>Auto-Generated Printing Data &amp; Export &ndash; User Manual</h2>"
                + "<hr style='border: 0; border-top: 1px solid #ccc;'>"
                + "<p><b>1. Overview:</b><br>"
                + "View auto-generated printing sheet records and label numbers in paginated tables, and export either dataset to a UTF-8 CSV file.</p>"
                + "<p><b>2. Available Printing Sheet List (Left Panel):</b></p>"
                + "<ul>"
                + "<li><b>Columns:</b> Displays <b>Sr. No</b>, <b>Product No</b> (<code>EPP_DDMMYY_0001</code> format), <b>P-ID 1</b>, and <b>P-ID 2</b> (<code>PG_EP_DDMMYY_000001</code> paired sequence).</li>"
                + "<li><b>Pagination:</b> Browse 100 records per page using <b>&larr; Previous</b> and <b>Next &rarr;</b>.</li>"
                + "<li><b>Export to CSV:</b> Saves all generated printing records to a <code>.csv</code> file (default prefix <code>Printing_Data_AutoReport_</code>).</li>"
                + "</ul>"
                + "<p><b>3. Generated Label List (Right Panel):</b></p>"
                + "<ul>"
                + "<li><b>Columns:</b> Displays <b>Sr. No</b> and <b>Label No</b> (<code>EP_DDMMYY_0001</code> format).</li>"
                + "<li><b>Pagination:</b> Browse 100 labels per page using <b>&larr; Previous</b> and <b>Next &rarr;</b>.</li>"
                + "<li><b>Export Labels:</b> Saves all generated label records to a <code>.csv</code> file (default prefix <code>Label_Data_AutoReport_</code>).</li>"
                + "</ul>"
                + "<p><b>4. Navigation &amp; Support:</b></p>"
                + "<ul>"
                + "<li>Click <b>&larr; Back to Dashboard</b> in the top-right corner to return to the main dashboard.</li>"
                + "<li>Click the window close button (<b>X</b>) to confirm and exit the application.</li>"
                + "</ul>"
                + "</body></html>"
        );

        JScrollPane scrollPane = new JScrollPane(infoPane);
        scrollPane.setPreferredSize(new Dimension(850, 520));
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        SwingUtilities.invokeLater(() -> scrollPane.getVerticalScrollBar().setValue(0));

        JOptionPane.showMessageDialog(
                parent,
                scrollPane,
                "Printing Data User Manual",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

// -------------------------------------------------------------------------
    public static void showStoreInwardManual(Component parent) {
        JEditorPane infoPane = new JEditorPane();
        infoPane.setContentType("text/html");
        infoPane.setEditable(false);
        infoPane.setOpaque(false);
        infoPane.setText(
                "<html><body style='font-family: Segoe UI; font-size: 13px; color: #333; padding: 0 10px;'>"
                + "<h2 style='color: #0d6efd; margin-top: 0;'>Store Inward (Material Receiving) &ndash; User Manual</h2>"
                + "<hr style='border: 0; border-top: 1px solid #ccc;'>"
                + "<p><b>1. Overview:</b><br>"
                + "Scan or enter <code>EP_</code> barcodes to stage items for store inwarding, validate them against shipment records and current stock status, save them as <code>IN_STORE</code>, and view paginated inward stock.</p>"
                + "<p><b>2. Scan &amp; Add Barcodes (Left Panel):</b></p>"
                + "<ul>"
                + "<li><b>Barcode Validation:</b> Enter or scan a barcode starting with <code>EP_</code> and press <b>Enter</b> or click <b>Add to List</b>. The barcode must exist in <code>shipment_summary</code> and must not currently be marked as <code>IN_STORE</code>.</li>"
                + "<li><b>Pending Inward Queue:</b> Displays staged barcodes awaiting save. Use <b>Remove Selected</b> to drop a single row or <b>Clear All</b> to empty the queue.</li>"
                + "<li><b>Save Inward:</b> Commits all queued barcodes to <code>shipment_audit_history</code> and updates <code>shipment_summary</code> to <code>IN_STORE</code> under the current user and timestamp.</li>"
                + "</ul>"
                + "<p><b>3. Store Inward List &ndash; Available Stock (Right Panel):</b></p>"
                + "<ul>"
                + "<li><b>Columns:</b> Displays sequential row number (<b>ID</b>), <b>Label No</b>, <b>Status</b> (<code>IN_STORE</code>), <b>Created By</b>, and <b>Created At</b>.</li>"
                + "<li><b>Pagination:</b> Browse 15 records per page using <b>Previous</b> and <b>Next</b>.</li>"
                + "</ul>"
                + "<p><b>4. Navigation &amp; Support:</b></p>"
                + "<ul>"
                + "<li>Click <b>&larr; Back to Dashboard</b> in the top-right corner to return to the main dashboard.</li>"
                + "<li>Click the window close button (<b>X</b>) to confirm and exit the application.</li>"
                + "</ul>"
                + "</body></html>"
        );

        JScrollPane scrollPane = new JScrollPane(infoPane);
        scrollPane.setPreferredSize(new Dimension(850, 520));
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        SwingUtilities.invokeLater(() -> scrollPane.getVerticalScrollBar().setValue(0));

        JOptionPane.showMessageDialog(
                parent,
                scrollPane,
                "Store Inward User Manual",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public static void showStoreOutwardManual(Component parent) {
        JEditorPane infoPane = new JEditorPane();
        infoPane.setContentType("text/html");
        infoPane.setEditable(false);
        infoPane.setOpaque(false);
        infoPane.setText(
                "<html><body style='font-family: Segoe UI; font-size: 13px; color: #333; padding: 0 10px;'>"
                + "<h2 style='color: #0d6efd; margin-top: 0;'>Store Outward (Material Dispatch) &ndash; User Manual</h2>"
                + "<hr style='border: 0; border-top: 1px solid #ccc;'>"
                + "<p><b>1. Overview:</b><br>"
                + "Scan or enter <code>EP_</code> barcodes to stage store items for dispatch, validate that they are currently in store and not already dispatched, save them as <code>DISPATCHED</code>, and view paginated outward history.</p>"
                + "<p><b>2. Scan &amp; Add Barcodes for Dispatch (Left Panel):</b></p>"
                + "<ul>"
                + "<li><b>Barcode Validation:</b> Enter or scan a barcode starting with <code>EP_</code> and press <b>Enter</b> or click <b>Add to List</b>. The barcode must exist in <code>shipment_summary</code> with status <code>IN_STORE</code>, and its latest status in <code>shipment_audit_history</code> must not already be <code>DISPATCHED</code>.</li>"
                + "<li><b>Pending Outward Queue:</b> Displays staged barcodes awaiting save. Use <b>Remove Selected</b> to drop a single row or <b>Clear All</b> to empty the queue.</li>"
                + "<li><b>Save Outward:</b> Commits all queued barcodes to <code>shipment_audit_history</code> and updates <code>shipment_summary</code> to <code>DISPATCHED</code> under the current user and timestamp.</li>"
                + "</ul>"
                + "<p><b>3. Store Outward Records History (Right Panel):</b></p>"
                + "<ul>"
                + "<li><b>Columns:</b> Displays sequential row number (<b>ID</b>), <b>Label No</b>, <b>Status</b> (<code>DISPATCHED</code>), <b>Created By</b>, and <b>Created At</b> from <code>shipment_audit_history</code>.</li>"
                + "<li><b>Pagination:</b> Browse 15 records per page using <b>Previous</b> and <b>Next</b>.</li>"
                + "</ul>"
                + "<p><b>4. Navigation &amp; Support:</b></p>"
                + "<ul>"
                + "<li>Click <b>&larr; Back to Dashboard</b> in the top-right corner to return to the main dashboard.</li>"
                + "<li>Click the window close button (<b>X</b>) to confirm and exit the application.</li>"
                + "</ul>"
                + "</body></html>"
        );

        JScrollPane scrollPane = new JScrollPane(infoPane);
        scrollPane.setPreferredSize(new Dimension(850, 520));
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        SwingUtilities.invokeLater(() -> scrollPane.getVerticalScrollBar().setValue(0));

        JOptionPane.showMessageDialog(
                parent,
                scrollPane,
                "Store Outward User Manual",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public static void showStoreLotInspectionManual(Component parent) {
        JEditorPane infoPane = new JEditorPane();
        infoPane.setContentType("text/html");
        infoPane.setEditable(false);
        infoPane.setOpaque(false);
        infoPane.setText(
                "<html><body style='font-family: Segoe UI; font-size: 13px; color: #333; padding: 0 10px;'>"
                + "<h2 style='color: #0d6efd; margin-top: 0;'>Store Lot Inspection &ndash; User Manual</h2>"
                + "<hr style='border: 0; border-top: 1px solid #ccc;'>"
                + "<p><b>1. Overview:</b><br>"
                + "Look up a scanned Barcode / QR ID against <code>scanned_items</code> to load <b>P-ID 1</b>, <b>P-ID 2</b>, and expected HF card UIDs, then verify HF Card 1 and HF Card 2 sequentially using a PC/SC RFID reader while monitoring live logs.</p>"
                + "<p><b>2. Inspection &amp; QR Search (Left Panel):</b></p>"
                + "<ul>"
                + "<li><b>Barcode / QR ID Search:</b> Enter or scan a QR/barcode and press <b>Enter</b> or click <b>Search</b>. Valid records populate <b>P-ID 1 (Retrieved)</b>, <b>P-ID 2 (Retrieved)</b>, and expected <b>HF UID 1</b> / <b>HF UID 2</b> values, then set <b>HF UID 1</b> to <b>WAIT</b>.</li>"
                + "<li><b>Sequential HF Card Verification:</b> Tap HF Card 1 first, then tap HF Card 2 on the connected RFID reader. Matching UIDs mark slots as <b>PASS</b> (green); mismatches mark the slot as <b>FAIL</b> (red) and show an error dialog.</li>"
                + "<li><b>Auto-Reset on Completion:</b> Once both HF cards pass, <b>Pair Count</b> increments, inspection completion is logged, and the form resets for the next item.</li>"
                + "<li><b>Clear Console &amp; Reset Form:</b> Use <b>Clear Console</b> to wipe log output or <b>Reset Form</b> to clear inputs, slot statuses, and return focus to the QR field.</li>"
                + "</ul>"
                + "<p><b>3. Live Inspection &amp; Pairing Console Log (Right Panel):</b></p>"
                + "<ul>"
                + "<li><b>Pair Count:</b> Displays the total number of completed HF card pair inspections in the current session.</li>"
                + "<li><b>Console Output:</b> Streams real-time timestamps and status messages (<code>INFO</code>, <code>SUCCESS</code>, <code>ERROR</code>) for QR lookups, reader connection status, and UID match/mismatch events.</li>"
                + "</ul>"
                + "<p><b>4. Navigation &amp; Support:</b></p>"
                + "<ul>"
                + "<li>Click <b>&larr; Back to Dashboard</b> in the top-right corner to return to the main dashboard.</li>"
                + "<li>Click the window close button (<b>X</b>) to stop the RFID reader service and confirm before exiting.</li>"
                + "</ul>"
                + "</body></html>"
        );

        JScrollPane scrollPane = new JScrollPane(infoPane);
        scrollPane.setPreferredSize(new Dimension(850, 520));
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        SwingUtilities.invokeLater(() -> scrollPane.getVerticalScrollBar().setValue(0));

        JOptionPane.showMessageDialog(
                parent,
                scrollPane,
                "Store Lot Inspection User Manual",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

// -------------------------------------------------------------------------
    public static void showClientDispatchOutwardManual(Component parent) {
        JEditorPane infoPane = new JEditorPane();
        infoPane.setContentType("text/html");
        infoPane.setEditable(false);
        infoPane.setOpaque(false);
        infoPane.setText(
                "<html><body style='font-family: Segoe UI; font-size: 13px; color: #333; padding: 0 10px;'>"
                + "<h2 style='color: #0d6efd; margin-top: 0;'>Client Dispatch Outward &ndash; User Manual</h2>"
                + "<hr style='border: 0; border-top: 1px solid #ccc;'>"
                + "<p><b>1. Overview:</b><br>"
                + "Scan or enter <code>EP_</code> barcodes to stage items for client dispatch, validate their current shipment/audit status to assign <code>DIRECT_CLIENT</code> or <code>DELIVERED_CLIENT</code>, commit dispatch records, and browse paginated client dispatch history.</p>"
                + "<p><b>2. Scan &amp; Add Barcodes for Client Dispatch (Left Panel):</b></p>"
                + "<ul>"
                + "<li><b>Barcode &amp; Status Validation:</b> Enter or scan a barcode starting with <code>EP_</code> and press <b>Enter</b> or click <b>Add to List</b>. The barcode must exist in <code>shipment_summary</code>:<ul>"
                + "<li><code>PRODUCTION</code> &rarr; staged with Dispatch Type <code>DIRECT_CLIENT</code>.</li>"
                + "<li><code>DISPATCHED</code> &rarr; staged with Dispatch Type <code>DELIVERED_CLIENT</code>.</li>"
                + "<li><code>IN_STORE</code> &rarr; blocked with a warning to complete Store Outward first.</li>"
                + "<li><code>DIRECT_CLIENT</code> or <code>DELIVERED_CLIENT</code> &rarr; blocked as already dispatched.</li>"
                + "</ul></li>"
                + "<li><b>Pending Client Dispatch Queue:</b> Displays <b>#</b>, <b>Barcode / Label No</b>, and <b>Dispatch Type</b>. Use <b>Remove Selected</b> to delete a row or <b>Clear All</b> to empty the queue.</li>"
                + "<li><b>Save Client Dispatch:</b> Inserts each staged item with its assigned dispatch status into <code>shipment_audit_history</code> and updates <code>shipment_summary</code> under the current user and timestamp.</li>"
                + "</ul>"
                + "<p><b>3. Client Dispatch Records History (Right Panel):</b></p>"
                + "<ul>"
                + "<li><b>Columns:</b> Displays sequential row number (<b>ID</b>), <b>Label No</b>, <b>Status</b> (<code>DIRECT_CLIENT</code>, <code>DELIVERED_CLIENT</code>, or <code>CLIENT</code>), <b>Created By</b>, and <b>Created At</b> from <code>shipment_audit_history</code>.</li>"
                + "<li><b>Pagination:</b> Browse 15 records per page using <b>Previous</b> and <b>Next</b>.</li>"
                + "</ul>"
                + "<p><b>4. Navigation &amp; Support:</b></p>"
                + "<ul>"
                + "<li>Click <b>&larr; Back to Dashboard</b> in the top-right corner to return to the main dashboard.</li>"
                + "<li>Click the window close button (<b>X</b>) to confirm and exit the application.</li>"
                + "</ul>"
                + "</body></html>"
        );

        JScrollPane scrollPane = new JScrollPane(infoPane);
        scrollPane.setPreferredSize(new Dimension(850, 520));
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        SwingUtilities.invokeLater(() -> scrollPane.getVerticalScrollBar().setValue(0));

        JOptionPane.showMessageDialog(
                parent,
                scrollPane,
                "Client Dispatch Outward User Manual",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

// -------------------------------------------------------------------------
    public static void showProductionStockReportManual(Component parent) {
        JEditorPane infoPane = new JEditorPane();
        infoPane.setContentType("text/html");
        infoPane.setEditable(false);
        infoPane.setOpaque(false);
        infoPane.setText(
                "<html><body style='font-family: Segoe UI; font-size: 13px; color: #333; padding: 0 10px;'>"
                + "<h2 style='color: #0d6efd; margin-top: 0;'>Final Stock Available in Production &ndash; User Manual</h2>"
                + "<hr style='border: 0; border-top: 1px solid #ccc;'>"
                + "<p><b>1. Overview:</b><br>"
                + "Filter and view paginated production stock records (<code>PRODUCTION</code> status) by date range, and export matching verified records to an Excel (<code>.xls</code>) file.</p>"
                + "<p><b>2. Date Filter &amp; Action Toolbar:</b></p>"
                + "<ul>"
                + "<li><b>From Date &amp; To Date:</b> Enter dates in <code>yyyy-MM-dd</code> format (defaulting to today) or use the <b>&#128197;</b> calendar picker buttons. Both fields are required, and <b>From Date</b> cannot be after <b>To Date</b>.</li>"
                + "<li><b>Load Verified Report:</b> Validates the date range and loads matching production stock records starting from page 1.</li>"
                + "<li><b>Export Verified to Excel:</b> Exports all matching records for the selected date range into an <code>.xls</code> spreadsheet (default prefix <code>Production_Stock_Report_</code>).</li>"
                + "<li><b>Clear:</b> Resets <b>From Date</b> and <b>To Date</b> to today, clears the table and pagination state, and focuses <b>From Date</b>.</li>"
                + "</ul>"
                + "<p><b>3. Production Stock Inventory Table &amp; Pagination:</b></p>"
                + "<ul>"
                + "<li><b>Columns:</b> Displays <b>ID</b>, <b>Label No</b>, <b>status</b> (<code>PRODUCTION</code>), <b>Created By</b>, and <b>Created At</b>.</li>"
                + "<li><b>Pagination:</b> Browse 15 records per page using <b>Previous</b> and <b>Next</b>, with page and total record counts shown in the status label.</li>"
                + "</ul>"
                + "<p><b>4. Navigation &amp; Support:</b></p>"
                + "<ul>"
                + "<li>Click <b>&larr; Back to Dashboard</b> in the top-right corner to return to the main dashboard.</li>"
                + "<li>Click the window close button (<b>X</b>) to confirm and exit the application.</li>"
                + "</ul>"
                + "</body></html>"
        );

        JScrollPane scrollPane = new JScrollPane(infoPane);
        scrollPane.setPreferredSize(new Dimension(850, 520));
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        SwingUtilities.invokeLater(() -> scrollPane.getVerticalScrollBar().setValue(0));

        JOptionPane.showMessageDialog(
                parent,
                scrollPane,
                "Production Stock Report User Manual",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public static void showStoreStockReportManual(Component parent) {
        JEditorPane infoPane = new JEditorPane();
        infoPane.setContentType("text/html");
        infoPane.setEditable(false);
        infoPane.setOpaque(false);
        infoPane.setText(
                "<html><body style='font-family: Segoe UI; font-size: 13px; color: #333; padding: 0 10px;'>"
                + "<h2 style='color: #0d6efd; margin-top: 0;'>Final Stock Available in Store &ndash; User Manual</h2>"
                + "<hr style='border: 0; border-top: 1px solid #ccc;'>"
                + "<p><b>1. Overview:</b><br>"
                + "Filter and view paginated store inventory records (<code>IN_STORE</code> status) by date range, and export matching verified records to an Excel (<code>.xls</code>) file.</p>"
                + "<p><b>2. Date Filter &amp; Action Toolbar:</b></p>"
                + "<ul>"
                + "<li><b>From Date &amp; To Date:</b> Enter dates in <code>yyyy-MM-dd</code> format (defaulting to today) or use the <b>&#128197;</b> calendar picker buttons. Both fields are required, and <b>From Date</b> cannot be after <b>To Date</b>.</li>"
                + "<li><b>Load Verified Report:</b> Validates the date range and loads matching store stock records starting from page 1.</li>"
                + "<li><b>Export Verified to Excel:</b> Exports all matching records for the selected date range into an <code>.xls</code> spreadsheet (default prefix <code>Store_Stock_Report_</code>).</li>"
                + "<li><b>Clear:</b> Resets <b>From Date</b> and <b>To Date</b> to today, clears the table and pagination state, and focuses <b>From Date</b>.</li>"
                + "</ul>"
                + "<p><b>3. Store Inventory Stock Table &amp; Pagination:</b></p>"
                + "<ul>"
                + "<li><b>Columns:</b> Displays <b>ID</b>, <b>Label No</b>, <b>status</b> (<code>IN_STORE</code>), <b>Created By</b>, and <b>Created At</b>.</li>"
                + "<li><b>Pagination:</b> Browse 15 records per page using <b>Previous</b> and <b>Next</b>, with page and total record counts shown in the status label.</li>"
                + "</ul>"
                + "<p><b>4. Navigation &amp; Support:</b></p>"
                + "<ul>"
                + "<li>Click <b>&larr; Back to Dashboard</b> in the top-right corner to return to the main dashboard.</li>"
                + "<li>Click the window close button (<b>X</b>) to confirm and exit the application.</li>"
                + "</ul>"
                + "</body></html>"
        );

        JScrollPane scrollPane = new JScrollPane(infoPane);
        scrollPane.setPreferredSize(new Dimension(850, 520));
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        SwingUtilities.invokeLater(() -> scrollPane.getVerticalScrollBar().setValue(0));

        JOptionPane.showMessageDialog(
                parent,
                scrollPane,
                "Store Stock Report User Manual",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public static void showDispatchStockReportManual(Component parent) {
        JEditorPane infoPane = new JEditorPane();
        infoPane.setContentType("text/html");
        infoPane.setEditable(false);
        infoPane.setOpaque(false);
        infoPane.setText(
                "<html><body style='font-family: Segoe UI; font-size: 13px; color: #333; padding: 0 10px;'>"
                + "<h2 style='color: #0d6efd; margin-top: 0;'>Final Stock Sent in Dispatch to Client &ndash; User Manual</h2>"
                + "<hr style='border: 0; border-top: 1px solid #ccc;'>"
                + "<p><b>1. Overview:</b><br>"
                + "Filter and view paginated client dispatch records (<code>DISPATCHED</code> status) by date range, and export matching verified records to an Excel (<code>.xls</code>) file.</p>"
                + "<p><b>2. Date Filter &amp; Action Toolbar:</b></p>"
                + "<ul>"
                + "<li><b>From Date &amp; To Date:</b> Enter dates in <code>yyyy-MM-dd</code> format (defaulting to today) or use the <b>&#128197;</b> calendar picker buttons. Both fields are required, and <b>From Date</b> cannot be after <b>To Date</b>.</li>"
                + "<li><b>Load Verified Report:</b> Validates the date range and loads matching client dispatch records starting from page 1.</li>"
                + "<li><b>Export Verified to Excel:</b> Exports all matching records for the selected date range into an <code>.xls</code> spreadsheet (default prefix <code>Dispatch_Stock_Report_</code>).</li>"
                + "<li><b>Clear:</b> Resets <b>From Date</b> and <b>To Date</b> to today, clears the table and pagination state, and focuses <b>From Date</b>.</li>"
                + "</ul>"
                + "<p><b>3. Client Dispatch Inventory Table &amp; Pagination:</b></p>"
                + "<ul>"
                + "<li><b>Columns:</b> Displays <b>ID</b>, <b>Label No</b>, <b>status</b> (<code>DISPATCHED</code>), <b>Created By</b>, and <b>Created At</b>.</li>"
                + "<li><b>Pagination:</b> Browse 15 records per page using <b>Previous</b> and <b>Next</b>, with page and total record counts shown in the status label.</li>"
                + "</ul>"
                + "<p><b>4. Navigation &amp; Support:</b></p>"
                + "<ul>"
                + "<li>Click <b>&larr; Back to Dashboard</b> in the top-right corner to return to the main dashboard.</li>"
                + "<li>Click the window close button (<b>X</b>) to confirm and exit the application.</li>"
                + "</ul>"
                + "</body></html>"
        );

        JScrollPane scrollPane = new JScrollPane(infoPane);
        scrollPane.setPreferredSize(new Dimension(850, 520));
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        SwingUtilities.invokeLater(() -> scrollPane.getVerticalScrollBar().setValue(0));

        JOptionPane.showMessageDialog(
                parent,
                scrollPane,
                "Dispatch Stock Report User Manual",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public static void showClientDispatchStockReportManual(Component parent) {
        JEditorPane infoPane = new JEditorPane();
        infoPane.setContentType("text/html");
        infoPane.setEditable(false);
        infoPane.setOpaque(false);
        infoPane.setText(
                "<html><body style='font-family: Segoe UI; font-size: 13px; color: #333; padding: 0 10px;'>"
                + "<h2 style='color: #0d6efd; margin-top: 0;'>Final Stock Sent to Client &ndash; User Manual</h2>"
                + "<hr style='border: 0; border-top: 1px solid #ccc;'>"
                + "<p><b>1. Overview:</b><br>"
                + "Filter and view paginated client dispatch records (<code>DIRECT_CLIENT</code> and <code>DELIVERED_CLIENT</code> statuses) by date range, and export matching verified records to an Excel (<code>.xls</code>) file.</p>"
                + "<p><b>2. Date Filter &amp; Action Toolbar:</b></p>"
                + "<ul>"
                + "<li><b>From Date &amp; To Date:</b> Enter dates in <code>yyyy-MM-dd</code> format (defaulting to today) or use the <b>&#128197;</b> calendar picker buttons. Both fields are required, and <b>From Date</b> cannot be after <b>To Date</b>.</li>"
                + "<li><b>Load Verified Report:</b> Validates the date range and loads matching client dispatch records starting from page 1.</li>"
                + "<li><b>Export Verified to Excel:</b> Exports all matching records for the selected date range into an <code>.xls</code> spreadsheet (default prefix <code>Client_Dispatch_Stock_Report_</code>).</li>"
                + "<li><b>Clear:</b> Resets <b>From Date</b> and <b>To Date</b> to today, clears the table and pagination state, and focuses <b>From Date</b>.</li>"
                + "</ul>"
                + "<p><b>3. Client Dispatch Inventory Table &amp; Pagination:</b></p>"
                + "<ul>"
                + "<li><b>Columns:</b> Displays <b>ID</b>, <b>Label No</b>, <b>Status</b> (<code>DIRECT_CLIENT</code>, <code>DELIVERED_CLIENT</code>), <b>Created By</b>, and <b>Created At</b>.</li>"
                + "<li><b>Pagination:</b> Browse 15 records per page using <b>Previous</b> and <b>Next</b>, with page and total record counts shown in the status label.</li>"
                + "</ul>"
                + "<p><b>4. Navigation &amp; Support:</b></p>"
                + "<ul>"
                + "<li>Click <b>&larr; Back to Dashboard</b> in the top-right corner to return to the main dashboard.</li>"
                + "<li>Click the window close button (<b>X</b>) to confirm and exit the application.</li>"
                + "</ul>"
                + "</body></html>"
        );

        JScrollPane scrollPane = new JScrollPane(infoPane);
        scrollPane.setPreferredSize(new Dimension(850, 520));
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        SwingUtilities.invokeLater(() -> scrollPane.getVerticalScrollBar().setValue(0));

        JOptionPane.showMessageDialog(
                parent,
                scrollPane,
                "Client Dispatch Stock Report User Manual",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public static void showLotWiseExportManual(Component parent) {
        JEditorPane infoPane = new JEditorPane();
        infoPane.setContentType("text/html");
        infoPane.setEditable(false);
        infoPane.setOpaque(false);
        infoPane.setText(
                "<html><body style='font-family: Segoe UI; font-size: 13px; color: #333; padding: 0 10px;'>"
                + "<h2 style='color: #0d6efd; margin-top: 0;'>Lot-wise Full Data Export &ndash; User Manual</h2>"
                + "<hr style='border: 0; border-top: 1px solid #ccc;'>"
                + "<p><b>1. Overview:</b><br>"
                + "Filter and view paginated client dispatch scanned items (<code>DIRECT_CLIENT</code> and <code>DELIVERED_CLIENT</code> statuses) by date range, including paired product IDs and HF UIDs, and export full records to an Excel (<code>.xls</code>) file.</p>"
                + "<p><b>2. Date Filter &amp; Action Toolbar:</b></p>"
                + "<ul>"
                + "<li><b>From Date &amp; To Date:</b> Enter dates in <code>yyyy-MM-dd</code> format (defaulting to today) or use the <b>&#128197;</b> calendar picker buttons. Both fields are required, and <b>From Date</b> cannot be after <b>To Date</b>.</li>"
                + "<li><b>Load Verified Report:</b> Validates the date range and loads matching client dispatch scanned items starting from page 1.</li>"
                + "<li><b>Export Verified to Excel:</b> Exports all matching records for the selected date range into an <code>.xls</code> spreadsheet (default prefix <code>Client_Dispatch_Stock_Report_</code>).</li>"
                + "<li><b>Clear:</b> Resets <b>From Date</b> and <b>To Date</b> to today, clears the table and pagination state, and focuses <b>From Date</b>.</li>"
                + "</ul>"
                + "<p><b>3. Client Dispatch Scanned Inventory Table &amp; Pagination:</b></p>"
                + "<ul>"
                + "<li><b>Columns:</b> Displays <b>#</b>, <b>Label No</b>, <b>QR Code</b>, <b>P-ID 1</b>, <b>P-ID 2</b>, <b>UID 1</b>, <b>UID 2</b>, <b>Created By</b>, and <b>Created At</b>.</li>"
                + "<li><b>Pagination:</b> Browse 15 records per page using <b>Previous</b> and <b>Next</b>, with page and total record counts shown in the status label.</li>"
                + "</ul>"
                + "<p><b>4. Navigation &amp; Support:</b></p>"
                + "<ul>"
                + "<li>Click <b>&larr; Back to Dashboard</b> in the top-right corner to return to the main dashboard.</li>"
                + "<li>Click the window close button (<b>X</b>) to confirm and exit the application.</li>"
                + "</ul>"
                + "</body></html>"
        );

        JScrollPane scrollPane = new JScrollPane(infoPane);
        scrollPane.setPreferredSize(new Dimension(850, 520));
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        SwingUtilities.invokeLater(() -> scrollPane.getVerticalScrollBar().setValue(0));

        JOptionPane.showMessageDialog(
                parent,
                scrollPane,
                "Lot-Wise Export User Manual",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

}
