package app.ui;

import app.model.LaporanItem;
import app.util.DateTimeUtil;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class DialogLaporanPreview extends JDialog {

    public DialogLaporanPreview(Window parent, String namaEvent, List<LaporanItem> data) {
        super(parent, "Preview Cetak Laporan", ModalityType.APPLICATION_MODAL);
        setSize(850, 600);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        JTextArea txtArea = new JTextArea();
        txtArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txtArea.setEditable(false);
        txtArea.setMargin(new Insets(20, 20, 20, 20));
        
        StringBuilder sb = new StringBuilder();
        String line = "------------------------------------------------------------------------------------------\n";
        
        sb.append("LAPORAN PENJUALAN TIKET\n");
        sb.append("EVENT: ").append(namaEvent).append("\n");
        sb.append("Dicetak pada: ").append(new java.util.Date()).append("\n");
        sb.append("\n");
        sb.append(line);
        sb.append(String.format("| %-16s | %-18s | %-20s | %-12s | %-5s | %-15s |\n", 
                "TANGGAL", "KODE TRX", "PEMBELI", "KATEGORI", "QTY", "TOTAL (IDR)"));
        sb.append(line);
        
        double grandTotal = 0;
        int totalQty = 0;
        
        for (LaporanItem item : data) {
            sb.append(String.format("| %-16s | %-18s | %-20s | %-12s | %-5d | %15s |\n",
                    DateTimeUtil.TIMESTAMP_FMT.format(item.getTanggal()),
                    item.getKodeTransaksi(),
                    truncate(item.getNamaPembeli(), 20),
                    truncate(item.getNamaKategori(), 12),
                    item.getQty(),
                    String.format("%,.0f", item.getTotalHarga())
            ));
            grandTotal += item.getTotalHarga();
            totalQty += item.getQty();
        }
        
        sb.append(line);
        sb.append(String.format("| %57s TOTAL | %-5d | %15s |\n", "", totalQty, String.format("%,.0f", grandTotal)));
        sb.append(line);
        
        txtArea.setText(sb.toString());
        
        add(new JScrollPane(txtArea), BorderLayout.CENTER);
        
        JButton btnClose = new JButton("Tutup");
        btnClose.addActionListener(e -> dispose());
        add(btnClose, BorderLayout.SOUTH);
    }
    
    private String truncate(String str, int width) {
        if (str != null && str.length() > width) {
            return str.substring(0, width - 3) + "...";
        }
        return str == null ? "" : str;
    }
}