package app.service;

import app.dao.TicketDAO;
import app.model.Ticket;

public class CheckInService {
    
    private TicketDAO ticketDAO = new TicketDAO();
    
    public Ticket findTicket(String kode) {
        return ticketDAO.getByKodeBooking(kode);
    }
    
    public String processCheckIn(Ticket ticket, int userIdPetugas) {
        if ("CHECKIN".equalsIgnoreCase(ticket.getStatus())) {
            return "GAGAL: Tiket ini SUDAH digunakan sebelumnya.";
        }
        
        if ("TERJUAL".equalsIgnoreCase(ticket.getStatus())) {
            boolean success = ticketDAO.updateStatusCheckIn(ticket.getTicketId(), "CHECKIN");
            if (success) {
                ticketDAO.insertCheckInLog(ticket.getTicketId(), userIdPetugas);
                return "SUKSES: Check-in Berhasil.";
            }
        }
        
        return "ERROR: Status tiket tidak valid.";
    }
}