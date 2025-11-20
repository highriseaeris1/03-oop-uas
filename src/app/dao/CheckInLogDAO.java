package app.dao;

import app.config.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CheckInLogDAO {
    
    public List<String[]> getLaporanCheckIn(int eventId) {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT l.waktu_checkin, t.kode_booking, b.nama AS pembeli, c.nama_kategori, u.username AS petugas " +
                     "FROM checkin_logs l " +
                     "JOIN tickets t ON l.ticket_id = t.ticket_id " +
                     "JOIN buyers b ON t.buyer_id = b.buyer_id " +
                     "JOIN ticket_categories c ON t.category_id = c.category_id " +
                     "JOIN users u ON l.user_id_petugas = u.user_id " +
                     "WHERE t.event_id = ? " +
                     "ORDER BY l.waktu_checkin DESC";
                     
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, eventId);
            try (ResultSet rs = ps.executeQuery()) {
                while(rs.next()) {
                    list.add(new String[]{
                        rs.getString("waktu_checkin"),
                        rs.getString("kode_booking"),
                        rs.getString("pembeli"),
                        rs.getString("nama_kategori"),
                        rs.getString("petugas")
                    });
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
}