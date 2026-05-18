import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class SiparisYonetimi implements Raporlanabilir, Loglanabilir {
    public int ekle(Siparis s) {
        String query = "INSERT INTO siparisler (urun_id, alici_id, durum) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            pst.setInt(1, s.getUrunId());
            pst.setInt(2, s.getAliciId());
            pst.setString(3, s.getDurum());
            pst.executeUpdate();
            
            try (ResultSet rs = pst.getGeneratedKeys()) {
                if (rs.next()) {
                    int generatedId = rs.getInt(1);
                    log("Sipariş eklendi. ID: " + generatedId);
                    return generatedId;
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return -1;
    }

    public void listele(DefaultTableModel model) {
        model.setRowCount(0);
        model.setColumnIdentifiers(new String[]{"Sipariş ID", "Ürün ID", "Alıcı ID", "Durum"});
        
        String query = "SELECT * FROM siparisler";
        if (DatabaseConnection.aktifKullanici instanceof Alici) {
            query = "SELECT * FROM siparisler WHERE alici_id = " + DatabaseConnection.aktifKullanici.getId();
        }
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query);
             ResultSet rs = pst.executeQuery()) {
            while(rs.next()) model.addRow(new Object[]{rs.getInt("id"), rs.getInt("urun_id"), rs.getInt("alici_id"), rs.getString("durum")});
            log("Siparişler listelendi.");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void ara(int id, DefaultTableModel model) {
        model.setRowCount(0);
        model.setColumnIdentifiers(new String[]{"Sipariş ID", "Ürün ID", "Alıcı ID", "Durum"});
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement("SELECT * FROM siparisler WHERE id=?")) {
            pst.setInt(1, id);
            try(ResultSet rs = pst.executeQuery()) {
                if(rs.next()) model.addRow(new Object[]{rs.getInt("id"), rs.getInt("urun_id"), rs.getInt("alici_id"), rs.getString("durum")});
            }
            log("Sipariş arandı ID: " + id);
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void guncelle(Siparis s) {
        String query = "UPDATE siparisler SET durum=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {
            pst.setString(1, s.getDurum());
            pst.setInt(2, s.getId());
            pst.executeUpdate();
            log("Sipariş güncellendi ID: " + s.getId());
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void sil(int id) {
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement("DELETE FROM siparisler WHERE id=?")) {
            pst.setInt(1, id);
            pst.executeUpdate();
            log("Sipariş silindi ID: " + id);
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void raporAl(DefaultTableModel model) {
        model.setRowCount(0);
        model.setColumnIdentifiers(new String[]{"Sipariş ID", "Ürün Adı", "Alıcı ID", "Durum"});
        String query = "SELECT s.id, u.ad, s.alici_id, s.durum FROM siparisler s JOIN urunler u ON s.urun_id = u.id";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query);
             ResultSet rs = pst.executeQuery()) {
            while(rs.next()) model.addRow(new Object[]{rs.getInt("id"), rs.getString("ad"), rs.getInt("alici_id"), rs.getString("durum")});
            log("Gelişmiş sipariş raporu alındı.");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void log(String mesaj) { System.out.println("[SİPARİŞ LOG]: " + mesaj); }
}
