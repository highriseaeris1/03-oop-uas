package app.model;

import java.util.Date;

public class LaporanItem {
    private Date tanggal;
    private String kodeTransaksi;
    private String namaPembeli;
    private String namaKategori;
    private int qty;
    private double totalHarga;

    public LaporanItem(Date tanggal, String kodeTransaksi, String namaPembeli, String namaKategori, int qty, double totalHarga) {
        this.tanggal = tanggal;
        this.kodeTransaksi = kodeTransaksi;
        this.namaPembeli = namaPembeli;
        this.namaKategori = namaKategori;
        this.qty = qty;
        this.totalHarga = totalHarga;
    }

    public Date getTanggal() { return tanggal; }
    public String getKodeTransaksi() { return kodeTransaksi; }
    public String getNamaPembeli() { return namaPembeli; }
    public String getNamaKategori() { return namaKategori; }
    public int getQty() { return qty; }
    public double getTotalHarga() { return totalHarga; }
}