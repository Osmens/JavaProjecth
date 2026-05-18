import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class UrunYonetimi implements GelismisVeriServisi<Urun>, Loglanabilir {
    @Override
    public void ekle(Urun entity) {
        String query = "INSERT INTO urunler (ad, fiyat) VALUES (?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {
            pst.setString(1, entity.getAd());
            pst.setDouble(2, entity.getFiyat());
            pst.executeUpdate();
            log("Ürün eklendi: " + entity.getAd());
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void listele(DefaultTableModel model) {
        model.setRowCount(0);
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement("SELECT * FROM urunler");
             ResultSet rs = pst.executeQuery()) {
            while(rs.next()) model.addRow(new Object[]{rs.getInt("id"), rs.getString("ad"), rs.getDouble("fiyat")});
            log("Ürünler listelendi.");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void sil(int id) {
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement("DELETE FROM urunler WHERE id=?")) {
            pst.setInt(1, id);
            pst.executeUpdate();
            log("Ürün silindi ID: " + id);
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void guncelle(Urun entity) {
        String query = "UPDATE urunler SET ad=?, fiyat=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {
            pst.setString(1, entity.getAd());
            pst.setDouble(2, entity.getFiyat());
            pst.setInt(3, entity.getId());
            pst.executeUpdate();
            log("Ürün güncellendi ID: " + entity.getId());
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void ara(int id, DefaultTableModel model) {
        model.setRowCount(0);
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement("SELECT * FROM urunler WHERE id=?")) {
            pst.setInt(1, id);
            try(ResultSet rs = pst.executeQuery()) {
                if(rs.next()) model.addRow(new Object[]{rs.getInt("id"), rs.getString("ad"), rs.getDouble("fiyat")});
            }
            log("Ürün arandı ID: " + id);
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void ara(String ad, DefaultTableModel model) {
        model.setRowCount(0);
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement("SELECT * FROM urunler WHERE ad LIKE ?")) {
            pst.setString(1, "%" + ad + "%");
            try(ResultSet rs = pst.executeQuery()) {
                while(rs.next()) model.addRow(new Object[]{rs.getInt("id"), rs.getString("ad"), rs.getDouble("fiyat")});
            }
            log("Ürün arandı Ad: " + ad);
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void log(String mesaj) { System.out.println("[URUN LOG]: " + mesaj); }
}
