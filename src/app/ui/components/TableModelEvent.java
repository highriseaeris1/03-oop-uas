package app.ui.components;

import app.model.Event;
import app.util.DateTimeUtil;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class TableModelEvent extends AbstractTableModel {
    private final String[] columns = {"ID", "Nama Event", "Tanggal", "Lokasi", "Status"};
    private List<Event> list;

    public TableModelEvent(List<Event> list) {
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
        Event e = list.get(rowIndex);
        switch (colIndex) {
            case 0: return e.getEventId();
            case 1: return e.getNama();
            case 2: return DateTimeUtil.dateToUiString(e.getTanggal());
            case 3: return e.getLokasi();
            case 4: return e.getStatus();
            default: return null;
        }
    }
    
    public Event getEventAt(int row) {
        return list.get(row);
    }
    
    public void setList(List<Event> list) {
        this.list = list;
        fireTableDataChanged();
    }
}