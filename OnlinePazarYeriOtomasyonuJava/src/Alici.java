public class Alici extends Kullanici {
    private String adres;

    public Alici(int id, String adSoyad, String adres) {
        super(id, adSoyad);
        this.adres = adres;
    }

    public String getAdres() { return adres; }
    public void setAdres(String adres) { this.adres = adres; }

    @Override
    public void profilGoster() {
        System.out.println("Alıcı Profili: " + getAdSoyad() + " - Adres: " + adres);
    }
}
