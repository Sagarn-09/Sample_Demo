package application.ui;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.Timer;

/**
 *
 * @author sagar
 */
public class AutoCloseMessage {

    public static void showAutoCloseMessage(String title, String message, Integer time) {
        JOptionPane pane = new JOptionPane(message, JOptionPane.INFORMATION_MESSAGE);
        JDialog dialog = pane.createDialog(null, title);
        dialog.setModal(true); // Important: Blocks code until closed

        // Create a timer to close the dialog automatically
        Timer timer = new Timer(time, e -> {
            dialog.dispose();
        });
        timer.setRepeats(false);
        timer.start();

        // Show the dialog. 
        // The code STOPS here and waits for the user to click OK or the Timer to finish.
        dialog.setVisible(true);

        // Stop the timer if the user clicked OK manually (prevents it from running later)
        if (timer.isRunning()) {
            timer.stop();
        }
    }
}
