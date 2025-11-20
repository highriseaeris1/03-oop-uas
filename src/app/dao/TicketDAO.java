package app.dao;

import app.config.DBConnection;
import app.model.Ticket;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TicketDAO {
    
    public void insert(Connection conn, Ticket ticket) throws SQLException {
        String sql = "INSERT INTO tickets (event_id, category_id, buyer_id, transaction_id, kode_booking, status, waktu_penjualan) " +
                     "VALUES (?, ?, ?, ?, ?, 'TERJUAL', NOW())";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, ticket.getEventId());
            ps.setInt(2, ticket.getCategoryId());
            ps.setInt(3, ticket.getBuyerId());
            ps.setInt(4, ticket.getTransactionId());
            ps.setString(5, ticket.getKodeBooking());
            ps.executeUpdate();
        }
    }

    public void updateQuota(Connection conn, int categoryId, int qty) throws SQLException {
        String sql = "UPDATE ticket_categories SET kuota_terjual = kuota_terjual + ? WHERE category_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, qty);
            ps.setInt(2, categoryId);
            ps.executeUpdate();
        }
    }

    // SECURITY CRITICAL: Pencarian tiket untuk check-in
    public Ticket getByKodeBooking(String keyword) {
        String sql = "SELECT t.*, e.nama as nama_event, c.nama_kategori, b.nama as nama_pembeli, tr.kode_transaksi " +
                     "FROM tickets t " +
                     "JOIN events e ON t.event_id = e.event_id " +
                     "JOIN ticket_categories c ON t.category_id = c.category_id " +
                     "JOIN buyers b ON t.buyer_id = b.buyer_id " +
                     "JOIN transactions tr ON t.transaction_id = tr.transaction_id " +
                     "WHERE t.kode_booking = ? " +
                     "   OR tr.kode_transaksi = ? " + 
                     "   OR b.nama LIKE ? " +
                     "ORDER BY t.status ASC " + 
                     "LIMIT 1"; 
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, keyword);       
            ps.setString(2, keyword);       
            ps.setString(3, "%" + keyword + "%"); 
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Ticket t = new Ticket();
                    t.setTicketId(rs.getInt("ticket_id"));
                    t.setEventId(rs.getInt("event_id"));
                    t.setCategoryId(rs.getInt("category_id"));
                    t.setBuyerId(rs.getInt("buyer_id"));
                    t.setTransactionId(rs.getInt("transaction_id"));
                    t.setKodeBooking(rs.getString("kode_booking"));
                    t.setStatus(rs.getString("status"));
                    
                    t.setNamaEvent(rs.getString("nama_event"));
                    t.setNamaKategori(rs.getString("nama_kategori"));
                    t.setNamaPembeli(rs.getString("nama_pembeli"));
                    return t;
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }
    
    public boolean updateStatusCheckIn(int ticketId, String newStatus) {
        String sql = "UPDATE tickets SET status = ? WHERE ticket_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newStatus);
            ps.setInt(2, ticketId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }
    
    public void insertCheckInLog(int ticketId, int userId) {
        String sql = "INSERT INTO checkin_logs (ticket_id, user_id_petugas, waktu_checkin) VALUES (?, ?, NOW())";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, ticketId);
            ps.setInt(2, userId);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public List<Ticket> getTicketsByTransactionId(int trxId) {
        List<Ticket> list = new ArrayList<>();
        String sql = "SELECT t.*, c.nama_kategori " +
                     "FROM tickets t " +
                     "JOIN ticket_categories c ON t.category_id = c.category_id " +
                     "WHERE t.transaction_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
             
            ps.setInt(1, trxId);
            try (ResultSet rs = ps.executeQuery()) {
                while(rs.next()) {
                    Ticket t = new Ticket();
                    t.setTicketId(rs.getInt("ticket_id"));
                    t.setKodeBooking(rs.getString("kode_booking"));
                    t.setNamaKategori(rs.getString("nama_kategori"));
                    list.add(t);
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
}