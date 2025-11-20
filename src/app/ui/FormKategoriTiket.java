package app.ui;

import app.dao.EventDAO;
import app.model.Event; 
import app.model.TicketCategory;
import app.service.TicketCategoryService;
import app.ui.components.TableModelKategoriTiket;
import app.util.InputValidator;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class FormKategoriTiket extends JFrame {
    private JComboBox<Event> cmbEvent;
    private JTextField txtNama, txtKuota, txtHarga;
    private JTable table;
    private TableModelKategoriTiket tableModel;
    private TicketCategoryService service;
    private EventDAO eventDAO;
    private int selectedId = -1;

    public FormKategoriTiket() {
        service = new TicketCategoryService();
        eventDAO = new EventDAO();
        initComponents();
        loadEvents();
    }

    private void initComponents() {
        setTitle("Manajemen Kategori Tiket");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        topPanel.add(new JLabel("Pilih Event:"));
        
        cmbEvent = new JComboBox<>();
        cmbEvent.setPreferredSize(new Dimension(250, 25));
        cmbEvent.addActionListener(e -> loadData());
        topPanel.add(cmbEvent);
        
        add(topPanel, BorderLayout.NORTH);

        tableModel = new TableModelKategoriTiket(java.util.Collections.emptyList());
        table = new JTable(tableModel);
        table.setRowHeight(25);
        
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                fillForm(tableModel.getCategoryAt(table.getSelectedRow()));
            }
        });
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("Input / Edit Kategori"));

        formPanel.add(new JLabel("Nama Kategori:"));
        txtNama = new JTextField();
        formPanel.add(txtNama);

        formPanel.add(new JLabel("Kuota Total:"));
        txtKuota = new JTextField();
        formPanel.add(txtKuota);

        formPanel.add(new JLabel("Harga (Rp):"));
        txtHarga = new JTextField();
        formPanel.add(txtHarga);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnSimpan = new JButton("Simpan");
        JButton btnHapus = new JButton("Hapus");
        JButton btnReset = new JButton("Reset Form");

        btnSimpan.addActionListener(e -> simpan());
        btnHapus.addActionListener(e -> hapus());
        btnReset.addActionListener(e -> resetForm());

        btnPanel.add(btnReset);
        btnPanel.add(btnHapus);
        btnPanel.add(btnSimpan);

        bottomPanel.add(formPanel, BorderLayout.CENTER);
        bottomPanel.add(btnPanel, BorderLayout.SOUTH);
        
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void loadEvents() {
        List<Event> events = eventDAO.getAllEvents();
        cmbEvent.removeAllItems();
        for (Event ev : events) {
            cmbEvent.addItem(ev);
        }
    }

    private void loadData() {
        Event selected = (Event) cmbEvent.getSelectedItem();
        if (selected != null) {
            tableModel.setList(service.getByEvent(selected.getEventId()));
        } else {
            tableModel.setList(java.util.Collections.emptyList());
        }
        resetForm();
    }

    private void fillForm(TicketCategory c) {
        selectedId = c.getCategoryId();
        txtNama.setText(c.getNamaKategori());
        txtKuota.setText(String.valueOf(c.getKuotaTotal()));
        txtHarga.setText(String.valueOf((int) c.getHarga()));
    }

    private void resetForm() {
        selectedId = -1;
        txtNama.setText("");
        txtKuota.setText("");
        txtHarga.setText("");
        table.clearSelection();
    }

    private void simpan() {
        Event selectedEvent = (Event) cmbEvent.getSelectedItem();
        if (selectedEvent == null) {
            JOptionPane.showMessageDialog(this, "Silakan pilih Event terlebih dahulu!");
            return;
        }

        if (!InputValidator.isNotEmpty(txtNama.getText(), txtKuota.getText(), txtHarga.getText())) {
            JOptionPane.showMessageDialog(this, "Semua field harus diisi!");
            return;
        }

        if (!InputValidator.isInteger(txtKuota.getText())) {
            JOptionPane.showMessageDialog(this, "Kuota harus berupa angka bulat!");
            return;
        }
        
        if (!InputValidator.isNumeric(txtHarga.getText())) {
            JOptionPane.showMessageDialog(this, "Harga harus berupa angka!");
            return;
        }

        try {
            String nama = txtNama.getText();
            int kuota = Integer.parseInt(txtKuota.getText());
            double harga = Double.parseDouble(txtHarga.getText());

            TicketCategory cat = new TicketCategory();
            cat.setCategoryId(selectedId);
            cat.setEventId(selectedEvent.getEventId());
            cat.setNamaKategori(nama);
            cat.setKuotaTotal(kuota);
            cat.setHarga(harga);
            
            boolean success;
            if (selectedId == -1) {
                success = service.createCategory(cat);
            } else {
                success = service.updateCategory(cat);
            }

            if (success) {
                JOptionPane.showMessageDialog(this, "Data berhasil disimpan");
                loadData();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menyimpan (Cek validasi logika bisnis)");
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void hapus() {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(this, "Pilih kategori yang ingin dihapus dari tabel.");
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Hapus kategori ini? Data tiket terkait mungkin akan error jika tidak ditangani DB.", 
            "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
            
        if (confirm == JOptionPane.YES_OPTION) {
            if(service.deleteCategory(selectedId)) {
                JOptionPane.showMessageDialog(this, "Data dihapus.");
                loadData();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menghapus (Mungkin sudah ada tiket terjual di kategori ini).");
            }
        }
    }
}