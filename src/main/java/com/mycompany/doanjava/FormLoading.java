/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.doanjava;
import com.mycompany.doanjava.model.User;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import javax.swing.Timer;
/**
 *
 * @author USER
 */
public class FormLoading extends javax.swing.JFrame {
    private Timer timer;
    private int progressValue = 0;
    private User loggedInUser;
    public FormLoading(User user) { 
        initComponents();
         this.loggedInUser = user;
        this.setLocationRelativeTo(null);
        
        jProgressBar1.setStringPainted(true);

        timer = new Timer(30, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                progressValue++;
                jProgressBar1.setValue(progressValue);
                if (progressValue >= 100) {
                    timer.stop();
                    dispose();
                    String userRole = loggedInUser.getRole();
                   if (userRole.equals("KhachHang")) {
                         new MainKhachHang(loggedInUser).setVisible(true);
                    }   else {
                    new FormNVvaQL(loggedInUser).setVisible(true);
                    }
                }
            }
        });
        timer.start(); 
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jProgressBar1 = new javax.swing.JProgressBar();
        jPictureBox1 = new com.mycompany.doanjava.custom.JPictureBox();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jProgressBar1.setForeground(new java.awt.Color(102, 255, 0));
        getContentPane().add(jProgressBar1, new org.netbeans.lib.awtextra.AbsoluteConstraints(-7, 400, 700, 80));

        javax.swing.GroupLayout jPictureBox1Layout = new javax.swing.GroupLayout(jPictureBox1);
        jPictureBox1.setLayout(jPictureBox1Layout);
        jPictureBox1Layout.setHorizontalGroup(
            jPictureBox1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 690, Short.MAX_VALUE)
        );
        jPictureBox1Layout.setVerticalGroup(
            jPictureBox1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );

        getContentPane().add(jPictureBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 690, 400));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
         jPictureBox1.setSizeMode(com.mycompany.doanjava.custom.JPictureBox.SizeMode.STRETCH);
         URL url = getClass().getResource("/Picture/Loading.png");
    System.out.println("URL ảnh: " + url);
    if (url != null) {
        jPictureBox1.setImage(new javax.swing.ImageIcon(url).getImage());
    } else {
        System.out.println("❌ Không tìm thấy ảnh!");
    }
    }//GEN-LAST:event_formWindowOpened

    /**
     * @param args the command line arguments
     */
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.mycompany.doanjava.custom.JPictureBox jPictureBox1;
    private javax.swing.JProgressBar jProgressBar1;
    // End of variables declaration//GEN-END:variables
}
