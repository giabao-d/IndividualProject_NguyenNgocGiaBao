package DoAn;

import java.awt.GridLayout;
import java.awt.HeadlessException;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class FrameMenu extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Frame.class.getName());

    private final Menu menu = new Menu();

    public FrameMenu() {
        initComponents();
        menu.docTuFile("D:\\netbean\\DoAn\\Java\\src\\Data\\menu.txt");
        capNhatMenu();

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        QuayVe = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        MenuDisplay = new javax.swing.JTextArea();
        NhapMenu = new javax.swing.JButton();
        ChinhSuaMenu = new javax.swing.JButton();
        XoaMenu = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Danh mục");
        jLabel1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 626, 38));

        QuayVe.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        QuayVe.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Resource/pngtree-back-button-png-image_5403819-removebg-preview.png"))); // NOI18N
        QuayVe.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                QuayVeActionPerformed(evt);
            }
        });
        getContentPane().add(QuayVe, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 293, 25, 26));

        MenuDisplay.setColumns(20);
        MenuDisplay.setRows(5);
        jScrollPane1.setViewportView(MenuDisplay);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 44, 425, 213));

        NhapMenu.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        NhapMenu.setText("Nhập thêm");
        NhapMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NhapMenuActionPerformed(evt);
            }
        });
        getContentPane().add(NhapMenu, new org.netbeans.lib.awtextra.AbsoluteConstraints(475, 44, -1, -1));

        ChinhSuaMenu.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        ChinhSuaMenu.setText("Chỉnh sửa");
        ChinhSuaMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChinhSuaMenuActionPerformed(evt);
            }
        });
        getContentPane().add(ChinhSuaMenu, new org.netbeans.lib.awtextra.AbsoluteConstraints(475, 138, -1, -1));

        XoaMenu.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        XoaMenu.setText("Xóa");
        XoaMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                XoaMenuActionPerformed(evt);
            }
        });
        getContentPane().add(XoaMenu, new org.netbeans.lib.awtextra.AbsoluteConstraints(475, 230, 92, -1));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Resource/pngtree-geometric-pattern-white-gold-minimalist-creative-background-image_879782.jpg"))); // NOI18N
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 40, 630, 280));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void QuayVeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_QuayVeActionPerformed
        
        menu.luuRaFile("D:\\netbean\\DoAn\\Java\\src\\Data\\menu.txt");
        Frame frame = new Frame();
        frame.setVisible(true);
        setVisible(false);
    }//GEN-LAST:event_QuayVeActionPerformed

    private void NhapMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NhapMenuActionPerformed
        JTextField tenField = new JTextField();
        JTextField giaField = new JTextField();
        JPanel panel = new JPanel(new GridLayout(2, 2));
        panel.add(new JLabel("Tên món:"));
        panel.add(tenField);
        panel.add(new JLabel("Giá tiền:"));
        panel.add(giaField);

        int ok = JOptionPane.showConfirmDialog(this, panel, "Thêm món", JOptionPane.OK_CANCEL_OPTION);
        if (ok == JOptionPane.OK_OPTION) {
            try {
                String ten = tenField.getText().trim();
                double gia = Double.parseDouble(giaField.getText().trim());
                if (gia <= 0) {
                    JOptionPane.showMessageDialog(this, "Giá tiền phải lớn hơn 0!");
                    return;
                }

                DoVat dv = new DoVat();
                dv.setTen(ten);
                dv.setGiaTien(gia);
                boolean them = menu.themMon(dv);
                if (them) {
                    capNhatMenu();
                } else {
                    JOptionPane.showMessageDialog(this, "Tên món đã tồn tại!");
                }
            } catch (HeadlessException | NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Giá không hợp lệ!");
            }
        }
        menu.luuRaFile("D:\\netbean\\DoAn\\Java\\src\\Data\\menu.txt");

    }//GEN-LAST:event_NhapMenuActionPerformed

    private void XoaMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_XoaMenuActionPerformed
        String id = JOptionPane.showInputDialog(this, "Nhập ID món cần xóa:");
        if (id == null || id.isEmpty()) {
            return;
        }
        boolean xoa = menu.xoaTheoId(id);
        if (xoa) {
            capNhatMenu();
        } else {
            JOptionPane.showMessageDialog(this, "Không tìm thấy món có ID đó!");
        }
        menu.luuRaFile("D:\\netbean\\DoAn\\Java\\src\\Data\\menu.txt");
        capNhatMenu();
    }//GEN-LAST:event_XoaMenuActionPerformed

    private void ChinhSuaMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChinhSuaMenuActionPerformed
        String id = JOptionPane.showInputDialog(this, "Nhập ID món cần sửa:");
        if (id == null || id.isEmpty()) {
            return;
        }

        DoVat dv = menu.timTheoId(id);
        if (dv == null) {
            JOptionPane.showMessageDialog(this, "Không tìm thấy món có ID đó!");
            return;
        }

        JTextField tenField = new JTextField(dv.getTen());
        JTextField giaField = new JTextField(String.valueOf(dv.getGiaTien()));
        JPanel panel = new JPanel(new GridLayout(2, 2));
        panel.add(new JLabel("Tên mới:"));
        panel.add(tenField);
        panel.add(new JLabel("Giá mới:"));
        panel.add(giaField);

        int ok = JOptionPane.showConfirmDialog(this, panel, "Chỉnh sửa món", JOptionPane.OK_CANCEL_OPTION);
        if (ok == JOptionPane.OK_OPTION) {
            try {
                dv.setTen(tenField.getText().trim());
                dv.setGiaTien(Double.parseDouble(giaField.getText().trim()));
                capNhatMenu();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Giá không hợp lệ!");
            }
        }
        menu.luuRaFile("D:\\netbean\\DoAn\\Java\\src\\Data\\menu.txt");
        capNhatMenu();
    }//GEN-LAST:event_ChinhSuaMenuActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new FrameMenu().setVisible(true));
    }

    private void capNhatMenu() {
        MenuDisplay.setText("");
        for (DoVat dv : menu.getDS()) {
            MenuDisplay.append("Id: " + dv.getId() + "\n");
            MenuDisplay.append("Tên: " + dv.getTen() + "\n");
            MenuDisplay.append("Giá: " + dv.getGiaTien() + " VND\n\n");
        }
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ChinhSuaMenu;
    private javax.swing.JTextArea MenuDisplay;
    private javax.swing.JButton NhapMenu;
    private javax.swing.JButton QuayVe;
    private javax.swing.JButton XoaMenu;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
