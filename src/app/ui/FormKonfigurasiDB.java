package app.ui;

import javax.swing.*;
import java.awt.*;

public class FormKonfigurasiDB extends JFrame {
    private JTextField txtHost, txtPort, txtDB, txtUser;
    private JPasswordField txtPass;

    public FormKonfigurasiDB() {
        setTitle("Konfigurasi Database");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        
        panel.add(new JLabel("Host:"));
        txtHost = new JTextField("localhost");
        panel.add(txtHost);
        
        panel.add(new JLabel("Port:"));
        txtPort = new JTextField("3306");
        panel.add(txtPort);
        
        panel.add(new JLabel("Database Name:"));
        txtDB = new JTextField("tiket_konser");
        panel.add(txtDB);
        
        panel.add(new JLabel("User:"));
        txtUser = new JTextField("root");
        panel.add(txtUser);
        
        panel.add(new JLabel("Password:"));
        txtPass = new JPasswordField();
        panel.add(txtPass);
        
        add(panel, BorderLayout.CENTER);
        
        JButton btnSave = new JButton("Simpan (Update db.properties)");
        btnSave.addActionListener(e -> JOptionPane.showMessageDialog(this, "Fitur simpan ke file properties (Opsional)"));
        add(btnSave, BorderLayout.SOUTH);
    }
}