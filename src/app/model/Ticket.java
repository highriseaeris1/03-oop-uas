package app.model;

import java.util.Date;

public class Ticket {
    private int ticketId;
    private int eventId;
    private int categoryId;
    private int buyerId;
    private int transactionId;
    private String kodeBooking;
    private String status;
    private Date waktuPenjualan;
    
    private String namaEvent;
    private String namaKategori;
    private String namaPembeli;

    public Ticket() {}
    
    public int getTicketId() { return ticketId; }
    public void setTicketId(int ticketId) { this.ticketId = ticketId; }
    public int getEventId() { return eventId; }
    public void setEventId(int eventId) { this.eventId = eventId; }
    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }
    public int getBuyerId() { return buyerId; }
    public void setBuyerId(int buyerId) { this.buyerId = buyerId; }
    public int getTransactionId() { return transactionId; }
    public void setTransactionId(int transactionId) { this.transactionId = transactionId; }
    public String getKodeBooking() { return kodeBooking; }
    public void setKodeBooking(String kodeBooking) { this.kodeBooking = kodeBooking; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Date getWaktuPenjualan() { return waktuPenjualan; }
    public void setWaktuPenjualan(Date waktuPenjualan) { this.waktuPenjualan = waktuPenjualan; }
    
    public String getNamaEvent() { return namaEvent; }
    public void setNamaEvent(String nama) { this.namaEvent = nama; }
    public String getNamaKategori() { return namaKategori; }
    public void setNamaKategori(String nama) { this.namaKategori = nama; }
    public String getNamaPembeli() { return namaPembeli; }
    public void setNamaPembeli(String nama) { this.namaPembeli = nama; }
}
