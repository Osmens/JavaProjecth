public class Siparis {
    private int id;
    private int urunId;
    private int aliciId;
    private String durum;

    public Siparis(int id, int urunId, int aliciId, String durum) {
        this.id = id;
        this.urunId = urunId;
        this.aliciId = aliciId;
        this.durum = durum;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUrunId() { return urunId; }
    public void setUrunId(int urunId) { this.urunId = urunId; }
    public int getAliciId() { return aliciId; }
    public void setAliciId(int aliciId) { this.aliciId = aliciId; }
    public String getDurum() { return durum; }
    public void setDurum(String durum) { this.durum = durum; }
}
