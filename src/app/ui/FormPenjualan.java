package app.ui;

import app.model.Event; 

import app.model.Buyer;
import app.model.TicketCategory;
import app.model.User;
import app.model.Transaction;
import app.model.Ticket;

import app.dao.TicketDAO;
import app.dao.TransactionDAO;

import app.service.EventService;
import app.service.PenjualanService;
import app.service.TicketCategoryService;

import app.ui.components.MessageDialog;
import app.util.InputValidator;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class FormPenjualan extends JFrame {
    
    private JComboBox<Event> cmbEvent;
    private JComboBox<TicketCategory> cmbCategory;
    private JTextField txtNama, txtIdentitas, txtHp, txtQty;
    private JLabel lblHarga, lblSisaKuota, lblTotal;
    private User currentUser;
    
    private EventService eventService = new EventService();
    private TicketCategoryService catService = new TicketCategoryService();
    private PenjualanService penjualanService = new PenjualanService();
    private TransactionDAO trxDAO = new TransactionDAO();
    private TicketDAO ticketDAO = new TicketDAO();

    public FormPenjualan(User user) {
        this.currentUser = user;
        initComponents();
        loadEvents();
    }
    
    private void initComponents() {
        setTitle("Penjualan Tiket");
        setSize(600, 550);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        
        JPanel mainPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        mainPanel.add(new JLabel("Pilih Event:"));
        cmbEvent = new JComboBox<>();
        cmbEvent.addActionListener(e -> loadCategories());
        mainPanel.add(cmbEvent);
        
        mainPanel.add(new JLabel("Pilih Kategori:"));
        cmbCategory = new JComboBox<>();
        cmbCategory.addActionListener(e -> updateInfoKategori());
        mainPanel.add(cmbCategory);
        
        mainPanel.add(new JLabel("Harga Satuan:"));
        lblHarga = new JLabel("Rp 0");
        mainPanel.add(lblHarga);
        
        mainPanel.add(new JLabel("Sisa Kuota:"));
        lblSisaKuota = new JLabel("0");
        mainPanel.add(lblSisaKuota);
        
        mainPanel.add(new JLabel("--- DATA PEMBELI ---"));
        mainPanel.add(new JLabel("")); // Spacer
        
        mainPanel.add(new JLabel("Nama Lengkap:"));
        txtNama = new JTextField();
        mainPanel.add(txtNama);
        
        mainPanel.add(new JLabel("No Identitas (NIK):"));
        txtIdentitas = new JTextField();
        mainPanel.add(txtIdentitas);
        
        mainPanel.add(new JLabel("No HP:"));
        txtHp = new JTextField();
        mainPanel.add(txtHp);
        
        mainPanel.add(new JLabel("Jumlah Tiket:"));
        txtQty = new JTextField("1");
        mainPanel.add(txtQty);
        
        JButton btnHitung = new JButton("Hitung Total");
        btnHitung.addActionListener(e -> hitungTotal());
        mainPanel.add(btnHitung);
        
        lblTotal = new JLabel("Total: Rp 0");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 16));
        mainPanel.add(lblTotal);
        
        add(mainPanel, BorderLayout.CENTER);
        
        JPanel btnPanel = new JPanel();
        JButton btnSimpan = new JButton("PROSES TRANSAKSI");
        btnSimpan.setBackground(new Color(50, 205, 50)); // Lime Green
        btnSimpan.setForeground(Color.BLACK);
        btnSimpan.addActionListener(e -> prosesTransaksi());
        
        JButton btnBatal = new JButton("Batal");
        btnBatal.addActionListener(e -> this.dispose());
        
        btnPanel.add(btnSimpan);
        btnPanel.add(btnBatal);
        add(btnPanel, BorderLayout.SOUTH);
    }
    
    private void loadEvents() {
        List<Event> events = eventService.getAllEvents();
        cmbEvent.removeAllItems();
        for(Event e : events) {
            if("AKTIF".equals(e.getStatus())) {
                cmbEvent.addItem(e);
            }
        }
    }
    
    private void loadCategories() {
        Event e = (Event) cmbEvent.getSelectedItem();
        cmbCategory.removeAllItems();
        if(e != null) {
            List<TicketCategory> cats = catService.getByEvent(e.getEventId());
            for(TicketCategory c : cats) {
                cmbCategory.addItem(c);
            }
        }
    }
    
    private void updateInfoKategori() {
        TicketCategory c = (TicketCategory) cmbCategory.getSelectedItem();
        if(c != null) {
            lblHarga.setText("Rp " + String.format("%,.0f", c.getHarga()));
            lblSisaKuota.setText(String.valueOf(c.getSisaKuota()));
        }
    }
    
    private void hitungTotal() {
        if (!InputValidator.isInteger(txtQty.getText())) {
             lblTotal.setText("Input jumlah salah");
             return;
        }
        
        int qty = Integer.parseInt(txtQty.getText());
        TicketCategory c = (TicketCategory) cmbCategory.getSelectedItem();
        if(c != null) {
            double total = qty * c.getHarga();
            lblTotal.setText("Total: Rp " + String.format("%,.0f", total));
        }
    }
    
    private void prosesTransaksi() {
        try {
            Event ev = (Event) cmbEvent.getSelectedItem();
            TicketCategory cat = (TicketCategory) cmbCategory.getSelectedItem();
            
            if(ev == null || cat == null) {
                MessageDialog.showWarning(this, "Pilih Event dan Kategori terlebih dahulu");
                return;
            }
            
            if(!InputValidator.isNotEmpty(txtNama.getText(), txtIdentitas.getText(), txtQty.getText())) {
                MessageDialog.showWarning(this, "Data pembeli dan jumlah tiket wajib diisi");
                return;
            }
            
            if(!InputValidator.isInteger(txtQty.getText())) {
                MessageDialog.showWarning(this, "Jumlah tiket harus angka");
                return;
            }

            int qty = Integer.parseInt(txtQty.getText());
            
            if(qty > cat.getSisaKuota()) {
                MessageDialog.showWarning(this, "Kuota tidak mencukupi! Sisa: " + cat.getSisaKuota());
                return;
            }
            
            Buyer buyer = new Buyer(txtNama.getText(), txtIdentitas.getText(), txtHp.getText());
            
            if(MessageDialog.showConfirm(this, "Total Bayar: " + lblTotal.getText() + "\nLanjutkan proses?")) {
                
                String resultMsg = penjualanService.prosesPenjualan(ev, cat, buyer, qty, currentUser.getUserId());
                MessageDialog.showInfo(this, "Transaksi Berhasil!");
                
                try {
                    if(resultMsg.contains("Kode Transaksi:")) {
                        String kodeTrx = resultMsg.split("Kode Transaksi:")[1].trim();
                        List<Transaction> trxs = trxDAO.search(kodeTrx);
                        if (!trxs.isEmpty()) {
                            Transaction trxBaru = trxs.get(0);
                            List<Ticket> tiketsBaru = ticketDAO.getTicketsByTransactionId(trxBaru.getTransactionId());
                            new DialogStruk(this, trxBaru, tiketsBaru).setVisible(true);
                        }
                    }
                } catch (Exception ex) {
                    System.err.println("Auto-print struk failed: " + ex.getMessage());
                }
                
                // Reset
                txtNama.setText("");
                txtIdentitas.setText("");
                txtHp.setText("");
                txtQty.setText("1");
                loadCategories(); 
            }
            
        } catch (Exception e) {
            MessageDialog.showError(this, "Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}