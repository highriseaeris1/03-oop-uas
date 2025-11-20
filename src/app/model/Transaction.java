package app.model;

import java.util.Date;

public class Transaction {
    private int transactionId;
    private String kodeTransaksi;
    private int buyerId;
    private int eventId;
    private double totalHarga;
    private Date waktuTransaksi;
    private int userIdPetugas;
    
    private String namaPembeli;
    private String namaEvent;
    private String namaPetugas;

    public Transaction() {}

    public int getTransactionId() { return transactionId; }
    public void setTransactionId(int id) { this.transactionId = id; }
    public String getKodeTransaksi() { return kodeTransaksi; }
    public void setKodeTransaksi(String kode) { this.kodeTransaksi = kode; }
    public int getBuyerId() { return buyerId; }
    public void setBuyerId(int id) { this.buyerId = id; }
    public int getEventId() { return eventId; }
    public void setEventId(int id) { this.eventId = id; }
    public double getTotalHarga() { return totalHarga; }
    public void setTotalHarga(double total) { this.totalHarga = total; }
    public Date getWaktuTransaksi() { return waktuTransaksi; }
    public void setWaktuTransaksi(Date waktu) { this.waktuTransaksi = waktu; }
    public int getUserIdPetugas() { return userIdPetugas; }
    public void setUserIdPetugas(int id) { this.userIdPetugas = id; }
    
    public String getNamaPembeli() { return namaPembeli; }
    public void setNamaPembeli(String namaPembeli) { this.namaPembeli = namaPembeli; }
    public String getNamaEvent() { return namaEvent; }
    public void setNamaEvent(String namaEvent) { this.namaEvent = namaEvent; }
    public String getNamaPetugas() { return namaPetugas; }
    public void setNamaPetugas(String namaPetugas) { this.namaPetugas = namaPetugas; }
}