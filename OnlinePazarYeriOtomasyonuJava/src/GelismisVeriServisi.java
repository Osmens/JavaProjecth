import javax.swing.table.DefaultTableModel;

public interface GelismisVeriServisi<T> extends VeriErisimi<T> {
    void ara(int id, DefaultTableModel model);
    void ara(String ad, DefaultTableModel model);
}
