package app.model;

public class Buyer {
    private int buyerId;
    private String nama;
    private String nomorIdentitas;
    private String nomorHp;

    public Buyer() {}
    public Buyer(String nama, String nomorIdentitas, String nomorHp) {
        this.nama = nama;
        this.nomorIdentitas = nomorIdentitas;
        this.nomorHp = nomorHp;
    }

    public int getBuyerId() { return buyerId; }
    public void setBuyerId(int buyerId) { this.buyerId = buyerId; }
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public String getNomorIdentitas() { return nomorIdentitas; }
    public void setNomorIdentitas(String nomorIdentitas) { this.nomorIdentitas = nomorIdentitas; }
    public String getNomorHp() { return nomorHp; }
    public void setNomorHp(String nomorHp) { this.nomorHp = nomorHp; }
}
