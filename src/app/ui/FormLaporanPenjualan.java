package app.ui;

import app.model.Event;
import app.model.LaporanItem;
import app.service.EventService;
import app.service.LaporanService;
import app.ui.components.TableModelLaporan;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class FormLaporanPenjualan extends JFrame {
    
    private JComboBox<Event> cmbEvent;
    private JTable table;
    private TableModelLaporan tableModel;
    private JLabel lblGrandTotal;
    private JLabel lblTotalQty;
    
    private EventService eventService;
    private LaporanService laporanService;

    public FormLaporanPenjualan() {
        eventService = new EventService();
        laporanService = new LaporanService();
        initComponents();
        loadEvents();
    }

    private void initComponents() {
        setTitle("Laporan Penjualan Tiket");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        topPanel.setBorder(BorderFactory.createTitledBorder("Filter Laporan"));
        
        topPanel.add(new JLabel("Pilih Event:"));
        cmbEvent = new JComboBox<>();
        cmbEvent.setPreferredSize(new Dimension(250, 25));
        topPanel.add(cmbEvent);
        
        JButton btnTampilkan = new JButton("Tampilkan Laporan");
        btnTampilkan.addActionListener(e -> loadReportData());
        topPanel.add(btnTampilkan);
        
        JButton btnExport = new JButton("Export / Cetak");
        btnExport.addActionListener(e -> showExportPreview());
        topPanel.add(btnExport);
        
        add(topPanel, BorderLayout.NORTH);

        tableModel = new TableModelLaporan(java.util.Collections.emptyList());
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new GridLayout(1, 2));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        bottomPanel.setBackground(new Color(240, 240, 240));

        lblTotalQty = new JLabel("Total Tiket Terjual: 0");
        lblTotalQty.setFont(new Font("Arial", Font.BOLD, 14));
        
        lblGrandTotal = new JLabel("Total Pendapatan: Rp 0");
        lblGrandTotal.setFont(new Font("Arial", Font.BOLD, 16));
        lblGrandTotal.setHorizontalAlignment(SwingConstants.RIGHT);
        lblGrandTotal.setForeground(new Color(0, 100, 0)); 

        bottomPanel.add(lblTotalQty);
        bottomPanel.add(lblGrandTotal);
        
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void loadEvents() {
        List<Event> events = eventService.getAllEvents();
        cmbEvent.removeAllItems();
        for (Event e : events) {
            cmbEvent.addItem(e);
        }
    }

    private void loadReportData() {
        Event selected = (Event) cmbEvent.getSelectedItem();
        if (selected == null) return;

        List<LaporanItem> data = laporanService.getLaporanPenjualan(selected.getEventId());
        tableModel.setList(data);
        
        calculateSummary(data);
    }
    
    private void calculateSummary(List<LaporanItem> data) {
        int totalQty = 0;
        double grandTotal = 0;
        
        for (LaporanItem item : data) {
            totalQty += item.getQty();
            grandTotal += item.getTotalHarga();
        }
        
        lblTotalQty.setText("Total Tiket Terjual: " + totalQty);
        lblGrandTotal.setText("Total Pendapatan: Rp " + String.format("%,.0f", grandTotal));
    }
    
    private void showExportPreview() {
        Event selected = (Event) cmbEvent.getSelectedItem();
        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Pilih event dulu dan tampilkan data.");
            return;
        }
        
        List<LaporanItem> data = laporanService.getLaporanPenjualan(selected.getEventId());
        
        if (data.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tidak ada data untuk dicetak.");
            return;
        }
        
        new DialogLaporanPreview(this, selected.getNama(), data).setVisible(true);
    }
}