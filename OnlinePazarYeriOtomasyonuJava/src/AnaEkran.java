/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;

/**
 *
 * @author Osman
 */
public class AnaEkran extends javax.swing.JFrame {
    private UrunYonetimi urunYonetimi = new UrunYonetimi();
    private SiparisYonetimi siparisYonetimi = new SiparisYonetimi();
    private DefaultTableModel model;
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(AnaEkran.class.getName());

    /**
     * Creates new form AnaEkran
     */
    public AnaEkran() {
        initComponents();
        
        // --- BENİM EKLEDİĞİM KODLAR (ANA EKRAN İŞLEMLERİ) ---
        model = new DefaultTableModel(new String[]{"ID", "Ürün Adı", "Fiyat"}, 0);
        tblVitrin.setModel(model);
        urunYonetimi.listele(model);
        
        if (DatabaseConnection.aktifKullanici != null) {
            this.setTitle("Pazar Yeri - Hoşgeldin, " + DatabaseConnection.aktifKullanici.getAdSoyad());
            
            // Satıcı ve Alıcıya göre buton gizleme
            if (DatabaseConnection.aktifKullanici instanceof Satici) {
                // Satıcı sipariş modülünü görmeli! Sadece Satın Al'ı ve Ödeme Kargo'yu gizliyoruz
                java.awt.Container parent = btnSatınAl.getParent();
                if(parent != null) {
                    parent.remove(btnSatınAl);
                    parent.remove(btnOdemeKargo);
                    parent.revalidate();
                    parent.repaint();
                } else {
                    btnSatınAl.setVisible(false);
                    btnOdemeKargo.setVisible(false);
                }
            } else if (DatabaseConnection.aktifKullanici instanceof Alici) {
                // Sadece gizlemekle kalmıyor, ekrandan (layouttan) tamamen siliyoruz
                java.awt.Container parent = btnAdminModulu.getParent();
                if(parent != null) {
                    parent.remove(btnAdminModulu);
                    parent.remove(btnHızlıUrunEkle);
                    parent.revalidate();
                    parent.repaint();
                } else {
                    btnAdminModulu.setVisible(false);
                    btnHızlıUrunEkle.setVisible(false);
                }
            }
        }
        
        btnYenile.addActionListener(e -> urunYonetimi.listele(model));
        
        btnAdminModulu.addActionListener(e -> { // Bu aslında Ürün Modülü
            new UrunModulu().setVisible(true);
        });
        
        btnSiparisModulu.addActionListener(e -> {
            new SiparisModulu().setVisible(true);
        });
        
        btnOdemeKargo.addActionListener(e -> {
            new OdemeKargo().setVisible(true);
        });
        
        btnCikis.addActionListener(e -> {
            DatabaseConnection.aktifKullanici = null;
            new GirisKayit().setVisible(true);
            this.dispose();
        });
        
        btnHızlıUrunEkle.addActionListener(e -> {
            String ad = JOptionPane.showInputDialog(this, "Ürün Adı:");
            if (ad == null || ad.trim().isEmpty()) return;
            String fiyatStr = JOptionPane.showInputDialog(this, "Ürün Fiyatı:");
            if (fiyatStr == null || fiyatStr.trim().isEmpty()) return;
            try {
                double fiyat = Double.parseDouble(fiyatStr);
                urunYonetimi.ekle(new Urun(0, ad, fiyat));
                urunYonetimi.listele(model);
                JOptionPane.showMessageDialog(this, "Ürün eklendi.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Hatalı fiyat girişi!");
            }
        });
        
        btnSatınAl.addActionListener(e -> {
            try {
                int seciliSatir = tblVitrin.getSelectedRow();
                if (seciliSatir == -1) {
                    JOptionPane.showMessageDialog(this, "Lütfen tablodan bir ürün seçin.");
                    return;
                }
                int urunId = Integer.parseInt(model.getValueAt(seciliSatir, 0).toString());
                int aliciId = DatabaseConnection.aktifKullanici.getId(); 
                int yeniSiparisId = siparisYonetimi.ekle(new Siparis(0, urunId, aliciId, "Sipariş Alındı"));
                
                if (yeniSiparisId != -1) {
                    JOptionPane.showMessageDialog(this, "Satın alma başarılı!\nSipariş Numaranız: " + yeniSiparisId + "\nLütfen Ödeme/Kargo kısmında bu numarayı kullanın.");
                } else {
                    JOptionPane.showMessageDialog(this, "Sipariş oluşturulurken bir hata meydana geldi!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Satın alma işlemi başarısız!");
            }
        });
        // ----------------------------------------------------------
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tblVitrin = new javax.swing.JTable();
        btnYenile = new javax.swing.JButton();
        btnAdminModulu = new javax.swing.JButton();
        btnSiparisModulu = new javax.swing.JButton();
        btnOdemeKargo = new javax.swing.JButton();
        btnCikis = new javax.swing.JButton();
        btnHızlıUrunEkle = new javax.swing.JButton();
        btnSatınAl = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tblVitrin.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblVitrin);

        btnYenile.setText("Yenile");

        btnAdminModulu.setText("Ürün Modülü");

        btnSiparisModulu.setText("Sipariş Modülü");
        btnSiparisModulu.addActionListener(this::btnSiparisModuluActionPerformed);

        btnOdemeKargo.setText("Ödeme Kargo");

        btnCikis.setText("Çıkış");

        btnHızlıUrunEkle.setText("Hızlı Ürün Ekle");
        btnHızlıUrunEkle.addActionListener(this::btnHızlıUrunEkleActionPerformed);

        btnSatınAl.setText("Satın Al");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1)
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addGap(63, 63, 63)
                .addComponent(btnYenile)
                .addGap(54, 54, 54)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnSatınAl)
                        .addGap(54, 54, 54)
                        .addComponent(btnOdemeKargo))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnAdminModulu)
                        .addGap(18, 18, 18)
                        .addComponent(btnHızlıUrunEkle)
                        .addGap(30, 30, 30)
                        .addComponent(btnSiparisModulu)
                        .addGap(59, 59, 59)
                        .addComponent(btnCikis)))
                .addContainerGap(68, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 358, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSatınAl)
                    .addComponent(btnOdemeKargo))
                .addGap(62, 62, 62)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCikis)
                    .addComponent(btnYenile)
                    .addComponent(btnHızlıUrunEkle)
                    .addComponent(btnAdminModulu)
                    .addComponent(btnSiparisModulu))
                .addGap(32, 32, 32))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnHızlıUrunEkleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHızlıUrunEkleActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnHızlıUrunEkleActionPerformed

    private void btnSiparisModuluActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSiparisModuluActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnSiparisModuluActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new AnaEkran().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdminModulu;
    private javax.swing.JButton btnCikis;
    private javax.swing.JButton btnHızlıUrunEkle;
    private javax.swing.JButton btnOdemeKargo;
    private javax.swing.JButton btnSatınAl;
    private javax.swing.JButton btnSiparisModulu;
    private javax.swing.JButton btnYenile;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblVitrin;
    // End of variables declaration//GEN-END:variables
}
