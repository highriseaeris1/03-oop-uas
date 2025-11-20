package app.model;

public class TicketCategory {
    private int categoryId;
    private int eventId;
    private String namaKategori;
    private int kuotaTotal;
    private int kuotaTerjual;
    private double harga;
    
    private String namaEvent; 

    public TicketCategory() {}

    public TicketCategory(int categoryId, int eventId, String namaKategori, int kuotaTotal, int kuotaTerjual, double harga) {
        this.categoryId = categoryId;
        this.eventId = eventId;
        this.namaKategori = namaKategori;
        this.kuotaTotal = kuotaTotal;
        this.kuotaTerjual = kuotaTerjual;
        this.harga = harga;
    }

    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }

    public int getEventId() { return eventId; }
    public void setEventId(int eventId) { this.eventId = eventId; }

    public String getNamaKategori() { return namaKategori; }
    public void setNamaKategori(String namaKategori) { this.namaKategori = namaKategori; }

    public int getKuotaTotal() { return kuotaTotal; }
    public void setKuotaTotal(int kuotaTotal) { this.kuotaTotal = kuotaTotal; }

    public int getKuotaTerjual() { return kuotaTerjual; }
    public void setKuotaTerjual(int kuotaTerjual) { this.kuotaTerjual = kuotaTerjual; }
    
    public int getSisaKuota() { return kuotaTotal - kuotaTerjual; }

    public double getHarga() { return harga; }
    public void setHarga(double harga) { this.harga = harga; }
    
    public String getNamaEvent() { return namaEvent; }
    public void setNamaEvent(String namaEvent) { this.namaEvent = namaEvent; }

    @Override
    public String toString() {
        return String.format("%s (Rp %,.0f)", namaKategori, harga); 
    }
}