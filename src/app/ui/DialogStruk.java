package app.ui;

import app.model.Ticket;
import app.model.Transaction;
import app.util.DateTimeUtil;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class DialogStruk extends JDialog {

    public DialogStruk(Window parent, Transaction trx, List<Ticket> tickets) {
        super(parent, "Preview Struk", ModalityType.APPLICATION_MODAL);
        setSize(400, 600);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        JTextArea txtArea = new JTextArea();
        txtArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txtArea.setEditable(false);
        txtArea.setMargin(new Insets(20, 20, 20, 20));
        
        StringBuilder sb = new StringBuilder();
        String line = "--------------------------------------\n";
        String doubleLine = "======================================\n";
        
        sb.append("\n");
        sb.append("         BUKTI PEMBELIAN TIKET        \n");
        sb.append("      AZURELINE EVENT HELPER V67      \n");
        sb.append("\n");
        sb.append("No. Trx : ").append(trx.getKodeTransaksi()).append("\n");
        sb.append("Waktu   : ").append(DateTimeUtil.TIMESTAMP_FMT.format(trx.getWaktuTransaksi())).append("\n");
        sb.append("Petugas : ").append(trx.getNamaPetugas() != null ? trx.getNamaPetugas() : "-").append("\n");
        sb.append(line);
        sb.append("Event   : ").append(trx.getNamaEvent()).append("\n");
        sb.append("Pembeli : ").append(trx.getNamaPembeli()).append("\n");
        sb.append(doubleLine);
        sb.append("DETAIL TIKET\n");
        
        if (!tickets.isEmpty()) {
            Ticket sample = tickets.get(0);
            sb.append("Kategori : ").append(sample.getNamaKategori()).append("\n");
            sb.append("Qty      : ").append(tickets.size()).append("\n");
            
            double hargaSatuan = (tickets.size() > 0) ? trx.getTotalHarga() / tickets.size() : 0;
            sb.append("Harga    : Rp ").append(String.format("%,.0f", hargaSatuan)).append("\n");
        }
        
        sb.append(line);
        sb.append("KODE BOOKING:\n");
        for (int i = 0; i < tickets.size(); i++) {
            sb.append((i + 1)).append(". ").append(tickets.get(i).getKodeBooking()).append("\n");
        }
        sb.append(line);
        sb.append("TOTAL BAYAR : Rp ").append(String.format("%,.0f", trx.getTotalHarga())).append("\n");
        sb.append(doubleLine);
        sb.append("\n");
        sb.append("    Simpan struk ini sebagai bukti.   \n");
        sb.append("      Tunjukkan saat check-in.        \n");
        sb.append("\n");
        
        txtArea.setText(sb.toString());
        
        add(new JScrollPane(txtArea), BorderLayout.CENTER);
        
        JButton btnClose = new JButton("Tutup / Print (Simulasi)");
        btnClose.addActionListener(e -> dispose());
        add(btnClose, BorderLayout.SOUTH);
    }
}