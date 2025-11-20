package app.dao;

import app.config.DBConnection;
import app.model.Event;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EventDAO {

    public List<Event> getAllEvents() {
        List<Event> list = new ArrayList<>();
        String sql = "SELECT * FROM events ORDER BY tanggal DESC";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) list.add(mapRowToEvent(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public boolean insert(Event event) {
        String sql = "INSERT INTO events (nama, tanggal, lokasi, status) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, event.getNama()); // Aman dari ' OR 1=1
            ps.setDate(2, new java.sql.Date(event.getTanggal().getTime()));
            ps.setString(3, event.getLokasi()); // Aman dari karakter aneh
            ps.setString(4, event.getStatus());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public boolean update(Event event) {
        String sql = "UPDATE events SET nama=?, tanggal=?, lokasi=?, status=? WHERE event_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, event.getNama());
            ps.setDate(2, new java.sql.Date(event.getTanggal().getTime()));
            ps.setString(3, event.getLokasi());
            ps.setString(4, event.getStatus());
            ps.setInt(5, event.getEventId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public boolean delete(int eventId) {
        String sql = "DELETE FROM events WHERE event_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, eventId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }

    private Event mapRowToEvent(ResultSet rs) throws SQLException {
        return new Event(
            rs.getInt("event_id"),
            rs.getString("nama"),
            rs.getDate("tanggal"),
            rs.getString("lokasi"),
            rs.getString("status")
        );
    }
}