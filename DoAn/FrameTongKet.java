package DoAn;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import javax.swing.JOptionPane;

public class FrameTongKet extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrameTongKet.class.getName());

    String ngayIn;
    int soHoaDon = 0;

    public FrameTongKet() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel1.setOpaque(true);
        QuayVe = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        OutTongKet = new javax.swing.JTextArea();
        jLabel2 = new javax.swing.JLabel();
        TongKet = new javax.swing.JButton();
        Ngay = new javax.swing.JTextField();
        KiemTra = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Tổng kết");
        jLabel1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 745, 64));

        QuayVe.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        QuayVe.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Resource/pngtree-back-button-png-image_5403819-removebg-preview.png"))); // NOI18N
        QuayVe.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                QuayVeActionPerformed(evt);
            }
        });
        getContentPane().add(QuayVe, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 416, -1, -1));

        OutTongKet.setColumns(20);
        OutTongKet.setRows(5);
        jScrollPane1.setViewportView(OutTongKet);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 104, 745, 306));

        jLabel2.setText("Ngày:");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 72, 31, -1));

        TongKet.setText("Tổng kết");
        TongKet.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TongKetActionPerformed(evt);
            }
        });
        getContentPane().add(TongKet, new org.netbeans.lib.awtextra.AbsoluteConstraints(663, 69, -1, -1));

        Ngay.setText("dd-MM-yyyy");
        getContentPane().add(Ngay, new org.netbeans.lib.awtextra.AbsoluteConstraints(43, 69, 109, -1));

        KiemTra.setText("Kiểm tra");
        KiemTra.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                KiemTraActionPerformed(evt);
            }
        });
        getContentPane().add(KiemTra, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 69, -1, -1));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Resource/pngtree-geometric-pattern-white-gold-minimalist-creative-background-image_879782.jpg"))); // NOI18N
        jLabel3.setText("jLabel3");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(-3, 60, 750, 400));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void KiemTraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_KiemTraActionPerformed
        setNgay();
        bangTongKet();
    }//GEN-LAST:event_KiemTraActionPerformed

    private void QuayVeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_QuayVeActionPerformed
        FrameThuChi frame = new FrameThuChi();
        frame.setVisible(true);
        setVisible(false);
    }//GEN-LAST:event_QuayVeActionPerformed

    private void TongKetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TongKetActionPerformed
        double tienNv = tinhTienTraNhanVien();
        double doanhThu = tongDoanhThu();
        double loiNhuan = doanhThu - tienNv;
        String fileTongKet = "D:\\netbean\\DoAn\\Java\\src\\Data\\TongKet\\TongKet_" + ngayIn + ".txt";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileTongKet))) {
            writer.write("Ngày tổng kết: " + ngayIn + "\n");
            writer.write("Số hóa đơn: " + soHoaDon + "\n");
            writer.write("Tổng doanh thu: " + doanhThu + " VND\n");
            writer.write("Tiền trả nhân viên: " + tienNv + " VND\n");
            writer.write("Lợi nhuận: " + loiNhuan + " VND\n");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Lỗi ghi file tổng kết: " + e.getMessage());
            return;
        }

        JOptionPane.showMessageDialog(this, "Đã lưu bảng tổng kết vào file: " + fileTongKet);
        soHoaDon = 0;
    }//GEN-LAST:event_TongKetActionPerformed

    public double tongDoanhThu() {
        double tong = 0;
        String tenFile = "D:\\netbean\\DoAn\\Java\\src\\Data\\DoanhThu\\DoanhThu_" + ngayIn + ".txt";

        try (BufferedReader reader = new BufferedReader(new FileReader(tenFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("Tổng tiền:")) {

                    String tienStr = line.replaceAll("[^0-9]", "");
                    if (!tienStr.isEmpty()) {
                        tong += Double.parseDouble(tienStr);
                        soHoaDon++;
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Lỗi đọc file doanh thu: " + e.getMessage());
        }

        return tong;

    }

    public double tinhTienTraNhanVien() {
        double tongLuong = 0;
        String tenFile = "D:\\netbean\\DoAn\\Java\\src\\Data\\QuanLyNhanVien.txt";

        try (BufferedReader reader = new BufferedReader(new FileReader(tenFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts.length >= 3) {
                    double luongNgay = Double.parseDouble(parts[2]);
                    tongLuong += luongNgay;
                }
            }
        } catch (IOException e) {
            System.out.println("Lỗi đọc file nhân viên: " + e.getMessage());
        }

        return tongLuong;
    }

    void bangTongKet() {
        double tienNv = tinhTienTraNhanVien();
        double doanhThu = tongDoanhThu();
        double loiNhuan = doanhThu - tienNv;
        OutTongKet.setText("");
        OutTongKet.append("Số hóa đơn: " + soHoaDon + "\n");
        OutTongKet.append("Tổng doanh thu: " + doanhThu + " VND\n");
        OutTongKet.append("Tiền trả nhân viên: " + tienNv + " VND\n");
        OutTongKet.append("Lợi nhuận: " + loiNhuan + " VND\n");

    }

    void setNgay() {
        try {
            DateTimeFormatter inputFormat = DateTimeFormatter.ofPattern("d-M-yyyy");
            LocalDate date = LocalDate.parse(Ngay.getText().trim(), inputFormat);
            ngayIn = date.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Định dạng ngày không hợp lệ. Vui lòng nhập theo kiểu dd-MM-yyyy");
            return;
        }

        String tenFile = "D:\\netbean\\DoAn\\Java\\src\\DoanhThu\\Data\\DoanhThu_" + ngayIn + ".txt";
        File file = new File(tenFile);

        if (!file.exists()) {
            return;
        }

    }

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
        java.awt.EventQueue.invokeLater(() -> new FrameTongKet().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton KiemTra;
    private javax.swing.JTextField Ngay;
    private javax.swing.JTextArea OutTongKet;
    private javax.swing.JButton QuayVe;
    private javax.swing.JButton TongKet;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
