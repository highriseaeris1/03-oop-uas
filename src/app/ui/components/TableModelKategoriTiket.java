package app.ui.components;

import app.model.TicketCategory;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class TableModelKategoriTiket extends AbstractTableModel {
    private final String[] columns = {"ID", "Nama Kategori", "Kuota Total", "Terjual", "Sisa", "Harga (IDR)"};
    private List<TicketCategory> list;

    public TableModelKategoriTiket(List<TicketCategory> list) {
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
        TicketCategory c = list.get(rowIndex);
        switch (colIndex) {
            case 0: return c.getCategoryId();
            case 1: return c.getNamaKategori();
            case 2: return c.getKuotaTotal();
            case 3: return c.getKuotaTerjual();
            case 4: return c.getSisaKuota();
            case 5: return String.format("%,.0f", c.getHarga());
            default: return null;
        }
    }
    
    public TicketCategory getCategoryAt(int row) {
        return list.get(row);
    }

    public void setList(List<TicketCategory> list) {
        this.list = list;
        fireTableDataChanged();
    }
}