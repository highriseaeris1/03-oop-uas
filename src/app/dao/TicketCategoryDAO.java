package app.dao;

import app.config.DBConnection;
import app.model.TicketCategory;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TicketCategoryDAO {

    public List<TicketCategory> getCategoriesByEvent(int eventId) {
        List<TicketCategory> list = new ArrayList<>();
        String sql = "SELECT * FROM ticket_categories WHERE event_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, eventId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapRow(rs));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public boolean insert(TicketCategory cat) {
        String sql = "INSERT INTO ticket_categories (event_id, nama_kategori, kuota_total, kuota_terjual, harga) VALUES (?, ?, ?, 0, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, cat.getEventId());
            ps.setString(2, cat.getNamaKategori()); // Sanitasi string
            ps.setInt(3, cat.getKuotaTotal());
            ps.setDouble(4, cat.getHarga());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public boolean update(TicketCategory cat) {
        String sql = "UPDATE ticket_categories SET nama_kategori=?, kuota_total=?, harga=? WHERE category_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, cat.getNamaKategori());
            ps.setInt(2, cat.getKuotaTotal());
            ps.setDouble(3, cat.getHarga());
            ps.setInt(4, cat.getCategoryId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public boolean delete(int categoryId) {
        String sql = "DELETE FROM ticket_categories WHERE category_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, categoryId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }

    private TicketCategory mapRow(ResultSet rs) throws SQLException {
        return new TicketCategory(
            rs.getInt("category_id"),
            rs.getInt("event_id"),
            rs.getString("nama_kategori"),
            rs.getInt("kuota_total"),
            rs.getInt("kuota_terjual"),
            rs.getDouble("harga")
        );
    }
}