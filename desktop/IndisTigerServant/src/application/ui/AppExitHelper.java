package application.ui;


import application.common.Common;
import application.services.LoginService;
import javax.swing.*;

public class AppExitHelper {

    public static void confirmAndExit(JFrame parentFrame, Runnable onExitTask) {
        int choice = JOptionPane.showConfirmDialog(
                parentFrame,
                "Are you sure you want to close the application?",
                "Confirm Exit",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (choice == JOptionPane.YES_OPTION) {
            if (Common.userId != null) {
                        new LoginService().recordLogout(Common.userId, Common.loginHistoryId);
                        Common.loginHistoryId = null;
                    }
            
            if (onExitTask != null) {
                onExitTask.run(); // e.g., stop threads or save state
            }
            parentFrame.dispose();
            System.exit(0);
        }
    }
}