package app.service;

import app.config.DBConnection;
import app.dao.*;
import app.model.*;
import app.util.KodeGenerator;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PenjualanService {
    
    private BuyerDAO buyerDAO = new BuyerDAO();
    private TransactionDAO trxDAO = new TransactionDAO();
    private TicketDAO ticketDAO = new TicketDAO();
    
    public String prosesPenjualan(Event event, TicketCategory category, Buyer buyer, int qty, int userId) throws Exception {
        Connection conn = null;
        List<String> generatedCodes = new ArrayList<>();
        
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);
            
            Buyer existing = buyerDAO.getByIdentitas(conn, buyer.getNomorIdentitas());
            int buyerId;
            if (existing != null) {
                buyerId = existing.getBuyerId();
            } else {
                buyerId = buyerDAO.insert(conn, buyer);
            }
            
            // 2. Create Transaction Header
            Transaction trx = new Transaction();
            trx.setKodeTransaksi(KodeGenerator.generateKodeTransaksi());
            trx.setBuyerId(buyerId);
            trx.setEventId(event.getEventId());
            trx.setUserIdPetugas(userId);
            trx.setTotalHarga(category.getHarga() * qty);
            
            int trxId = trxDAO.insert(conn, trx);
            
            ticketDAO.updateQuota(conn, category.getCategoryId(), qty);
            
            for (int i = 0; i < qty; i++) {
                Ticket t = new Ticket();
                t.setEventId(event.getEventId());
                t.setCategoryId(category.getCategoryId());
                t.setBuyerId(buyerId);
                t.setTransactionId(trxId);
                
                String kodeBooking = KodeGenerator.generateKodeBooking(event.getNama());
                t.setKodeBooking(kodeBooking);
                generatedCodes.add(kodeBooking);
                
                ticketDAO.insert(conn, t);
            }
            
            conn.commit();
            return "Transaksi Berhasil!\nKode Transaksi: " + trx.getKodeTransaksi();
            
        } catch (Exception e) {
            if (conn != null) {
                try { conn.rollback(); } catch (SQLException ex) {}
            }
            throw new Exception("Gagal memproses transaksi: " + e.getMessage());
        } finally {
            if (conn != null) {
                try { conn.setAutoCommit(true); } catch (SQLException ex) {}
            }
        }
    }
}