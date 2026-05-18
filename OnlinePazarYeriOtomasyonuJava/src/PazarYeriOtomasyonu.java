import javax.swing.SwingUtilities;

public class PazarYeriOtomasyonu {
    public static void main(String[] args) {
        // 1. Veritabanını ve tabloları otomatik oluşturur
        DatabaseConnection.initializeDatabase();
        
        // 2. Static method üzerinden aktif oturum sayısını 1 arttırır.
        DatabaseConnection.oturumAc();
        
        // 3. Soyutlama (Abstraction) test objelerinin konsola yazdırılması.
        Kullanici ornekSatici = new Satici(1, "Ahmet Yılmaz", "TR-123456789");
        Kullanici ornekAlici = new Alici(2, "Ayşe Demir", "İstanbul, Türkiye");
        ornekSatici.profilGoster();
        ornekAlici.profilGoster();
        
        // 4. GUI'yi Başlatma (Artık önce Giriş/Kayıt ekranı açılıyor)
        SwingUtilities.invokeLater(() -> new GirisKayit().setVisible(true));
    }
}
