import javax.swing.table.DefaultTableModel;

public interface VeriErisimi<T> {
    void ekle(T entity);
    void listele(DefaultTableModel model);
    void sil(int id);
    void guncelle(T entity);
}
