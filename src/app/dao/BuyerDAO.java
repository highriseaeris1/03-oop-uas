package app.dao;

import app.model.Buyer;
import java.sql.*;

public class BuyerDAO {
    
    public int insert(Connection conn, Buyer buyer) throws SQLException {
        String sql = "INSERT INTO buyers (nama, nomor_identitas, nomor_hp) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, buyer.getNama());
            ps.setString(2, buyer.getNomorIdentitas());
            ps.setString(3, buyer.getNomorHp());
            ps.executeUpdate();
            
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return -1;
    }
    
    public Buyer getByIdentitas(Connection conn, String noIdentitas) throws SQLException {
        String sql = "SELECT * FROM buyers WHERE nomor_identitas = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, noIdentitas);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Buyer b = new Buyer();
                    b.setBuyerId(rs.getInt("buyer_id"));
                    b.setNama(rs.getString("nama"));
                    b.setNomorIdentitas(rs.getString("nomor_identitas"));
                    b.setNomorHp(rs.getString("nomor_hp"));
                    return b;
                }
            }
        }
        return null;
    }
}