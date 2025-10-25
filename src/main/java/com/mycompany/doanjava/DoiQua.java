/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.doanjava;

import com.mycompany.doanjava.controller.GiftControl;
import com.mycompany.doanjava.model.Customer;
import com.mycompany.doanjava.model.Gift;
import com.mycompany.doanjava.model.Score;
import com.mycompany.doanjava.model.User;
import com.mycompany.doanjava.util.HibernateUtil;
import java.awt.Component;
import java.awt.FlowLayout;
import java.util.List;
import javax.swing.JOptionPane;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author USER
 */
public class DoiQua extends javax.swing.JFrame {
private MainKhachHang parentForm;
    private User currentUser;
    private Customer currentCustomer;
    private Score currentScore;
    private int userPoints = 0; // Lưu điểm của người dùng

    public DoiQua(MainKhachHang parent, User user) {
        this.parentForm = parent;
        this.currentUser = user;

        initComponents(); // Gọi hàm của NetBeans
        this.setLocationRelativeTo(null); // Căn giữa
        
        // Cấu hình jPanel1 (panel chứa quà)
        // Dùng FlowLayout để tự động xếp các ô vuông
        jPanel1.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10)); 

        // Tải dữ liệu
        loadUserScore();
        loadGiftList();
         try {
        com.formdev.flatlaf.FlatDarkLaf.setup();
        javax.swing.UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatDarkLaf());
    } catch (Exception ex) {
        System.err.println("Không thể khởi động FlatLaf!");
    }
    }
    private void loadUserScore() {
       // Nếu không có người dùng, không làm gì cả
    if (currentUser == null) {
        return;
    }
    
    Session session = null;
    try {
        session = HibernateUtil.getSessionFactory().openSession();
        
        // 1. Lấy Customer từ UserID
        currentCustomer = session.createQuery("FROM Customer c WHERE c.user.userID = :userId", Customer.class)
                                 .setParameter("userId", currentUser.getUserID())
                                 .uniqueResult();
        
        if (currentCustomer == null) {
             this.userPoints = 0;
             System.err.println("Không tìm thấy Customer cho UserID: " + currentUser.getUserID());
             return;
        }
        currentScore = session.createQuery("FROM Score s WHERE s.customer.PatientID = :customerId", Score.class)
                              .setParameter("customerId", currentCustomer.getPatientID())
                              .uniqueResult();
        
        // 3. Cập nhật điểm
        if (currentScore != null) {
            this.userPoints = currentScore.getPoints();
        } else {
            this.userPoints = 0; // Mặc định là 0 điểm nếu chưa có trong bảng Score
        }
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Lỗi khi tải điểm: " + e.getMessage());
    } finally {
        if (session != null) session.close();
    }
    }
    private void loadGiftList() {
        Session session = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            List<Gift> giftList = session.createQuery("FROM Gift", Gift.class).list();
            
            jPanel1.removeAll(); // Xóa quà cũ (nếu có)
            
            for (Gift gift : giftList) {
                GiftControl giftControl = new GiftControl(gift, this);
                jPanel1.add(giftControl);
            }
            
            updateAllButtonStates(); // Cập nhật trạng thái các nút đổi quà

            jPanel1.revalidate();
            jPanel1.repaint();
            
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi tải danh sách quà.");
        } finally {
            if (session != null) session.close();
        }
    }
    public void attemptRedeem(Gift gift) {
        // 1. Kiểm tra lại điểm (cho chắc)
        if (userPoints < gift.getDiem()) {
            JOptionPane.showMessageDialog(this, "Bạn không đủ điểm để đổi quà này!", "Không Đủ Điểm", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // 2. Xác nhận đổi quà
        int confirm = JOptionPane.showConfirmDialog(this,
                String.format("Bạn có chắc muốn dùng %d điểm để đổi lấy '%s' không?", gift.getDiem(), gift.getTenQua()),
                "Xác Nhận Đổi Quà",
                JOptionPane.YES_NO_OPTION);
        
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        // 3. Tiến hành trừ điểm trong DB
        Session session = null;
        Transaction tx = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tx = session.beginTransaction();
            
            // Lấy lại đối tượng Score (hoặc tạo mới nếu chưa có)
            if (currentScore == null) {
                // Trường hợp này không thể xảy ra nếu userPoints > 0, nhưng vẫn kiểm tra
                 currentScore = new Score();
                 currentScore.setCustomer(currentCustomer);
                 currentScore.setPoints(0); 
                 session.persist(currentScore); // Tạo mới nếu chưa có
            } else {
                 // Tải lại score trong session này để tránh lỗi
                 currentScore = session.get(Score.class, currentScore.getScoreID());
            }

            int newPoints = currentScore.getPoints() - gift.getDiem();
            currentScore.setPoints(newPoints); // Trừ điểm
            
            session.merge(currentScore); // Cập nhật điểm
            tx.commit();
            
            // 4. Cập nhật UI
            this.userPoints = newPoints; // Cập nhật biến điểm nội bộ
            updateAllButtonStates(); // Cập nhật lại tất cả các nút
            
            JOptionPane.showMessageDialog(this, "Đổi quà '" + gift.getTenQua() + "' thành công!");

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi đổi quà. Vui lòng thử lại.", "Lỗi Giao Dịch", JOptionPane.ERROR_MESSAGE);
        } finally {
            if (session != null) session.close();
        }
    }
    private void updateAllButtonStates() {
        for (Component comp : jPanel1.getComponents()) {
            if (comp instanceof GiftControl) {
                ((GiftControl) comp).updateButtonState(this.userPoints);
            }
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        bt_thoat = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 566, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 416, Short.MAX_VALUE)
        );

        jScrollPane1.setViewportView(jPanel1);

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel1.setText("Đổi điểm thưởng khách hàng SunLight");

        bt_thoat.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-exit-32.png"))); // NOI18N
        bt_thoat.setText("Thoát");
        bt_thoat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_thoatActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(bt_thoat)
                .addGap(33, 33, 33)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 572, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(bt_thoat, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jLabel1)))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 422, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void bt_thoatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_thoatActionPerformed
        this.dispose();
        parentForm.setVisible(true);
    }//GEN-LAST:event_bt_thoatActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bt_thoat;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
