/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package DoAn;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author admin
 */
public class FrameThuChi_1 extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrameThuChi_1.class.getName());

    Menu menu = new Menu();
    QuanLyBan Ban = new QuanLyBan();

    public FrameThuChi_1() {
        menu.docTuFile("D:\\netbean\\DoAn\\Java\\src\\Data\\Menu.txt");
        Ban.docQuanLyBan("D:\\netbean\\DoAn\\Java\\src\\Data\\QuanLyBan.txt");
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        QuayVe = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        NhapBan = new javax.swing.JTextField();
        ThanhToan = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        QuayVe.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        QuayVe.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Resource/pngtree-back-button-png-image_5403819-removebg-preview.png"))); // NOI18N
        QuayVe.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                QuayVeActionPerformed(evt);
            }
        });
        getContentPane().add(QuayVe, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 110, 25, 26));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel1.setText("Bàn:");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(14, 20, -1, -1));

        NhapBan.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        NhapBan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NhapBanActionPerformed(evt);
            }
        });
        getContentPane().add(NhapBan, new org.netbeans.lib.awtextra.AbsoluteConstraints(46, 17, 105, -1));

        ThanhToan.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        ThanhToan.setText("Thanh toán");
        ThanhToan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ThanhToanActionPerformed(evt);
            }
        });
        getContentPane().add(ThanhToan, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 61, -1, 35));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Resource/pngtree-geometric-pattern-white-gold-minimalist-creative-background-image_879782.jpg"))); // NOI18N
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 370, 140));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public double tinhTongTienBan(String idBan) {
        double tong = 0;
        boolean dangDoc = false;

        try (BufferedReader reader = new BufferedReader(new FileReader("D:\\netbean\\DoAn\\Java\\src\\Data\\DatHang.txt"))) {
            String idBan1;
            while ((idBan1 = reader.readLine()) != null) {
                idBan1 = idBan1.trim();

                if (idBan1.equals(idBan)) {
                    dangDoc = true;
                    continue;
                }

                if (idBan1.equals("-----")) {
                    dangDoc = false;
                    continue;
                }

                if (dangDoc) {
                    DoVat dv = menu.timTheoId(idBan1);
                    if (dv != null) {
                        tong += dv.getGiaTien();
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Lỗi đọc file DatHang.txt: " + e.getMessage());
        }

        return tong;
    }


    private void QuayVeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_QuayVeActionPerformed
        FrameThuChi frame = new FrameThuChi();
        frame.setVisible(true);
        setVisible(false);
    }//GEN-LAST:event_QuayVeActionPerformed

    private void NhapBanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NhapBanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_NhapBanActionPerformed

    private void ThanhToanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ThanhToanActionPerformed
        String maBan = NhapBan.getText().trim();
        BanAn ban = Ban.timBan(maBan);

        if (ban == null) {
            JOptionPane.showMessageDialog(this, "Không tìm thấy bàn: " + maBan);
            return;
        }

        if (ban.isTinhTrang()) {
            JOptionPane.showMessageDialog(this, "Bàn này đang trống, không cần thanh toán.");
            return;
        }

        double tongTien = tinhTongTienBan(maBan);

        int xacNhan = JOptionPane.showConfirmDialog(this,
                "Tổng tiền: " + tongTien + " VND\nXác nhận thanh toán?",
                "Thanh toán",
                JOptionPane.YES_NO_OPTION);

        if (xacNhan == JOptionPane.YES_OPTION) {

            Ban.setTraBan(maBan);
            Ban.luuQuanLyBan("D:\\netbean\\DoAn\\Java\\src\\Data\\QuanLyBan.txt");
            xoaDatHangTheoBan(maBan);
            luuDoanhThu(maBan, tongTien);
            JOptionPane.showMessageDialog(this, "Đã thanh toán xong bàn " + maBan);
            NhapBan.setText("");
        }
    }//GEN-LAST:event_ThanhToanActionPerformed

    public void luuDoanhThu(String maBan, double tongTien) {
        String ngay = java.time.LocalDate.now().toString();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("D:\\netbean\\DoAn\\Java\\src\\Data\\DoanhThu\\DoanhThu_" + ngay + ".txt", true))) {
            writer.write("Ngày: " + ngay);
            writer.write("\nBàn: " + maBan);
            writer.write("\nTổng tiền: " + tongTien + " VND");
            writer.write("\n-----------------------------\n");
        } catch (IOException e) {
            System.out.println("Lỗi ghi file DoanhThu.txt: " + e.getMessage());
        }
    }

    public void xoaDatHangTheoBan(String maBan) {
        File file = new File("D:\\netbean\\DoAn\\Java\\src\\Data\\DatHang.txt");
        ArrayList<String> lines = new ArrayList<>();
        boolean dangXoa = false;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().equals(maBan)) {
                    dangXoa = true;
                    continue;
                }
                if (line.trim().equals("-----")) {
                    dangXoa = false;
                    continue;
                }
                if (!dangXoa) {
                    lines.add(line);
                }
            }
        } catch (IOException e) {
            System.out.println("Lỗi đọc file DatHang.txt: " + e.getMessage());
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (String l : lines) {
                writer.write(l);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Lỗi ghi file DatHang.txt: " + e.getMessage());
        }
    }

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
        java.awt.EventQueue.invokeLater(() -> new FrameThuChi_1().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField NhapBan;
    private javax.swing.JButton QuayVe;
    private javax.swing.JButton ThanhToan;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    // End of variables declaration//GEN-END:variables
}
