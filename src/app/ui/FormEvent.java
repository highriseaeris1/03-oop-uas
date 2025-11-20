package app.ui;

import app.model.Event; 
import app.service.EventService;
import app.ui.components.MessageDialog;
import app.ui.components.TableModelEvent;
import app.util.DateTimeUtil;
import app.util.InputValidator;

import javax.swing.*;
import java.awt.*;
import java.util.Date;

public class FormEvent extends JFrame {
    private JTextField txtNama, txtTanggal, txtLokasi;
    private JComboBox<String> cmbStatus;
    private JTable table;
    private TableModelEvent tableModel;
    private EventService service;
    private int selectedId = -1;

    public FormEvent() {
        service = new EventService();
        initComponents();
        loadData();
    }

    private void initComponents() {
        setTitle("Manajemen Event");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Form Data Event"));
        
        formPanel.add(new JLabel("Nama Event:"));
        txtNama = new JTextField();
        formPanel.add(txtNama);
        
        formPanel.add(new JLabel("Tanggal (dd-MM-yyyy):"));
        txtTanggal = new JTextField(); 
        formPanel.add(txtTanggal);
        
        formPanel.add(new JLabel("Lokasi:"));
        txtLokasi = new JTextField();
        formPanel.add(txtLokasi);
        
        formPanel.add(new JLabel("Status:"));
        cmbStatus = new JComboBox<>(new String[]{"DRAFT", "AKTIF", "SELESAI"});
        formPanel.add(cmbStatus);
        
        JPanel btnPanel = new JPanel(new FlowLayout());
        JButton btnSimpan = new JButton("Simpan");
        JButton btnHapus = new JButton("Hapus");
        JButton btnReset = new JButton("Reset");
        
        btnSimpan.addActionListener(e -> simpan());
        btnHapus.addActionListener(e -> hapus());
        btnReset.addActionListener(e -> resetForm());
        
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(btnPanel, BorderLayout.SOUTH);
        topPanel.add(btnPanel, BorderLayout.SOUTH);
        
        btnPanel.add(btnSimpan);
        btnPanel.add(btnHapus);
        btnPanel.add(btnReset);
        
        add(topPanel, BorderLayout.NORTH);

        tableModel = new TableModelEvent(java.util.Collections.emptyList());
        table = new JTable(tableModel);
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                fillForm(tableModel.getEventAt(table.getSelectedRow()));
            }
        });
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    private void loadData() {
        tableModel.setList(service.getAllEvents());
    }

    private void fillForm(Event e) {
        selectedId = e.getEventId();
        txtNama.setText(e.getNama());
        txtLokasi.setText(e.getLokasi());
        txtTanggal.setText(DateTimeUtil.dateToUiString(e.getTanggal()));
        cmbStatus.setSelectedItem(e.getStatus());
    }

    private void resetForm() {
        selectedId = -1;
        txtNama.setText("");
        txtLokasi.setText("");
        txtTanggal.setText("");
        cmbStatus.setSelectedIndex(0);
        table.clearSelection();
    }

    private void simpan() {
        if (!InputValidator.isNotEmpty(txtNama.getText(), txtTanggal.getText(), txtLokasi.getText())) {
            MessageDialog.showWarning(this, "Semua field harus diisi!");
            return;
        }

        try {
            String nama = txtNama.getText();
            String lokasi = txtLokasi.getText();
            Date tgl = DateTimeUtil.parseDate(txtTanggal.getText());
            String status = (String) cmbStatus.getSelectedItem();
            
            if (tgl == null) {
                MessageDialog.showWarning(this, "Format tanggal salah! Gunakan dd-MM-yyyy");
                return;
            }

            Event ev = new Event(selectedId, nama, tgl, lokasi, status);
            
            boolean success;
            if (selectedId == -1) {
                success = service.createEvent(ev);
            } else {
                success = service.updateEvent(ev);
            }

            if (success) {
                MessageDialog.showInfo(this, "Data berhasil disimpan");
                loadData();
                resetForm();
            } else {
                MessageDialog.showError(this, "Gagal menyimpan data");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            MessageDialog.showError(this, "Error: " + ex.getMessage());
        }
    }

    private void hapus() {
        if (selectedId == -1) {
            MessageDialog.showWarning(this, "Pilih data terlebih dahulu");
            return;
        }
        if (MessageDialog.showConfirm(this, "Hapus event ini?")) {
            if (service.deleteEvent(selectedId)) {
                loadData();
                resetForm();
            } else {
                MessageDialog.showError(this, "Gagal hapus (Mungkin ada data tiket terkait)");
            }
        }
    }
}