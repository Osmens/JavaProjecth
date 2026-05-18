import java.sql.Connection;
import java.sql.Statement;

public class DummyDataInjector {
    public static void main(String[] args) {
        try {
            // Veritabanını garantile
            DatabaseConnection.initializeDatabase();
            
            try (Connection conn = DatabaseConnection.getConnection();
                 Statement stmt = conn.createStatement()) {
                
                // Satıcılar
                stmt.executeUpdate("INSERT INTO kullanicilar (ad_soyad, rol, ekstra_bilgi, sifre) VALUES ('Ahmet Teknoloji', 'Satıcı', 'Mecidiyeköy', '1234')");
                stmt.executeUpdate("INSERT INTO kullanicilar (ad_soyad, rol, ekstra_bilgi, sifre) VALUES ('Mehmet Giyim', 'Satıcı', 'Eminönü', '1234')");
                stmt.executeUpdate("INSERT INTO kullanicilar (ad_soyad, rol, ekstra_bilgi, sifre) VALUES ('Ayşe Ev Eşyaları', 'Satıcı', 'Kadıköy', '1234')");
                
                // Alıcılar
                stmt.executeUpdate("INSERT INTO kullanicilar (ad_soyad, rol, ekstra_bilgi, sifre) VALUES ('Ali Müşteri', 'Alıcı', 'Ankara', '1234')");
                stmt.executeUpdate("INSERT INTO kullanicilar (ad_soyad, rol, ekstra_bilgi, sifre) VALUES ('Veli Tüketici', 'Alıcı', 'İzmir', '1234')");
                stmt.executeUpdate("INSERT INTO kullanicilar (ad_soyad, rol, ekstra_bilgi, sifre) VALUES ('Zeynep Hanım', 'Alıcı', 'Bursa', '1234')");
                
                // Ürünler
                stmt.executeUpdate("INSERT INTO urunler (ad, fiyat) VALUES ('Oyuncu Dizüstü Bilgisayarı', 35000.0)");
                stmt.executeUpdate("INSERT INTO urunler (ad, fiyat) VALUES ('Mekanik Oyuncu Klavyesi', 1500.0)");
                stmt.executeUpdate("INSERT INTO urunler (ad, fiyat) VALUES ('Kablosuz Oyuncu Faresi', 800.0)");
                stmt.executeUpdate("INSERT INTO urunler (ad, fiyat) VALUES ('Kışlık Mont', 1200.0)");
                stmt.executeUpdate("INSERT INTO urunler (ad, fiyat) VALUES ('Spor Ayakkabı', 900.0)");
                stmt.executeUpdate("INSERT INTO urunler (ad, fiyat) VALUES ('Kahve Makinesi', 4500.0)");
                stmt.executeUpdate("INSERT INTO urunler (ad, fiyat) VALUES ('Robot Süpürge', 8500.0)");
                stmt.executeUpdate("INSERT INTO urunler (ad, fiyat) VALUES ('Akıllı Telefon', 25000.0)");
                
                System.out.println("Dummy data basariyla eklendi!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
