package app.dao;

import app.config.DBConnection;
import app.model.LaporanItem;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LaporanDAO {

    public List<LaporanItem> getLaporanByEvent(int eventId) {
        List<LaporanItem> list = new ArrayList<>();
        
        String sql = "SELECT t.waktu_transaksi, t.kode_transaksi, b.nama, c.nama_kategori, " +
                     "COUNT(tik.ticket_id) as qty, SUM(c.harga) as subtotal " +
                     "FROM transactions t " +
                     "JOIN buyers b ON t.buyer_id = b.buyer_id " +
                     "JOIN tickets tik ON t.transaction_id = tik.transaction_id " +
                     "JOIN ticket_categories c ON tik.category_id = c.category_id " +
                     "WHERE t.event_id = ? " + // Aman: Integer Parameter
                     "GROUP BY t.transaction_id, c.category_id, t.waktu_transaksi, t.kode_transaksi, b.nama, c.nama_kategori " +
                     "ORDER BY t.waktu_transaksi DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, eventId);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new LaporanItem(
                        rs.getTimestamp("waktu_transaksi"),
                        rs.getString("kode_transaksi"),
                        rs.getString("nama"),
                        rs.getString("nama_kategori"),
                        rs.getInt("qty"),
                        rs.getDouble("subtotal")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}