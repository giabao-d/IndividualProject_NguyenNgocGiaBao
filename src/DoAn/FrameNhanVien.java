package DoAn;

import java.awt.GridLayout;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class FrameNhanVien extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrameNhanVien.class.getName());

    QuanLyNhanVien nv = new QuanLyNhanVien();

    public FrameNhanVien() {
        nv.docNhanVien("D:\\netbean\\DoAn\\Java\\src\\Data\\QuanLyNhanVien.txt");
        initComponents();
        bangNhanVien();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        QuayVe = new javax.swing.JButton();
        ThemNhanVien = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        OutNhanVien = new javax.swing.JTextArea();
        SuaNhanVien = new javax.swing.JButton();
        XoaNhanVien = new javax.swing.JButton();
        DanhNhanVien = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Nhân viên");
        jLabel1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 717, 42));

        QuayVe.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        QuayVe.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Resource/pngtree-back-button-png-image_5403819-removebg-preview.png"))); // NOI18N
        QuayVe.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                QuayVeActionPerformed(evt);
            }
        });
        getContentPane().add(QuayVe, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 291, 25, 26));

        ThemNhanVien.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        ThemNhanVien.setText("Thêm");
        ThemNhanVien.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ThemNhanVienActionPerformed(evt);
            }
        });
        getContentPane().add(ThemNhanVien, new org.netbeans.lib.awtextra.AbsoluteConstraints(491, 81, 87, 41));

        OutNhanVien.setColumns(20);
        OutNhanVien.setRows(5);
        jScrollPane1.setViewportView(OutNhanVien);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 60, 458, 215));

        SuaNhanVien.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        SuaNhanVien.setText("Sửa");
        SuaNhanVien.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SuaNhanVienActionPerformed(evt);
            }
        });
        getContentPane().add(SuaNhanVien, new org.netbeans.lib.awtextra.AbsoluteConstraints(606, 81, 87, 41));

        XoaNhanVien.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        XoaNhanVien.setText("Xóa");
        XoaNhanVien.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                XoaNhanVienActionPerformed(evt);
            }
        });
        getContentPane().add(XoaNhanVien, new org.netbeans.lib.awtextra.AbsoluteConstraints(491, 206, 87, 41));

        DanhNhanVien.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        DanhNhanVien.setText("Đánh giá");
        DanhNhanVien.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DanhNhanVienActionPerformed(evt);
            }
        });
        getContentPane().add(DanhNhanVien, new org.netbeans.lib.awtextra.AbsoluteConstraints(606, 206, -1, 41));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Resource/pngtree-geometric-pattern-white-gold-minimalist-creative-background-image_879782.jpg"))); // NOI18N
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 40, 720, 280));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void QuayVeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_QuayVeActionPerformed
        Frame frame = new Frame();
        frame.setVisible(true);
        setVisible(false);
    }//GEN-LAST:event_QuayVeActionPerformed

    private void ThemNhanVienActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ThemNhanVienActionPerformed

        JTextField tenField = new JTextField();
        JTextField luongField = new JTextField();

        JPanel panel = new JPanel(new GridLayout(3, 2));

        panel.add(new JLabel("Tên NV:"));
        panel.add(tenField);
        panel.add(new JLabel("Lương:"));
        panel.add(luongField);

        int ok = JOptionPane.showConfirmDialog(this, panel, "Thêm nhân viên", JOptionPane.OK_CANCEL_OPTION);
        if (ok == JOptionPane.OK_OPTION) {
            try {

                String ten = tenField.getText().trim();
                double luong = Double.parseDouble(luongField.getText().trim());

                if ( ten.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Không được để trống!");
                    return;
                }
                if (luong <= 0) {
                    JOptionPane.showMessageDialog(this, "Lương phải lớn hơn 0!");
                    return;
                }

                NhanVien nvv = new NhanVien();

                nvv.setTen(ten);
                nvv.setLuong(luong);
                nvv.setXepHang("A");
                nv.themNv(nvv);
                nv.luuNhanVIen("D:\\netbean\\DoAn\\Java\\src\\Data\\QuanLyNhanVien.txt");

                JOptionPane.showMessageDialog(this, "Thêm nhân viên thành công!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Lương không hợp lệ!");
            }
        }
        bangNhanVien();
    }//GEN-LAST:event_ThemNhanVienActionPerformed

    private void SuaNhanVienActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SuaNhanVienActionPerformed
        JTextField maField = new JTextField();
        JTextField tenField = new JTextField();
        JTextField luongField = new JTextField();

        JPanel panelSua = new JPanel(new GridLayout(3, 2));
        panelSua.add(new JLabel("Mã nhân viên:"));
        panelSua.add(maField);
        panelSua.add(new JLabel("Tên mới:"));
        panelSua.add(tenField);
        panelSua.add(new JLabel("Lương mới:"));
        panelSua.add(luongField);

        int ok = JOptionPane.showConfirmDialog(this, panelSua, "Sửa nhân viên", JOptionPane.OK_CANCEL_OPTION);
        if (ok == JOptionPane.OK_OPTION) {
            String ma = maField.getText().trim();
            String ten = tenField.getText().trim();
            String luongStr = luongField.getText().trim();

            if (ma.isEmpty() || ten.isEmpty() || luongStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin!");
                return;
            }

            try {
                double luong = Double.parseDouble(luongStr);
                if (luong <= 0) {
                    JOptionPane.showMessageDialog(this, "Lương phải lớn hơn 0!");
                    return;
                }

                for (NhanVien nvv : nv.getDS()) {
                    if (nvv.getMaNv().equals(ma)) {
                        nvv.setTen(ten);
                        nvv.setLuong(luong);
                        nv.luuNhanVIen("D:\\netbean\\DoAn\\Java\\src\\Data\\QuanLyNhanVien.txt");
                        JOptionPane.showMessageDialog(this, "Sửa nhân viên thành công!");
                        bangNhanVien();
                        return;
                    }
                }

                JOptionPane.showMessageDialog(this, "Không tìm thấy nhân viên để sửa!");
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Lương phải là số!");
            }
        }
        
    }//GEN-LAST:event_SuaNhanVienActionPerformed

    private void XoaNhanVienActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_XoaNhanVienActionPerformed
        JTextField maField = new JTextField();
        JPanel panelXoa = new JPanel(new GridLayout(1, 2));
        panelXoa.add(new JLabel("Mã nhân viên:"));
        panelXoa.add(maField);

        int ok = JOptionPane.showConfirmDialog(this, panelXoa, "Xóa nhân viên", JOptionPane.OK_CANCEL_OPTION);
        if (ok == JOptionPane.OK_OPTION) {
            String ma = maField.getText().trim();
            if (ma.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập mã nhân viên!");
                return;
            }

            boolean kq = nv.xoaNv(ma);
            if (kq) {
                nv.luuNhanVIen("D:\\netbean\\DoAn\\Java\\src\\Data\\QuanLyNhanVien.txt");
                JOptionPane.showMessageDialog(this, "Xóa nhân viên thành công!");
            } else {
                JOptionPane.showMessageDialog(this, "Không tìm thấy nhân viên để xóa!");
            }
        }
        bangNhanVien();
    }//GEN-LAST:event_XoaNhanVienActionPerformed

    private void DanhNhanVienActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DanhNhanVienActionPerformed
        JTextField maField = new JTextField();
        String[] hangOptions = {"A", "B", "C", "D"};
        JComboBox<String> cbHang = new JComboBox<>(hangOptions);

        JPanel panelDanhGia = new JPanel(new GridLayout(2, 2));
        panelDanhGia.add(new JLabel("Mã nhân viên:"));
        panelDanhGia.add(maField);
        panelDanhGia.add(new JLabel("Xếp hạng mới:"));
        panelDanhGia.add(cbHang);

        int ok = JOptionPane.showConfirmDialog(this, panelDanhGia, "Đánh giá nhân viên", JOptionPane.OK_CANCEL_OPTION);
        if (ok == JOptionPane.OK_OPTION) {
            String ma = maField.getText().trim();
            String hangMoi = cbHang.getSelectedItem().toString().trim().toUpperCase();

            if (ma.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập mã nhân viên!");
                return;
            }

            if (!hangMoi.matches("[ABCD]")) {
                JOptionPane.showMessageDialog(this, "Xếp hạng không hợp lệ! Chỉ nhận A, B, C, D.");
                return;
            }

            for (NhanVien nvv : nv.getDS()) {
                if (nvv.getMaNv().equals(ma)) {
                    nvv.setXepHang(hangMoi);
                    nv.luuNhanVIen("D:\\netbean\\DoAn\\Java\\src\\Data\\QuanLyNhanVien.txt");
                    JOptionPane.showMessageDialog(this, "Đã cập nhật hạng cho nhân viên " + ma);
                    bangNhanVien();
                    return;
                }
            }

            JOptionPane.showMessageDialog(this, "Không tìm thấy nhân viên để đánh giá!");
        }
        
    }//GEN-LAST:event_DanhNhanVienActionPerformed

    private void bangNhanVien() {
        OutNhanVien.setText("");
        for (NhanVien nvv : nv.getDS()) {
            OutNhanVien.append("Id: " + nvv.getMaNv());
            OutNhanVien.append("\nTên: " + nvv.getTen());
            OutNhanVien.append("\nLương: " + nvv.getLuong());
            OutNhanVien.append("\nXếp hạng: " + nvv.getXepHang() + "\n\n");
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
        java.awt.EventQueue.invokeLater(() -> new FrameNhanVien().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton DanhNhanVien;
    private javax.swing.JTextArea OutNhanVien;
    private javax.swing.JButton QuayVe;
    private javax.swing.JButton SuaNhanVien;
    private javax.swing.JButton ThemNhanVien;
    private javax.swing.JButton XoaNhanVien;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
