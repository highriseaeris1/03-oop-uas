package app.ui.components;

import app.model.LaporanItem;
import app.util.DateTimeUtil;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class TableModelLaporan extends AbstractTableModel {
    
    private final String[] columns = {"Tanggal", "Kode Trx", "Pembeli", "Kategori", "Qty", "Total (IDR)"};
    private List<LaporanItem> list;

    public TableModelLaporan(List<LaporanItem> list) {
        this.list = list;
    }

    @Override
    public int getRowCount() { return list.size(); }
    @Override
    public int getColumnCount() { return columns.length; }
    @Override
    public String getColumnName(int col) { return columns[col]; }

    @Override
    public Object getValueAt(int rowIndex, int colIndex) {
        LaporanItem item = list.get(rowIndex);
        switch (colIndex) {
            case 0: return DateTimeUtil.TIMESTAMP_FMT.format(item.getTanggal());
            case 1: return item.getKodeTransaksi();
            case 2: return item.getNamaPembeli();
            case 3: return item.getNamaKategori();
            case 4: return item.getQty();
            case 5: return String.format("%,.0f", item.getTotalHarga());
            default: return null;
        }
    }
    
    public void setList(List<LaporanItem> list) {
        this.list = list;
        fireTableDataChanged();
    }
}