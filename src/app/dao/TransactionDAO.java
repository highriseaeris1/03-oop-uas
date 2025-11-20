package app.dao;

import app.config.DBConnection;
import app.model.Transaction;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {
    
    public int insert(Connection conn, Transaction trx) throws SQLException {
        String sql = "INSERT INTO transactions (kode_transaksi, buyer_id, event_id, total_harga, waktu_transaksi, user_id_petugas) " +
                     "VALUES (?, ?, ?, ?, NOW(), ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, trx.getKodeTransaksi());
            ps.setInt(2, trx.getBuyerId());
            ps.setInt(3, trx.getEventId());
            ps.setDouble(4, trx.getTotalHarga());
            ps.setInt(5, trx.getUserIdPetugas());
            ps.executeUpdate();
            
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return -1;
    }
    
    public List<Transaction> search(String keyword) {
        List<Transaction> list = new ArrayList<>();
        
        String sql = "SELECT t.*, b.nama as nama_pembeli, e.nama as nama_event, u.username as nama_petugas " +
                     "FROM transactions t " +
                     "JOIN buyers b ON t.buyer_id = b.buyer_id " +
                     "JOIN events e ON t.event_id = e.event_id " +
                     "JOIN users u ON t.user_id_petugas = u.user_id " +
                     "WHERE b.nama LIKE ? OR t.kode_transaksi LIKE ? " +
                     "ORDER BY t.waktu_transaksi DESC";
                     
        try (Connection conn = DBConnection.getConnection(); 
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            String safeKeyword = "%" + keyword + "%";
            
            ps.setString(1, safeKeyword);
            ps.setString(2, safeKeyword);
            
            try (ResultSet rs = ps.executeQuery()) {
                while(rs.next()) {
                    Transaction t = new Transaction();
                    t.setTransactionId(rs.getInt("transaction_id"));
                    t.setKodeTransaksi(rs.getString("kode_transaksi"));
                    t.setBuyerId(rs.getInt("buyer_id"));
                    t.setEventId(rs.getInt("event_id"));
                    t.setTotalHarga(rs.getDouble("total_harga"));
                    t.setWaktuTransaksi(rs.getTimestamp("waktu_transaksi"));
                    t.setUserIdPetugas(rs.getInt("user_id_petugas"));
                    
                    t.setNamaPembeli(rs.getString("nama_pembeli"));
                    t.setNamaEvent(rs.getString("nama_event"));
                    t.setNamaPetugas(rs.getString("nama_petugas"));
                    
                    list.add(t);
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
}