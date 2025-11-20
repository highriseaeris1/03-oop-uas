package app.ui.components;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class TableModelCheckIn extends AbstractTableModel {
    private final String[] cols = {"Waktu Check-in", "Kode Booking", "Nama Peserta", "Kategori", "Petugas"};
    private List<String[]> list;

    public TableModelCheckIn(List<String[]> list) { this.list = list; }

    @Override
    public int getRowCount() { return list.size(); }
    @Override
    public int getColumnCount() { return cols.length; }
    @Override
    public String getColumnName(int col) { return cols[col]; }
    @Override
    public Object getValueAt(int row, int col) { return list.get(row)[col]; }
    
    public void setList(List<String[]> list) { this.list = list; fireTableDataChanged(); }
}