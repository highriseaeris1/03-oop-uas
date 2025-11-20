package app.ui;

import app.dao.TicketDAO;
import app.dao.TransactionDAO;
import app.model.Ticket;
import app.model.Transaction;
import app.ui.components.MessageDialog;
import app.ui.components.TableModelTransaksi;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class FormRiwayatTransaksi extends JFrame {
    
    private JTextField txtCari;
    private JTable table;
    private TableModelTransaksi model;
    private TransactionDAO dao = new TransactionDAO();
    private TicketDAO ticketDAO = new TicketDAO();

    public FormRiwayatTransaksi() {
        initComponents();
        loadData("");
    }

    private void initComponents() {
        setTitle("Riwayat Transaksi");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Cari (Nama/Kode):"));
        txtCari = new JTextField(20);
        JButton btnCari = new JButton("Cari");
        btnCari.addActionListener(e -> loadData(txtCari.getText()));
        top.add(txtCari);
        top.add(btnCari);
        add(top, BorderLayout.NORTH);
        
        model = new TableModelTransaksi(java.util.Collections.emptyList());
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);
        
        JPanel bottom = new JPanel();
        JButton btnCetak = new JButton("Cetak Ulang Struk");
        btnCetak.addActionListener(e -> cetakStruk());
        bottom.add(btnCetak);
        add(bottom, BorderLayout.SOUTH);
    }

    private void loadData(String keyword) {
        List<Transaction> list = dao.search(keyword);
        model.setList(list);
    }
    
    private void cetakStruk() {
        int row = table.getSelectedRow();
        if(row < 0) {
            MessageDialog.showInfo(this, "Pilih transaksi terlebih dahulu.");
            return;
        }
        
        Transaction trx = model.getTransactionAt(row);
        List<Ticket> tickets = ticketDAO.getTicketsByTransactionId(trx.getTransactionId());
        
        new DialogStruk(this, trx, tickets).setVisible(true);
    }
}