/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.doanjava;

import com.mycompany.doanjava.model.Customer;
import com.mycompany.doanjava.model.Staff;
import com.mycompany.doanjava.model.User;
import com.mycompany.doanjava.util.EmailUtil;
import java.net.URL;
import java.security.SecureRandom; 
import javax.swing.JOptionPane;
import org.mindrot.jbcrypt.BCrypt;

/**
 *
 * @author USER
 */
public class Register extends javax.swing.JFrame {


    public Register() {
        initComponents();
        this.setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bt_DN = new javax.swing.JButton();
        txt_TK = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jPictureBox1 = new com.mycompany.doanjava.custom.JPictureBox();
        txt_MK = new javax.swing.JPasswordField();
        bt_QMK = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txt_MK2 = new javax.swing.JPasswordField();
        jLabel5 = new javax.swing.JLabel();
        cb_Role = new javax.swing.JComboBox<>();
        txt_OTP = new javax.swing.JPasswordField();
        jLabel6 = new javax.swing.JLabel();
        bt_MaOTP = new javax.swing.JButton();
        bt_DK = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        bt_DN.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        bt_DN.setText("Đăng nhập");
        bt_DN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_DNActionPerformed(evt);
            }
        });
        getContentPane().add(bt_DN, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 400, 110, 50));

        txt_TK.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        getContentPane().add(txt_TK, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 80, 168, 50));

        jLabel2.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel2.setText("Mật Khẩu");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 150, -1, 40));

        jLabel3.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel3.setText("Email");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, -1, 40));

        jPictureBox1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        javax.swing.GroupLayout jPictureBox1Layout = new javax.swing.GroupLayout(jPictureBox1);
        jPictureBox1.setLayout(jPictureBox1Layout);
        jPictureBox1Layout.setHorizontalGroup(
            jPictureBox1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 296, Short.MAX_VALUE)
        );
        jPictureBox1Layout.setVerticalGroup(
            jPictureBox1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 516, Short.MAX_VALUE)
        );

        getContentPane().add(jPictureBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 0, 300, 520));

        txt_MK.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        getContentPane().add(txt_MK, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 150, 168, 50));

        bt_QMK.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        bt_QMK.setText("Quên Mật Khẩu");
        bt_QMK.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_QMKActionPerformed(evt);
            }
        });
        getContentPane().add(bt_QMK, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 460, -1, 50));

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel1.setText("Đăng ký ngay ");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 30, 120, 48));

        jLabel4.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel4.setText("Vai trò");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 340, 50, 40));

        txt_MK2.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        getContentPane().add(txt_MK2, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 220, 168, 50));

        jLabel5.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel5.setText("Nhập lại mật khẩu");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 220, -1, 40));

        cb_Role.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        cb_Role.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "KhachHang", "NhanVien" }));
        cb_Role.setToolTipText("");
        getContentPane().add(cb_Role, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 350, 170, 30));

        txt_OTP.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        getContentPane().add(txt_OTP, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 280, 168, 50));

        jLabel6.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel6.setText("Mã OTP");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 280, -1, 40));

        bt_MaOTP.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        bt_MaOTP.setText("Lấy mã");
        bt_MaOTP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_MaOTPActionPerformed(evt);
            }
        });
        getContentPane().add(bt_MaOTP, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 280, 90, 50));

        bt_DK.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        bt_DK.setText("Đăng ký");
        bt_DK.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_DKActionPerformed(evt);
            }
        });
        getContentPane().add(bt_DK, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 400, 100, 50));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void bt_DNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_DNActionPerformed
         LoginChinh lg=new LoginChinh();
         lg.setVisible(true);
         this.setVisible(false);
    }//GEN-LAST:event_bt_DNActionPerformed

    private void bt_QMKActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_QMKActionPerformed
        ForgotPassword fg=new ForgotPassword();
        this.dispose();
        fg.setVisible(true);
    }//GEN-LAST:event_bt_QMKActionPerformed

    private void bt_MaOTPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_MaOTPActionPerformed
         String email = txt_TK.getText().trim();
        if (email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập Email!");
            return;
        }

        // << SỬA 1: Kiểm tra xem email đã tồn tại hay chưa
        try (var session = com.mycompany.doanjava.util.HibernateUtil.getSessionFactory().openSession()) {
            User existingUser = session.createQuery("FROM User WHERE email = :email", User.class)
                                       .setParameter("email", email)
                                       .uniqueResult();
            if (existingUser != null) {
                JOptionPane.showMessageDialog(this, "Email này đã được đăng ký!");
                return;
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi kiểm tra email!");
            return;
        }

        // << SỬA 2: Dùng SecureRandom để tạo OTP an toàn
        SecureRandom random = new SecureRandom();
        String otpCode = String.valueOf(100000 + random.nextInt(900000));

        // Gửi email
        boolean success = EmailUtil.sendOTP(email, otpCode);
        if (success) {
            JOptionPane.showMessageDialog(this, "OTP đã gửi đến email của bạn!");
            // Lưu OTP vào database
            try (var session = com.mycompany.doanjava.util.HibernateUtil.getSessionFactory().openSession()) {
                var transaction = session.beginTransaction();
                var otp = new com.mycompany.doanjava.model.OTP();
                otp.setEmail(email);
                otp.setOtpCode(otpCode);
                otp.setUsed(false);
                otp.setExpiredAt(java.sql.Timestamp.valueOf(java.time.LocalDateTime.now().plusMinutes(5)));
                session.persist(otp);
                transaction.commit();
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Lỗi lưu OTP vào database!");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Gửi OTP thất bại!");
        }
    }//GEN-LAST:event_bt_MaOTPActionPerformed

    private void bt_DKActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_DKActionPerformed
      String email = txt_TK.getText().trim();
    String password = new String(txt_MK.getPassword()).trim();
    String confirm = new String(txt_MK2.getPassword()).trim();
    String otpInput = new String(txt_OTP.getPassword()).trim();
    String role = (String) cb_Role.getSelectedItem(); // Lấy vai trò (ví dụ: "KhachHang" hoặc "NhanVien")

    // --- Validation (Giữ nguyên) ---
    if (email.isEmpty() || password.isEmpty() || confirm.isEmpty() || otpInput.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Vui lòng điền đầy đủ thông tin!");
        return;
    }
    if (!password.equals(confirm)) {
        JOptionPane.showMessageDialog(this, "Mật khẩu nhập lại không đúng!");
        return;
    }

    org.hibernate.Session session = null;
    org.hibernate.Transaction transaction = null;
    try {
        session = com.mycompany.doanjava.util.HibernateUtil.getSessionFactory().openSession();

        // --- Kiểm tra OTP (Giữ nguyên) ---
        var otp = session.createQuery("FROM OTP o WHERE o.email = :email AND o.otpCode = :code AND o.used = false AND o.expiredAt > CURRENT_TIMESTAMP", com.mycompany.doanjava.model.OTP.class)
                         .setParameter("email", email)
                         .setParameter("code", otpInput)
                         .uniqueResult();

        if (otp == null) {
            JOptionPane.showMessageDialog(this, "OTP không hợp lệ hoặc đã hết hạn!");
            return;
        }

        transaction = session.beginTransaction();

        // --- Tạo User (Giữ nguyên) ---
        String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt(12));
        var user = new com.mycompany.doanjava.model.User();
        user.setEmail(email);
        user.setPassword(hashedPassword);
        user.setFullName(email.split("@")[0]); 
        user.setRole(role); // Gán vai trò từ ComboBox
        user.setVerified(true);
        user.setActive(true);   
        user.setCreatedAt(new java.sql.Timestamp(new java.util.Date().getTime()));
        session.persist(user); // Lưu User vào DB

        // << SỬA LẠI LOGIC: Kiểm tra vai trò để tạo Customer hoặc Staff >>
        if ("KhachHang".equals(role)) {
            // Nếu là Khách Hàng, tạo bản ghi Customer
            var customer = new Customer();
            customer.setUser(user); // Liên kết với User vừa tạo
            // Các trường khác (Phone, Address...) để null
            session.persist(customer);
            
        } else if ("NhanVien".equals(role)) {
            // Nếu là Nhân Viên, tạo bản ghi Staff
            var staff = new Staff();
            staff.setUser(user); // Liên kết với User vừa tạo
            // Các trường khác (Phone, Address...) để null
            session.persist(staff);
        }

        otp.setUsed(true);
        session.merge(otp);
        transaction.commit(); 
        
        JOptionPane.showMessageDialog(this, "Đăng ký thành công! Bạn có thể đăng nhập ngay.");

    } catch (Exception ex) {
        if (transaction != null) transaction.rollback();
        ex.printStackTrace();
        
        String errorMessage = "Lỗi đăng ký: ";
        if (ex.getCause() != null) {
             String causeMsg = ex.getCause().getMessage();
             if (causeMsg.contains("Duplicate entry") || causeMsg.contains("UNIQUE constraint failed")) {
                 errorMessage += "Email đã tồn tại.";
             // << THÊM: Bắt lỗi CHECK Constraint (từ hình ảnh lỗi của bạn) >>
             } else if (causeMsg.contains("conflicted with the CHECK constraint")) {
                 errorMessage += "Vai trò được chọn không hợp lệ theo quy tắc của CSDL.";
             } else {
                 errorMessage += ex.getMessage();
             }
        } else {
             errorMessage += ex.getMessage();
        }
        JOptionPane.showMessageDialog(this, errorMessage);
    } finally {
        if (session != null) session.close();
    }
    }//GEN-LAST:event_bt_DKActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        jPictureBox1.setSizeMode(com.mycompany.doanjava.custom.JPictureBox.SizeMode.STRETCH);
         URL url = getClass().getResource("/Picture/DK.jpg");
    System.out.println("URL ảnh: " + url);
    if (url != null) {
        jPictureBox1.setImage(new javax.swing.ImageIcon(url).getImage());
    } else {
        System.out.println(" Không tìm thấy ảnh!");
    }
    }//GEN-LAST:event_formWindowOpened

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
       try {
        com.formdev.flatlaf.FlatLightLaf.setup();
        // com.formdev.flatlaf.FlatDarkLaf.setup();
        javax.swing.UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatLightLaf());
    } catch (Exception ex) {
        System.err.println("Không thể khởi động FlatLaf!");
    }
    java.awt.EventQueue.invokeLater(new Runnable() {
        public void run() {
            new Register().setVisible(true);
        }
    });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bt_DK;
    private javax.swing.JButton bt_DN;
    private javax.swing.JButton bt_MaOTP;
    private javax.swing.JButton bt_QMK;
    private javax.swing.JComboBox<String> cb_Role;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private com.mycompany.doanjava.custom.JPictureBox jPictureBox1;
    private javax.swing.JPasswordField txt_MK;
    private javax.swing.JPasswordField txt_MK2;
    private javax.swing.JPasswordField txt_OTP;
    private javax.swing.JTextField txt_TK;
    // End of variables declaration//GEN-END:variables
}
