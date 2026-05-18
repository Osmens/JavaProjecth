public class Satici extends Kullanici {
    private String vergiNo;

    public Satici(int id, String adSoyad, String vergiNo) {
        super(id, adSoyad);
        this.vergiNo = vergiNo;
    }

    public String getVergiNo() { return vergiNo; }
    public void setVergiNo(String vergiNo) { this.vergiNo = vergiNo; }

    @Override
    public void profilGoster() {
        System.out.println("Satıcı Profili: " + getAdSoyad() + " - Vergi No: " + vergiNo);
    }
}
