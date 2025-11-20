package app.ui;

import app.model.User;
import javax.swing.*;
import java.awt.*;

public class FormDashboard extends JFrame {
    
    private User currentUser;

    public FormDashboard(User user) {
        this.currentUser = user;
        initComponents();
    }

    private void initComponents() {
        setTitle("Dashboard - Sistem Tiket Konser");
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Full screen
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(70, 130, 180)); // Steel Blue
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel lblWelcome = new JLabel("Hey there, " + currentUser.getUsername() + 
                                       "! [" + currentUser.getRole() + "]");
        lblWelcome.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblWelcome.setForeground(Color.WHITE);
        
        JButton btnLogout = new JButton("Logout");
        btnLogout.setFont(new Font("SansSerif", Font.PLAIN, 14));
        btnLogout.setFocusPainted(false);
        btnLogout.addActionListener(e -> logout());

        headerPanel.add(lblWelcome, BorderLayout.WEST);
        headerPanel.add(btnLogout, BorderLayout.EAST);
        add(headerPanel, BorderLayout.NORTH);

        JPanel menuPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15); // Jarak antar tombol
        gbc.fill = GridBagConstraints.BOTH;
        
        boolean isAdmin = "ADMIN".equals(currentUser.getRole());
        boolean isPenjual = "PENJUAL".equals(currentUser.getRole()) || isAdmin;
        boolean isCheckin = "CHECKIN".equals(currentUser.getRole()) || isAdmin;

        if (isAdmin) {
            gbc.gridx = 0; gbc.gridy = 0;
            menuPanel.add(createMenuButton("Manajemen Event", "Kelola Data Acara",
                e -> new FormEvent().setVisible(true)), gbc);
            
            gbc.gridx = 1; gbc.gridy = 0;
            menuPanel.add(createMenuButton("Kategori Tiket", "Atur Harga & Kuota",
                e -> new FormKategoriTiket().setVisible(true)), gbc);

            gbc.gridx = 2; gbc.gridy = 0;
            menuPanel.add(createMenuButton("Kelola User", "Akun Panitia",
                e -> new FormUser().setVisible(true)), gbc);
        }

        if (isPenjual) {
            gbc.gridx = 0; gbc.gridy = 1;
            menuPanel.add(createMenuButton("Penjualan Tiket", "Transaksi Baru",
                e -> new FormPenjualan(currentUser).setVisible(true)), gbc);
            
            gbc.gridx = 1; gbc.gridy = 1;
            menuPanel.add(createMenuButton("Riwayat Transaksi", "Cari & Cetak Struk",
                e -> new FormRiwayatTransaksi().setVisible(true)), gbc);
        }

        if (isCheckin) {
            gbc.gridx = 2; gbc.gridy = 1;
            menuPanel.add(createMenuButton("Check-in Tiket", "Validasi Masuk",
                e -> new FormCheckIn(currentUser).setVisible(true)), gbc);
        }

        if (isAdmin) {
            gbc.gridx = 0; gbc.gridy = 2;
            menuPanel.add(createMenuButton("Laporan Penjualan", "Rekap Keuangan",
                e -> new FormLaporanPenjualan().setVisible(true)), gbc);
            
            gbc.gridx = 1; gbc.gridy = 2;
            menuPanel.add(createMenuButton("Laporan Kehadiran", "Log Check-in",
                e -> new FormLaporanCheckIn().setVisible(true)), gbc);
        }
        
        add(new JScrollPane(menuPanel), BorderLayout.CENTER);
        
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        footerPanel.add(new JLabel("Sistem Tiket Konser v67 - [REDACTED], Deandra, Ibnu - UNSIKA"));
        footerPanel.setBorder(BorderFactory.createEmptyBorder(5,0,5,0));
        add(footerPanel, BorderLayout.SOUTH);
    }

    private JButton createMenuButton(String title, String subtitle, java.awt.event.ActionListener action) {
        JButton btn = new JButton();
        btn.setLayout(new BorderLayout());
        btn.setPreferredSize(new Dimension(220, 100));
        
        JLabel lblTitle = new JLabel(title, SwingConstants.CENTER);
        lblTitle.setFont(new Font("SansSerif", Font.BOLD, 15));
        
        JLabel lblSubtitle = new JLabel(subtitle, SwingConstants.CENTER);
        lblSubtitle.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblSubtitle.setForeground(Color.GRAY);
        
        btn.add(lblTitle, BorderLayout.CENTER);
        btn.add(lblSubtitle, BorderLayout.SOUTH);
        
        btn.addActionListener(action);
        return btn;
    }

    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Yakin ingin logout?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
            
        if (confirm == JOptionPane.YES_OPTION) {
            this.dispose();
            new FormLogin().setVisible(true);
        }
    }
}