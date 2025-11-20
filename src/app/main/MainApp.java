package app.main;

import app.ui.FormLogin;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class MainApp {
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            
            new FormLogin().setVisible(true);
        });
    }
}