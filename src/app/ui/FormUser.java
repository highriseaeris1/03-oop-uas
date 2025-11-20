package app.ui;

import app.model.User;
import app.service.UserService;
import app.ui.components.MessageDialog;
import app.util.InputValidator;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;
import java.util.List;

public class FormUser extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JComboBox<String> cmbRole;
    private JTable table;
    private UserTableModel tableModel;
    private UserService service;

    public FormUser() {
        service = new UserService();
        initComponents();
        loadData();
    }

    private void initComponents() {
        setTitle("Manajemen User");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("Tambah User Baru"));

        formPanel.add(new JLabel("Username:"));
        txtUsername = new JTextField();
        formPanel.add(txtUsername);

        formPanel.add(new JLabel("Password:"));
        txtPassword = new JPasswordField();
        formPanel.add(txtPassword);

        formPanel.add(new JLabel("Role:"));
        cmbRole = new JComboBox<>(new String[]{"ADMIN", "PENJUAL", "CHECKIN"});
        formPanel.add(cmbRole);

        JButton btnSimpan = new JButton("Simpan");
        btnSimpan.addActionListener(e -> simpan());
        formPanel.add(new JLabel("")); 
        formPanel.add(btnSimpan);

        add(formPanel, BorderLayout.NORTH);

        tableModel = new UserTableModel();
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        JButton btnHapus = new JButton("Hapus User Terpilih");
        btnHapus.setBackground(Color.RED);
        btnHapus.setForeground(Color.WHITE);
        btnHapus.addActionListener(e -> hapus());
        bottomPanel.add(btnHapus);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void loadData() {
        tableModel.setList(service.getAllUsers());
    }

    private void simpan() {
        String user = txtUsername.getText();
        String pass = new String(txtPassword.getPassword());
        String role = (String) cmbRole.getSelectedItem();

        if (!InputValidator.isNotEmpty(user, pass)) {
            MessageDialog.showWarning(this, "Username dan Password tidak boleh kosong");
            return;
        }

        if (service.createUser(user, pass, role)) {
            MessageDialog.showInfo(this, "User berhasil dibuat");
            txtUsername.setText("");
            txtPassword.setText("");
            loadData();
        } else {
            MessageDialog.showError(this, "Gagal: Username mungkin sudah ada.");
        }
    }

    private void hapus() {
        int row = table.getSelectedRow();
        if (row == -1) {
            MessageDialog.showWarning(this, "Pilih user yang akan dihapus.");
            return;
        }

        User u = tableModel.getUserAt(row);
        if (MessageDialog.showConfirm(this, "Hapus user " + u.getUsername() + "?")) {
            if (service.deleteUser(u.getUserId())) {
                loadData();
            } else {
                MessageDialog.showError(this, "Gagal hapus. User ini mungkin sudah melakukan transaksi.");
            }
        }
    }

    class UserTableModel extends AbstractTableModel {
        String[] cols = {"ID", "Username", "Role"};
        List<User> list = java.util.Collections.emptyList();

        void setList(List<User> list) { this.list = list; fireTableDataChanged(); }
        User getUserAt(int row) { return list.get(row); }

        public int getRowCount() { return list.size(); }
        public int getColumnCount() { return cols.length; }
        public String getColumnName(int col) { return cols[col]; }
        public Object getValueAt(int row, int col) {
            User u = list.get(row);
            return col == 0 ? u.getUserId() : col == 1 ? u.getUsername() : u.getRole();
        }
    }
}