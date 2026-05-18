import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class KullaniciYonetimi implements Loglanabilir {
    public void ekle(Kullanici k, String rol, String ekstraBilgi) {
        String query = "INSERT INTO kullanicilar (ad_soyad, rol, ekstra_bilgi) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {
            pst.setString(1, k.getAdSoyad());
            pst.setString(2, rol);
            pst.setString(3, ekstraBilgi);
            pst.executeUpdate();
            log("Kullanıcı eklendi: " + k.getAdSoyad());
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void listele(DefaultTableModel model) {
        model.setRowCount(0);
        model.setColumnIdentifiers(new String[]{"ID", "Ad Soyad", "Rol", "Ekstra Bilgi (Adres/Vergi No)"});
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement("SELECT * FROM kullanicilar");
             ResultSet rs = pst.executeQuery()) {
            while(rs.next()) model.addRow(new Object[]{rs.getInt("id"), rs.getString("ad_soyad"), rs.getString("rol"), rs.getString("ekstra_bilgi")});
            log("Kullanıcılar listelendi.");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void sil(int id) {
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement("DELETE FROM kullanicilar WHERE id=?")) {
            pst.setInt(1, id);
            pst.executeUpdate();
            log("Kullanıcı silindi ID: " + id);
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void log(String mesaj) { System.out.println("[ADMIN LOG]: " + mesaj); }
}
