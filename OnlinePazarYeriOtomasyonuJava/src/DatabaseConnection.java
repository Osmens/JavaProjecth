import java.sql.*;

public class DatabaseConnection {
    private static int aktifOturumSayisi = 0;
    private static final String URL = "jdbc:mysql://localhost:3306/pazaryeri_db";
    private static final String USER = "root";
    private static final String PASS = "";
    
    // Oturum açan kişiyi tutacağımız değişken
    public static Kullanici aktifKullanici = null;

    public static void oturumAc() { aktifOturumSayisi++; }
    public static void oturumKapat() { if(aktifOturumSayisi > 0) aktifOturumSayisi--; }
    public static int getAktifOturumSayisi() { return aktifOturumSayisi; }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public static void initializeDatabase() {
        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/", USER, PASS);
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS pazaryeri_db");
        } catch (SQLException e) { System.err.println("DB oluşturma hatası: " + e.getMessage()); }
        
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS urunler (id INT AUTO_INCREMENT PRIMARY KEY, ad VARCHAR(100), fiyat DOUBLE)");
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS siparisler (id INT AUTO_INCREMENT PRIMARY KEY, urun_id INT, alici_id INT, durum VARCHAR(50))");
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS kullanicilar (id INT AUTO_INCREMENT PRIMARY KEY, ad_soyad VARCHAR(100), rol VARCHAR(20), ekstra_bilgi VARCHAR(100))");
            
            // Şifre sütununu ekle (varsa hata verir ama catch ile yoksayarız)
            try {
                stmt.executeUpdate("ALTER TABLE kullanicilar ADD COLUMN sifre VARCHAR(50)");
            } catch (SQLException ignore) {}
            
        } catch (SQLException e) { System.err.println("Tablo oluşturma hatası: " + e.getMessage()); }
    }
}
