/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.doanjava;

import com.mycompany.doanjava.model.Customer;
import com.mycompany.doanjava.model.Feedback;
import com.mycompany.doanjava.model.User;
import com.mycompany.doanjava.util.HibernateUtil;
import java.awt.Image;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author USER
 */
public class DanhGia extends javax.swing.JFrame {

    private int rating = 0;
    private MainKhachHang parentForm;
    private User currentUser;
    private Customer currentCustomer;

    private List<ImageIcon> bannerImages = new ArrayList<>();
    private int currentBannerIndex = 0;
    private Timer bannerTimer;

    public DanhGia(MainKhachHang parent, User user) {
    this.parentForm = parent;
    this.currentUser = user; // Lưu user lại

    initComponents();
    this.setLocationRelativeTo(null);
    
    // Tải thông tin Customer tương ứng với User
    loadCustomerData(); // << THÊM DÒNG NÀY
    
    addStarEvents(); // Gán sự kiện cho sao
    setStars(0);     // Ban đầu sao rỗng
    SwingUtilities.invokeLater(this::initBanner);
    }

    public DanhGia() {
        initComponents();
        this.setLocationRelativeTo(null);
        addStarEvents();
        setStars(0);
        SwingUtilities.invokeLater(this::initBanner);
    }

    // ------------------ STAR RATING ------------------

    private void setStars(int count) {
        try {
            for (int i = 1; i <= 5; i++) {
                JLabel lbl = (JLabel) this.getClass().getDeclaredField("sao" + i).get(this);
                if (i <= count) {
                    lbl.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/star.png")));
                } else {
                    lbl.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/emptystar.png")));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void addStarEvents() {
        try {
            for (int i = 1; i <= 5; i++) {
                JLabel lbl = (JLabel) this.getClass().getDeclaredField("sao" + i).get(this);
                final int starIndex = i;
                lbl.addMouseListener(new java.awt.event.MouseAdapter() {
                    @Override
                    public void mouseClicked(java.awt.event.MouseEvent evt) {
                        rating = starIndex;
                        setStars(rating);
                    }

                    @Override
                    public void mouseEntered(java.awt.event.MouseEvent evt) {
                        setStars(starIndex);
                    }

                    @Override
                    public void mouseExited(java.awt.event.MouseEvent evt) {
                        setStars(rating);
                    }
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ------------------ BANNER ------------------

    private void initBanner() {
        String resourcePath = "/banner";
        URL bannerFolderUrl = getClass().getResource(resourcePath);

        if (bannerFolderUrl == null) {
            System.err.println("Không tìm thấy thư mục resources: " + resourcePath);
            return;
        }

        File folder;
        try {
            folder = new File(bannerFolderUrl.toURI());
        } catch (Exception e) {
            System.err.println("Lỗi khi truy cập thư mục banner: " + e.getMessage());
            return;
        }

        File[] files = folder.listFiles((dir, name) ->
                name.toLowerCase().endsWith(".jpg") || name.toLowerCase().endsWith(".png")
        );

        if (files == null || files.length == 0) {
            System.err.println("️ Không có ảnh nào trong thư mục " + resourcePath);
            return;
        }

        int w = jPictureBox3.getWidth() > 0 ? jPictureBox3.getWidth() : 459;
        int h = jPictureBox3.getHeight() > 0 ? jPictureBox3.getHeight() : 168;

        for (File file : files) {
            try {
                URL fileUrl = file.toURI().toURL();
                ImageIcon icon = new ImageIcon(fileUrl);
                Image img = icon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
                bannerImages.add(new ImageIcon(img));
            } catch (Exception e) {
                System.err.println("Lỗi khi tải banner: " + file.getName());
            }
        }

        if (bannerImages.isEmpty()) return;

        showBannerImage();
        bannerTimer = new Timer(3000, e -> nextBannerImage());
        bannerTimer.start();
    }

    private void showBannerImage() {
        if (bannerImages.isEmpty()) return;
        ImageIcon icon = bannerImages.get(currentBannerIndex);
        jPictureBox3.setImage(icon.getImage());
        jPictureBox3.setSizeMode(com.mycompany.doanjava.custom.JPictureBox.SizeMode.STRETCH);
    }

    private void nextBannerImage() {
        if (bannerImages.isEmpty()) return;
        currentBannerIndex = (currentBannerIndex + 1) % bannerImages.size();
        showBannerImage();
    }
    private void loadCustomerData() {
    if (currentUser == null) {
        System.err.println("Không có người dùng để tải thông tin khách hàng.");
        return;
    }
    
    Session session = null;
    try {
        session = HibernateUtil.getSessionFactory().openSession();
        // Lấy Customer từ UserID
        currentCustomer = session.createQuery("FROM Customer c WHERE c.user.userID = :userId", Customer.class)
                                 .setParameter("userId", currentUser.getUserID())
                                 .uniqueResult();
        
        if (currentCustomer == null) {
             System.err.println("Không tìm thấy thông tin khách hàng cho UserID: " + currentUser.getUserID());
             // Bạn có thể vô hiệu hóa nút gửi nếu không có khách hàng
             bt_GuiDanhGia.setEnabled(false);
             jTextField1.setText("Lỗi: Không tìm thấy thông tin khách hàng.");
             jTextField1.setEnabled(false);
        }

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Lỗi khi tải thông tin khách hàng: " + e.getMessage());
    } finally {
        if (session != null) session.close();
    }
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        bt_GuiDanhGia = new javax.swing.JButton();
        bt_Thoat = new javax.swing.JButton();
        jPictureBox3 = new com.mycompany.doanjava.custom.JPictureBox();
        sao1 = new javax.swing.JLabel();
        sao5 = new javax.swing.JLabel();
        sao4 = new javax.swing.JLabel();
        sao2 = new javax.swing.JLabel();
        sao3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel1.setText("Đánh giá chất lượng dịch vụ.");

        bt_GuiDanhGia.setText("Gửi");
        bt_GuiDanhGia.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_GuiDanhGiaActionPerformed(evt);
            }
        });

        bt_Thoat.setText("Thoát");
        bt_Thoat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_ThoatActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPictureBox3Layout = new javax.swing.GroupLayout(jPictureBox3);
        jPictureBox3.setLayout(jPictureBox3Layout);
        jPictureBox3Layout.setHorizontalGroup(
            jPictureBox3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 401, Short.MAX_VALUE)
        );
        jPictureBox3Layout.setVerticalGroup(
            jPictureBox3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 193, Short.MAX_VALUE)
        );

        sao1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/emptystar.png"))); // NOI18N

        sao5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/emptystar.png"))); // NOI18N

        sao4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/emptystar.png"))); // NOI18N

        sao2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/emptystar.png"))); // NOI18N

        sao3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/emptystar.png"))); // NOI18N

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(242, 242, 242)
                .addComponent(bt_GuiDanhGia)
                .addGap(31, 31, 31)
                .addComponent(bt_Thoat)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTextField1)
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPictureBox3, javax.swing.GroupLayout.PREFERRED_SIZE, 401, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(41, 41, 41)
                .addComponent(sao1, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(sao2, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(sao3, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                .addComponent(sao4, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(sao5, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(23, 23, 23))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPictureBox3, javax.swing.GroupLayout.DEFAULT_SIZE, 193, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(9, 9, 9)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(sao1)
                            .addComponent(sao2)
                            .addComponent(sao3)
                            .addComponent(sao4)
                            .addComponent(sao5))
                        .addGap(0, 70, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTextField1, javax.swing.GroupLayout.DEFAULT_SIZE, 142, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(bt_GuiDanhGia)
                    .addComponent(bt_Thoat))
                .addGap(39, 39, 39))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void bt_GuiDanhGiaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_GuiDanhGiaActionPerformed
       String comment = jTextField1.getText().trim();
        if (comment.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập nội dung đánh giá.", "Chưa nhập", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (rating == 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn số sao đánh giá.", "Thiếu sao", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (currentUser == null || currentCustomer == null) {
            JOptionPane.showMessageDialog(this, "Lỗi thông tin người dùng. Không thể gửi đánh giá.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }
        Session session = null;
        Transaction tx = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tx = session.beginTransaction();

            Feedback feedback = new Feedback();
            feedback.setPatient(currentCustomer);
            feedback.setComment(comment);
            feedback.setRating(rating);
            feedback.setCreatedAt(new Date());

            session.persist(feedback);
            tx.commit();

            JOptionPane.showMessageDialog(this, "Gửi đánh giá thành công! Cảm ơn bạn đã góp ý.");
            jTextField1.setText("");
            rating = 0;
            setStars(0);
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi gửi đánh giá: " + e.getMessage(), "Lỗi Hệ Thống", JOptionPane.ERROR_MESSAGE);
        } finally {
            if (session != null) session.close();
        }
    }//GEN-LAST:event_bt_GuiDanhGiaActionPerformed

    private void bt_ThoatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_ThoatActionPerformed
        if (bannerTimer != null) {
            bannerTimer.stop(); 
        }
        this.dispose(); 
        if (parentForm != null) {
            parentForm.setVisible(true); 
            parentForm.refreshUserInfoIfNeeded(); 
        }
    }//GEN-LAST:event_bt_ThoatActionPerformed
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bt_GuiDanhGia;
    private javax.swing.JButton bt_Thoat;
    private javax.swing.JLabel jLabel1;
    private com.mycompany.doanjava.custom.JPictureBox jPictureBox3;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JLabel sao1;
    private javax.swing.JLabel sao2;
    private javax.swing.JLabel sao3;
    private javax.swing.JLabel sao4;
    private javax.swing.JLabel sao5;
    // End of variables declaration//GEN-END:variables
}
