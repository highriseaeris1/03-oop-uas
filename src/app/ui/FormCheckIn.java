package app.ui;

import app.model.Ticket;
import app.model.User;
import app.service.CheckInService;
import javax.swing.*;
import java.awt.*;

public class FormCheckIn extends JFrame {
    
    private JTextField txtKode;
    private JTextArea txtInfo;
    private JButton btnValidasi;
    private User currentUser;
    private CheckInService service = new CheckInService();
    private Ticket currentTicket = null;

    public FormCheckIn(User user) {
        this.currentUser = user;
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Sistem Check-in Tiket");
        setSize(600, 450); // Agak diperlebar
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setBorder(BorderFactory.createTitledBorder("Scan / Input Data"));
        
        searchPanel.add(new JLabel("Kode Booking / TRX / Nama:"));
        
        txtKode = new JTextField(25);
        txtKode.setFont(new Font("SansSerif", Font.PLAIN, 14));
        txtKode.addActionListener(e -> cariTiket()); // Enter key action
        searchPanel.add(txtKode);
        
        JButton btnCari = new JButton("Cari Tiket");
        btnCari.addActionListener(e -> cariTiket());
        searchPanel.add(btnCari);
        
        add(searchPanel, BorderLayout.NORTH);
        
        txtInfo = new JTextArea();
        txtInfo.setEditable(false);
        txtInfo.setFont(new Font("Monospaced", Font.BOLD, 14));
        txtInfo.setMargin(new Insets(20,20,20,20));
        add(new JScrollPane(txtInfo), BorderLayout.CENTER);
        
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        actionPanel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        
        btnValidasi = new JButton("VALIDASI CHECK-IN (MASUK)");
        btnValidasi.setFont(new Font("Arial", Font.BOLD, 16));
        btnValidasi.setBackground(new Color(0, 128, 0));
        btnValidasi.setForeground(Color.WHITE);
        btnValidasi.setPreferredSize(new Dimension(300, 50));
        btnValidasi.setEnabled(false);
        btnValidasi.addActionListener(e -> prosesCheckIn());
        
        actionPanel.add(btnValidasi);
        add(actionPanel, BorderLayout.SOUTH);
    }
    
    private void cariTiket() {
        String kode = txtKode.getText().trim();
        if(kode.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Input tidak boleh kosong!");
            return;
        }
        
        currentTicket = service.findTicket(kode);
        if(currentTicket != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("========= DATA TIKET DITEMUKAN =========\n\n");
            sb.append("Event        : ").append(currentTicket.getNamaEvent()).append("\n");
            sb.append("Kategori     : ").append(currentTicket.getNamaKategori()).append("\n");
            sb.append("Kode Booking : ").append(currentTicket.getKodeBooking()).append("\n");
            sb.append("Nama Pemilik : ").append(currentTicket.getNamaPembeli()).append("\n");
            sb.append("\n----------------------------------------\n");
            sb.append("STATUS SAAT INI: ").append(currentTicket.getStatus()).append("\n");
            
            txtInfo.setText(sb.toString());
            
            if("TERJUAL".equals(currentTicket.getStatus())) {
                txtInfo.setBackground(new Color(220, 255, 220)); // Hijau muda
                txtInfo.append("\n>> TIKET VALID. SILAKAN CHECK-IN <<");
                btnValidasi.setEnabled(true);
                btnValidasi.setText("VALIDASI CHECK-IN (MASUK)");
                btnValidasi.setBackground(new Color(0, 128, 0)); // Hijau
            } else {
                txtInfo.setBackground(new Color(255, 220, 220)); // Merah muda
                txtInfo.append("\n>> PERINGATAN: TIKET SUDAH DIGUNAKAN <<");
                btnValidasi.setEnabled(false);
                btnValidasi.setText("SUDAH CHECK-IN");
                btnValidasi.setBackground(Color.GRAY);
            }
        } else {
            txtInfo.setText("\n\n      DATA TIDAK DITEMUKAN!      \n\n  Periksa kembali Kode atau Nama.");
            txtInfo.setBackground(new Color(240, 240, 240));
            btnValidasi.setEnabled(false);
            currentTicket = null;
        }
    }
    
    private void prosesCheckIn() {
        if(currentTicket != null) {
            String result = service.processCheckIn(currentTicket, currentUser.getUserId());
            
            // Feedback visual tanpa popup blocking jika sukses, agar cepat
            if (result.contains("SUKSES")) {
                JOptionPane.showMessageDialog(this, "Check-in BERHASIL!\nSilakan masuk.");
                txtKode.setText("");
                txtInfo.setText("");
                txtInfo.setBackground(Color.WHITE);
                btnValidasi.setEnabled(false);
                txtKode.requestFocus(); // Fokus balik ke input
                currentTicket = null;
            } else {
                JOptionPane.showMessageDialog(this, result, "Gagal", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}