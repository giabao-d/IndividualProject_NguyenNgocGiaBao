package DoAn;

import java.awt.HeadlessException;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class FrameDatHang_1 extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrameDatHang_1.class.getName());

    private final Menu menu = new Menu();
    private final ArrayList<DoVat> danhSachMonDaDat = new ArrayList<>();
    private QuanLyBan Ban1 = new QuanLyBan();

    public FrameDatHang_1(QuanLyBan Ban) {
        this.Ban1 = Ban;
        menu.docTuFile("D:\\netbean\\DoAn\\Java\\src\\Data\\menu.txt");
        initComponents();
        MenuDisplay.setText("");
        for (DoVat dv : menu.getDS()) {
            MenuDisplay.append("Id: " + dv.getId() + "\n");
            MenuDisplay.append("Tên: " + dv.getTen() + "\n");
            MenuDisplay.append("Giá: " + dv.getGiaTien() + " VND\n\n");
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        MenuDisplay = new javax.swing.JTextArea();
        QuayVe = new javax.swing.JButton();
        Mon = new javax.swing.JTextField();
        Ban = new javax.swing.JTextField();
        Dat = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        MenuDisplay.setColumns(20);
        MenuDisplay.setRows(5);
        jScrollPane1.setViewportView(MenuDisplay);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 6, 366, 302));

        QuayVe.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        QuayVe.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Resource/pngtree-back-button-png-image_5403819-removebg-preview.png"))); // NOI18N
        QuayVe.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                QuayVeActionPerformed(evt);
            }
        });
        getContentPane().add(QuayVe, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 334, 25, 26));

        Mon.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Mon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MonActionPerformed(evt);
            }
        });
        getContentPane().add(Mon, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 34, 332, -1));

        Ban.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        getContentPane().add(Ban, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 91, 332, -1));

        Dat.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        Dat.setText("Đặt");
        Dat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DatActionPerformed(evt);
            }
        });
        getContentPane().add(Dat, new org.netbeans.lib.awtextra.AbsoluteConstraints(592, 278, 103, 50));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel1.setText("Món:");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(447, 37, 37, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel2.setText("Bàn:");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(447, 94, 37, -1));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Resource/pngtree-geometric-pattern-white-gold-minimalist-creative-background-image_879782.jpg"))); // NOI18N
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 860, 360));

        pack();
    }// </editor-fold>//GEN-END:initComponents


    private void QuayVeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_QuayVeActionPerformed
        Ban1.luuQuanLyBan("D:\\netbean\\DoAn\\Java\\src\\Data\\QuanLyBan.txt");
        FrameDatHang frame = new FrameDatHang();
        frame.setVisible(true);
        setVisible(false);
        
        
    }//GEN-LAST:event_QuayVeActionPerformed

    private void DatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DatActionPerformed
        String chuoiMon = Mon.getText().trim();
        String idBan = Ban.getText().trim();

        if (chuoiMon.isEmpty() || idBan.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin bàn và món!");
            return;
        }

        String[] danhSach = chuoiMon.split(",");
        for (String item : danhSach) {
            item = item.trim();
            String id;
            int soLuong = 1;

            if (item.contains("x")) {
                String[] parts = item.split("x");
                id = parts[0].trim();
                try {
                    soLuong = Integer.parseInt(parts[1].trim());
                    if (soLuong <= 0) {
                        JOptionPane.showMessageDialog(this, "Số lượng phải lớn hơn 0: " + item);
                        return;
                    }
                } catch (HeadlessException | NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, "Sai cú pháp số lượng: " + item);
                    return;
                }
            } else {
                id = item;
            }

            DoVat dv = menu.timTheoId(id);
            if (dv == null) {
                JOptionPane.showMessageDialog(this, "Không tìm thấy món có ID: " + id);
                return;
            }

            for (int i = 0; i < soLuong; i++) {
                danhSachMonDaDat.add(dv);
            }
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("D:\\netbean\\DoAn\\Java\\src\\Data\\DatHang.txt", true))) {
            writer.write(idBan + "\n");
            for (DoVat dv : danhSachMonDaDat) {
                writer.write(dv.getId() + "\n");
            }
            writer.write("-----\n");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi khi ghi file: " + e.getMessage());
            return;
        }

        for (BanAn b : Ban1.getDsBan()) {
            if (b.getIdBan().equals(idBan)) {
                b.datBan();
                break;
            }
        }
        
        JOptionPane.showMessageDialog(this, "Đặt món thành công cho bàn " + idBan + "!");
        Mon.setText("");
        Ban.setText("");

    }//GEN-LAST:event_DatActionPerformed

    private void MonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_MonActionPerformed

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

        QuanLyBan Ban = new QuanLyBan();
        Ban.docQuanLyBan("D:\\netbean\\DoAn\\Java\\src\\Data\\QuanLyBan.txt");

        java.awt.EventQueue.invokeLater(() -> new FrameDatHang_1(Ban).setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField Ban;
    private javax.swing.JButton Dat;
    private javax.swing.JTextArea MenuDisplay;
    private javax.swing.JTextField Mon;
    private javax.swing.JButton QuayVe;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
