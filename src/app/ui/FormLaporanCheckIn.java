package app.ui;

import app.dao.CheckInLogDAO;
import app.model.Event;
import app.service.EventService;
import app.ui.components.TableModelCheckIn;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class FormLaporanCheckIn extends JFrame {
    private JComboBox<Event> cmbEvent;
    private JTable table;
    private TableModelCheckIn model;
    private EventService eventService = new EventService();
    private CheckInLogDAO dao = new CheckInLogDAO();

    public FormLaporanCheckIn() {
        initComponents();
        loadEvents();
    }

    private void initComponents() {
        setTitle("Laporan Kehadiran (Check-in)");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Pilih Event:"));
        cmbEvent = new JComboBox<>();
        JButton btnLoad = new JButton("Tampilkan");
        btnLoad.addActionListener(e -> loadData());
        top.add(cmbEvent);
        top.add(btnLoad);
        add(top, BorderLayout.NORTH);

        model = new TableModelCheckIn(java.util.Collections.emptyList());
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    private void loadEvents() {
        List<Event> events = eventService.getAllEvents();
        cmbEvent.removeAllItems();
        for(Event e : events) cmbEvent.addItem(e);
    }

    private void loadData() {
        Event ev = (Event) cmbEvent.getSelectedItem();
        if(ev == null) return;
        
        List<String[]> data = dao.getLaporanCheckIn(ev.getEventId());
        model.setList(data);
    }
}