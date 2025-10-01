
package DoAn;


public class FrameDatHang extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrameDatHang.class.getName());

    QuanLyBan Ban = new QuanLyBan();
    
    
    public FrameDatHang() {
        
        Ban.docQuanLyBan("D:\\netbean\\DoAn\\Java\\src\\Data\\QuanLyBan.txt");
        initComponents();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        QuayVe = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        Dat = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        outBan = new javax.swing.JTextArea();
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
        getContentPane().add(QuayVe, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 274, 25, 26));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Đặt hàng");
        jLabel1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 749, -1));

        Dat.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        Dat.setText("Đặt");
        Dat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DatActionPerformed(evt);
            }
        });
        getContentPane().add(Dat, new org.netbeans.lib.awtextra.AbsoluteConstraints(536, 51, 195, 165));

        outBan.setColumns(20);
        outBan.setRows(5);
        outBan.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                outBanAncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        jScrollPane1.setViewportView(outBan);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 42, 518, 193));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Resource/pngtree-geometric-pattern-white-gold-minimalist-creative-background-image_879782.jpg"))); // NOI18N
        jLabel2.setText("jLabel2");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 34, 750, 270));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void QuayVeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_QuayVeActionPerformed
        Frame frame = new Frame();
        frame.setVisible(true);
        setVisible(false);
        Ban.luuQuanLyBan("D:\\netbean\\DoAn\\Java\\src\\Data\\QuanlyBan.txt");
    }//GEN-LAST:event_QuayVeActionPerformed

    private void DatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DatActionPerformed
        FrameDatHang_1 frame = new FrameDatHang_1(Ban);
        frame.setVisible(true);
        setVisible(false);
    }//GEN-LAST:event_DatActionPerformed

    private void outBanAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_outBanAncestorAdded
        for(BanAn ban : Ban.getDsBan()){
            outBan.append("Id: " + ban.getIdBan() + "\n");
            if(ban.isTinhTrang()){
                outBan.append("Tình trạng: Trống" + "\n\n");
            }
            else{
                outBan.append("Tình trạng: Đã đặt" + "\n\n");
            }
            
        }
    }//GEN-LAST:event_outBanAncestorAdded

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
        java.awt.EventQueue.invokeLater(() -> new FrameDatHang().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Dat;
    private javax.swing.JButton QuayVe;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea outBan;
    // End of variables declaration//GEN-END:variables
}
