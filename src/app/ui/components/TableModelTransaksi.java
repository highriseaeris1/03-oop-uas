package app.ui.components;

import app.model.Transaction;
import app.util.DateTimeUtil;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class TableModelTransaksi extends AbstractTableModel {
    private final String[] columns = {"Waktu", "Kode Trx", "Event", "Pembeli", "Total", "Petugas"};
    private List<Transaction> list;

    public TableModelTransaksi(List<Transaction> list) {
        this.list = list;
    }

    @Override
    public int getRowCount() { return list.size(); }
    @Override
    public int getColumnCount() { return columns.length; }
    @Override
    public String getColumnName(int col) { return columns[col]; }

    @Override
    public Object getValueAt(int row, int col) {
        Transaction t = list.get(row);
        switch(col) {
            case 0: return DateTimeUtil.TIMESTAMP_FMT.format(t.getWaktuTransaksi());
            case 1: return t.getKodeTransaksi();
            case 2: return t.getNamaEvent();
            case 3: return t.getNamaPembeli();
            case 4: return String.format("%,.0f", t.getTotalHarga());
            case 5: return t.getNamaPetugas();
            default: return null;
        }
    }
    
    public Transaction getTransactionAt(int row) { return list.get(row); }
    public void setList(List<Transaction> list) { this.list = list; fireTableDataChanged(); }
}