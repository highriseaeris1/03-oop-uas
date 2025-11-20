package app.model;

import java.util.Date;

public class CheckInLog {
    private int checkinId;
    private int ticketId;
    private int userIdPetugas;
    private Date waktuCheckin;

    public CheckInLog() {}

    public CheckInLog(int checkinId, int ticketId, int userIdPetugas, Date waktuCheckin) {
        this.checkinId = checkinId;
        this.ticketId = ticketId;
        this.userIdPetugas = userIdPetugas;
        this.waktuCheckin = waktuCheckin;
    }

    public int getCheckinId() { return checkinId; }
    public void setCheckinId(int checkinId) { this.checkinId = checkinId; }

    public int getTicketId() { return ticketId; }
    public void setTicketId(int ticketId) { this.ticketId = ticketId; }

    public int getUserIdPetugas() { return userIdPetugas; }
    public void setUserIdPetugas(int userIdPetugas) { this.userIdPetugas = userIdPetugas; }

    public Date getWaktuCheckin() { return waktuCheckin; }
    public void setWaktuCheckin(Date waktuCheckin) { this.waktuCheckin = waktuCheckin; }
}