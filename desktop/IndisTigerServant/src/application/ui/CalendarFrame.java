package application.ui;


import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.Window;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class CalendarFrame {

    // Define format globally or locally inside the utility method
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");

    // =========================================================================
    // STATIC POPUP CALENDAR DIALOG UTILITY
    // =========================================================================
    public static void openCalendarDialog(Component parentComponent, JTextField targetField) {
        // Safely fetch the parent Window/Frame from the button or panel
        Window parentWindow = SwingUtilities.getWindowAncestor(parentComponent);
        
        JDialog calendarDialog = new JDialog(parentWindow, "Select Date", JDialog.ModalityType.APPLICATION_MODAL);
        calendarDialog.setLayout(new BorderLayout());
        calendarDialog.setSize(320, 280);
        calendarDialog.setLocationRelativeTo(parentWindow);
        calendarDialog.setResizable(false);

        Calendar calendar = Calendar.getInstance();
        try {
            if (!targetField.getText().trim().isEmpty()) {
                calendar.setTime(DATE_FORMAT.parse(targetField.getText().trim()));
            }
        } catch (ParseException ignored) {
        }

        JPanel topNav = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        JButton btnPrevMonth = new JButton("<<");
        JButton btnNextMonth = new JButton(">>");
        JLabel lblMonthYear = new JLabel();
        lblMonthYear.setFont(new Font("Segoe UI", Font.BOLD, 14));

        topNav.add(btnPrevMonth);
        topNav.add(lblMonthYear);
        topNav.add(btnNextMonth);
        calendarDialog.add(topNav, BorderLayout.NORTH);

        JPanel daysPanel = new JPanel(new GridLayout(0, 7, 3, 3));
        daysPanel.setBorder(new EmptyBorder(5, 10, 5, 10));
        calendarDialog.add(daysPanel, BorderLayout.CENTER);

        Runnable updateCalendar = () -> {
            daysPanel.removeAll();
            String[] headers = {"Su", "Mo", "Tu", "We", "Th", "Fr", "Sa"};
            for (String h : headers) {
                JLabel lbl = new JLabel(h, SwingConstants.CENTER);
                lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
                lbl.setForeground(new Color(13, 110, 253));
                daysPanel.add(lbl);
            }

            lblMonthYear.setText(new SimpleDateFormat("MMMM yyyy").format(calendar.getTime()));

            Calendar tempCal = (Calendar) calendar.clone();
            tempCal.set(Calendar.DAY_OF_MONTH, 1);
            int firstDayOfWeek = tempCal.get(Calendar.DAY_OF_WEEK) - 1;
            int maxDays = tempCal.getActualMaximum(Calendar.DAY_OF_MONTH);

            for (int i = 0; i < firstDayOfWeek; i++) {
                daysPanel.add(new JLabel(""));
            }

            for (int day = 1; day <= maxDays; day++) {
                final int selectedDay = day;
                JButton dayButton = new JButton(String.valueOf(day));
                dayButton.setMargin(new Insets(2, 2, 2, 2));
                dayButton.setFont(new Font("Segoe UI", Font.PLAIN, 12));

                dayButton.addActionListener(e -> {
                    calendar.set(Calendar.DAY_OF_MONTH, selectedDay);
                    targetField.setText(DATE_FORMAT.format(calendar.getTime()));
                    calendarDialog.dispose();
                });

                daysPanel.add(dayButton);
            }

            daysPanel.revalidate();
            daysPanel.repaint();
        };

        btnPrevMonth.addActionListener(e -> {
            calendar.add(Calendar.MONTH, -1);
            updateCalendar.run();
        });

        btnNextMonth.addActionListener(e -> {
            calendar.add(Calendar.MONTH, 1);
            updateCalendar.run();
        });

        updateCalendar.run();
        calendarDialog.setVisible(true);
    }
}