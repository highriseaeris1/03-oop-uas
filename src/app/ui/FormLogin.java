package app.ui;

import app.model.User;
import app.service.AuthService;
import app.ui.components.MessageDialog;
import javax.swing.*;
import java.awt.*;

public class FormLogin extends JFrame {
    
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin, btnExit, btnConfig;
    private AuthService authService;
    
    public FormLogin() {
        authService = new AuthService();
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Login - Sistem Tiket Konser");
        setSize(350, 280);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(240, 248, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JLabel lblTitle = new JLabel("Login System");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(lblTitle, gbc);
        
        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1; panel.add(new JLabel("Username:"), gbc);
        txtUsername = new JTextField(15);
        gbc.gridx = 1; gbc.gridy = 1; panel.add(txtUsername, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2; panel.add(new JLabel("Password:"), gbc);
        txtPassword = new JPasswordField(15);
        gbc.gridx = 1; gbc.gridy = 2; panel.add(txtPassword, gbc);
        
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnPanel.setOpaque(false);
        
        btnConfig = new JButton("⚙"); // Tombol Config Kecil
        btnConfig.setToolTipText("Konfigurasi Database");
        btnExit = new JButton("Keluar");
        btnLogin = new JButton("Login");
        
        btnPanel.add(btnConfig);
        btnPanel.add(btnExit);
        btnPanel.add(btnLogin);
        
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        panel.add(btnPanel, gbc);
        
        add(panel);
        
        btnLogin.addActionListener(e -> handleLogin());
        btnExit.addActionListener(e -> System.exit(0));
        
        btnConfig.addActionListener(e -> new FormKonfigurasiDB().setVisible(true));
        
        getRootPane().setDefaultButton(btnLogin);
    }
    
    private void handleLogin() {
        String username = txtUsername.getText();
        String password = new String(txtPassword.getPassword());
        
        if (username.isEmpty() || password.isEmpty()) {
            MessageDialog.showWarning(this, "Username dan Password harus diisi!");
            return;
        }
        
        try {
            User user = authService.login(username, password);
            if (user != null) {
                MessageDialog.showInfo(this, "Login Berhasil! \nSelamat datang, " + user.getUsername());
                new FormDashboard(user).setVisible(true);
                this.dispose();
            } else {
                MessageDialog.showError(this, "Username atau Password salah!");
            }
        } catch (Exception ex) {
            MessageDialog.showError(this, "Terjadi kesalahan database/koneksi: " + ex.getMessage());
        }
    }
}