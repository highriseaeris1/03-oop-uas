package app.model;

import java.util.Date;

public class Event {
    private int eventId;
    private String nama;
    private Date tanggal;
    private String lokasi;
    private String status;

    public Event() {}

    public Event(int eventId, String nama, Date tanggal, String lokasi, String status) {
        this.eventId = eventId;
        this.nama = nama;
        this.tanggal = tanggal;
        this.lokasi = lokasi;
        this.status = status;
    }

    // Getters and Setters
    public int getEventId() { return eventId; }
    public void setEventId(int eventId) { this.eventId = eventId; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public Date getTanggal() { return tanggal; }
    public void setTanggal(Date tanggal) { this.tanggal = tanggal; }

    public String getLokasi() { return lokasi; }
    public void setLokasi(String lokasi) { this.lokasi = lokasi; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    @Override
    public String toString() {
        return nama;
    }
}