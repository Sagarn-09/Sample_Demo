package application.helper;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.function.IntConsumer;
import java.util.function.Predicate;
import javax.swing.AbstractCellEditor;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableCellEditor;

public class ResponseFileDownloadSupport {

    public static final Icon BLUE_DOWNLOAD_ICON = new DownloadIcon(16, 16, new Color(13, 110, 253));
    public static final Icon GREEN_PRINT_ICON = new DownloadIcon(16, 16, new Color(25, 135, 84));

    private ResponseFileDownloadSupport() {
    }

    public static DownloadIconCellRenderer createRenderer(
            int processColumnIndex,
            Predicate<String> downloadShownPredicate) {
        return new DownloadIconCellRenderer(
                processColumnIndex, BLUE_DOWNLOAD_ICON, GREEN_PRINT_ICON, downloadShownPredicate);
    }

    public static DownloadIconCellRenderer createRenderer(
            int processColumnIndex,
            Icon defaultIcon,
            Icon secondaryIcon,
            Predicate<String> downloadShownPredicate) {
        return new DownloadIconCellRenderer(
                processColumnIndex, defaultIcon, secondaryIcon, downloadShownPredicate);
    }

    public static DownloadIconCellEditor createEditor(
            int processColumnIndex,
            IntConsumer onRowDownload) {
        return new DownloadIconCellEditor(
                processColumnIndex, BLUE_DOWNLOAD_ICON, GREEN_PRINT_ICON, onRowDownload);
    }

    public static DownloadIconCellEditor createEditor(
            int processColumnIndex,
            Icon defaultIcon,
            Icon secondaryIcon,
            IntConsumer onRowDownload) {
        return new DownloadIconCellEditor(
                processColumnIndex, defaultIcon, secondaryIcon, onRowDownload);
    }

    public static class DownloadIcon implements Icon {

        private final int width;
        private final int height;
        private final Color color;

        public DownloadIcon(int width, int height, Color color) {
            this.width = width;
            this.height = height;
            this.color = color;
        }

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.setStroke(new BasicStroke(2.0f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

            int centerX = x + width / 2;
            int topY = y + 2;
            int arrowTipY = y + height - 6;

            g2.drawLine(centerX, topY, centerX, arrowTipY);
            g2.drawLine(centerX - 4, arrowTipY - 3, centerX, arrowTipY);
            g2.drawLine(centerX + 4, arrowTipY - 3, centerX, arrowTipY);

            int trayY = y + height - 2;
            g2.drawLine(x + 2, trayY - 2, x + 2, trayY);
            g2.drawLine(x + 2, trayY, x + width - 2, trayY);
            g2.drawLine(x + width - 2, trayY, x + width - 2, trayY - 2);

            g2.dispose();
        }

        @Override
        public int getIconWidth() {
            return width;
        }

        @Override
        public int getIconHeight() {
            return height;
        }
    }

    public static class DownloadIconCellRenderer extends DefaultTableCellRenderer {

        private final JButton button = new JButton();
        private final int processColumnIndex;
        private final Icon defaultIcon;
        private final Icon secondaryIcon;
        private final Predicate<String> downloadShownPredicate;

        public DownloadIconCellRenderer(
                int processColumnIndex,
                Icon defaultIcon,
                Icon secondaryIcon,
                Predicate<String> downloadShownPredicate) {
            this.processColumnIndex = processColumnIndex;
            this.defaultIcon = defaultIcon;
            this.secondaryIcon = secondaryIcon;
            this.downloadShownPredicate = downloadShownPredicate;

            button.setFocusPainted(false);
            button.setContentAreaFilled(false);
            button.setBorderPainted(false);
            button.setHorizontalAlignment(SwingConstants.CENTER);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            String processName = String.valueOf(table.getValueAt(row, processColumnIndex));
            if (!downloadShownPredicate.test(processName)) {
                JLabel emptyLabel = new JLabel("", SwingConstants.CENTER);
                emptyLabel.setOpaque(true);
                emptyLabel.setBackground(isSelected ? table.getSelectionBackground() : Color.WHITE);
                return emptyLabel;
            }

            boolean isPrdOrSts = "PRD".equals(processName) || "STS".equals(processName);
            button.setIcon(isPrdOrSts ? secondaryIcon : defaultIcon);
            button.setToolTipText("Download " + processName);
            button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            return button;
        }
    }

    public static class DownloadIconCellEditor extends AbstractCellEditor implements TableCellEditor {

        private final JButton button = new JButton();
        private final int processColumnIndex;
        private final Icon defaultIcon;
        private final Icon secondaryIcon;
        private final IntConsumer onRowDownload;
        private int currentRow = -1;

        public DownloadIconCellEditor(
                int processColumnIndex,
                Icon defaultIcon,
                Icon secondaryIcon,
                IntConsumer onRowDownload) {
            this.processColumnIndex = processColumnIndex;
            this.defaultIcon = defaultIcon;
            this.secondaryIcon = secondaryIcon;
            this.onRowDownload = onRowDownload;

            button.setFocusPainted(false);
            button.setContentAreaFilled(false);
            button.setBorderPainted(false);
            button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            button.addActionListener(e -> {
                int rowToHandle = currentRow;
                fireEditingStopped();
                SwingUtilities.invokeLater(() -> onRowDownload.accept(rowToHandle));
            });
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value,
                boolean isSelected, int row, int column) {
            currentRow = row;
            String processName = String.valueOf(table.getValueAt(row, processColumnIndex));
            boolean isPrdOrSts = "PRD".equals(processName) || "STS".equals(processName);
            button.setIcon(isPrdOrSts ? secondaryIcon : defaultIcon);
            button.setToolTipText("Download " + processName);
            return button;
        }

        @Override
        public Object getCellEditorValue() {
            return Boolean.TRUE;
        }
    }

    public static class BatchItem {

        private final int id;
        private final String batchNo;

        public BatchItem(int id, String batchNo) {
            this.id = id;
            this.batchNo = batchNo;
        }

        public int getId() {
            return id;
        }

        public String getBatchNo() {
            return batchNo;
        }

        @Override
        public String toString() {
            return batchNo;
        }
    }
}