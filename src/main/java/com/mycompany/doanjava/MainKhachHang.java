package com.mycompany.doanjava;

import com.mycompany.doanjava.model.Customer;
import com.mycompany.doanjava.model.User;
import com.mycompany.doanjava.util.HibernateUtil;
import java.awt.Image;
import java.io.File;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import org.hibernate.Session;


/**
 *
 * @author USER
 */
public class MainKhachHang extends javax.swing.JFrame {
        private java.util.List<ImageIcon> bannerImages = new java.util.ArrayList<>();
        private int currentBannerIndex = 0;
        private javax.swing.Timer bannerTimer;
        private User loggedInUser;
        private boolean isDarkMode = false;
        private Customer currentCustomer;
        public MainKhachHang(User loggedInUser) {
    try {
        com.formdev.flatlaf.FlatLightLaf.setup();
        javax.swing.UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatLightLaf());
    } catch (Exception ex) {
        System.err.println("Không thể khởi động FlatLaf cho MainKhachHang!");
    }
    initComponents(); 
    lb_sangtoi.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR)); // đổi con trỏ
    lb_sangtoi.addMouseListener(new java.awt.event.MouseAdapter() {
    @Override
    public void mouseClicked(java.awt.event.MouseEvent e) {
        toggleTheme();
    }
    });
    this.loggedInUser = loggedInUser; 
    initBanner(); 
    javax.swing.SwingUtilities.invokeLater(this::refreshUserInfoIfNeeded); 
    try {
        java.net.URL iconUrl = getClass().getResource("/icon/Phoi.png");
        if (iconUrl != null) {
            ImageIcon icon = new ImageIcon(iconUrl);
            pb_Phoi.setImage(icon.getImage());
            pb_Phoi.setSizeMode(com.mycompany.doanjava.custom.JPictureBox.SizeMode.STRETCH);
        } else {
            System.err.println("Không tìm thấy icon Phoi.png");
        }
    } catch (Exception e) {
        System.err.println("Lỗi khi tải icon Phổi: " + e.getMessage());
    }
     try {
        java.net.URL iconUrl = getClass().getResource("/icon/icons8-gift-100.png");
        if (iconUrl != null) {
            ImageIcon icon = new ImageIcon(iconUrl);
            pb_DoiQua.setImage(icon.getImage());
            pb_DoiQua.setSizeMode(com.mycompany.doanjava.custom.JPictureBox.SizeMode.STRETCH);
        } else {
            System.err.println("Không tìm thấy icon Phoi.png");
        }
    } catch (Exception e) {
        System.err.println("Lỗi khi tải icon Phổi: " + e.getMessage());
    }
     try {
        java.net.URL iconUrl = getClass().getResource("/icon/review.png");
        if (iconUrl != null) {
            ImageIcon icon = new ImageIcon(iconUrl);
            pb_TroGiup.setImage(icon.getImage());
            pb_TroGiup.setSizeMode(com.mycompany.doanjava.custom.JPictureBox.SizeMode.STRETCH);
        } else {
            System.err.println("Không tìm thấy icon Phoi.png");
        }
    } catch (Exception e) {
        System.err.println("Lỗi khi tải icon Phổi: " + e.getMessage());
    }
     try {
        java.net.URL iconUrl = getClass().getResource("/icon/khambenh.png");
        if (iconUrl != null) {
            ImageIcon icon = new ImageIcon(iconUrl);
            pb_KhamBenh.setImage(icon.getImage());
            pb_KhamBenh.setSizeMode(com.mycompany.doanjava.custom.JPictureBox.SizeMode.STRETCH);
        } else {
            System.err.println("Không tìm thấy icon Phoi.png");
        }
    } catch (Exception e) {
        System.err.println("Lỗi khi tải icon Phổi: " + e.getMessage());
    }
    try {
        java.net.URL iconUrl = getClass().getResource("/icon/profilesetting.png");
        if (iconUrl != null) {
            ImageIcon icon = new ImageIcon(iconUrl);
            pb_ProfileSetting.setImage(icon.getImage());
            pb_ProfileSetting.setSizeMode(com.mycompany.doanjava.custom.JPictureBox.SizeMode.STRETCH);
        } else {
            System.err.println("Không tìm thấy icon Profile.png");
        }
    } catch (Exception e) {
        System.err.println("Lỗi khi tải icon Profile: " + e.getMessage());
    }
     try {
        java.net.URL iconUrl = getClass().getResource("/icon/icons8-pharmacy-shop-100.png");
        if (iconUrl != null) {
            ImageIcon icon = new ImageIcon(iconUrl);
            pb_HieuThuoc.setImage(icon.getImage());
            pb_HieuThuoc.setSizeMode(com.mycompany.doanjava.custom.JPictureBox.SizeMode.STRETCH);
        } else {
            System.err.println("Không tìm thấy icon Profile.png");
        }
    } catch (Exception e) {
        System.err.println("Lỗi khi tải icon Profile: " + e.getMessage());
    }
     try {
        java.net.URL iconUrl = getClass().getResource("/icon/icons8-drug-store-100.png");
        if (iconUrl != null) {
            ImageIcon icon = new ImageIcon(iconUrl);
            pb_HieuThuoc.setImage(icon.getImage());
            pb_HieuThuoc.setSizeMode(com.mycompany.doanjava.custom.JPictureBox.SizeMode.STRETCH);
        } else {
            System.err.println("Không tìm thấy icon Profile.png");
        }
    } catch (Exception e) {
        System.err.println("Lỗi khi tải icon Profile: " + e.getMessage());
    }
    
    try {
        java.net.URL iconUrl = getClass().getResource("/icon/iconChucNang.png");
        if (iconUrl != null) {
            ImageIcon icon = new ImageIcon(iconUrl);
            jPictureBox4.setImage(icon.getImage());
            jPictureBox4.setSizeMode(com.mycompany.doanjava.custom.JPictureBox.SizeMode.STRETCH);
        } else {
            System.err.println("Không tìm thấy iconChucNang.png");
        }
    } catch (Exception e) {
         System.err.println("Lỗi khi tải icon ChucNang: " + e.getMessage());
    }
}
    private void initBanner() {
    String resourcePath = "/banner"; // Thư mục banner trong resources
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
        System.err.println("⚠️ Không có ảnh nào trong thư mục " + resourcePath);
        return;
    }

    for (File file : files) {
        // Tải ảnh qua URL của nó để hoạt động cả trong IDE và JAR
        try {
            URL fileUrl = file.toURI().toURL();
            bannerImages.add(new ImageIcon(fileUrl));
        } catch (Exception e) {
            System.err.println("Lỗi khi tải banner: " + file.getName());
        }
    }

    if (bannerImages.isEmpty()) return; // Kiểm tra lại
    
    showBannerImage(); // Hiển thị ảnh đầu tiên
    bannerTimer = new javax.swing.Timer(3000, e -> nextBannerImage());
    bannerTimer.start();
}
private void toggleTheme() {
     try {
        if (isDarkMode) {
            com.formdev.flatlaf.FlatLightLaf.setup();
            javax.swing.UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatLightLaf());
            lb_sangtoi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-light-on-32.png"))); 
        } else {
            com.formdev.flatlaf.FlatDarkLaf.setup();
            javax.swing.UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatDarkLaf());
            lb_sangtoi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-dark-mode-32.png"))); 
        }
        javax.swing.SwingUtilities.updateComponentTreeUI(this);
        this.pack(); 
        isDarkMode = !isDarkMode;

    } catch (Exception ex) {
        System.err.println("❌ Không thể đổi giao diện FlatLaf: " + ex.getMessage());
    }
}
private void showBannerImage() {
    if (bannerImages.isEmpty()) return;
    ImageIcon icon = bannerImages.get(currentBannerIndex);
    Image img = icon.getImage();
    jPictureBox3.setImage(img);
    jPictureBox3.setSizeMode(com.mycompany.doanjava.custom.JPictureBox.SizeMode.STRETCH);
}

private void nextBannerImage() {
    if (bannerImages.isEmpty()) return;
    currentBannerIndex = (currentBannerIndex + 1) % bannerImages.size();
    showBannerImage();
}
public void refreshUserInfoIfNeeded() {
    Session session = null;
    Customer customer = null; // Biến local để giữ kết quả truy vấn
    String chuaCapNhat = "chưa cập nhật";
    this.currentCustomer = customer;
    
    // << XÓA DÒNG "this.currentCustomer = customer;" KHỎI ĐÂY >>

    if (loggedInUser == null) {
        System.err.println("Lỗi: loggedInUser is null in refreshUserInfoIfNeeded.");
        return;
    }
    
    try {
        session = HibernateUtil.getSessionFactory().openSession();
        // Lấy lại User từ DB để cập nhật tên
        User updatedUser = session.get(User.class, loggedInUser.getUserID());
        if (updatedUser != null) {
            loggedInUser = updatedUser; // Cập nhật đối tượng user hiện tại
        }
        
        // Tải Customer vào biến local
        customer = session.createQuery("FROM Customer c WHERE c.user.userID = :userId", Customer.class)
                          .setParameter("userId", loggedInUser.getUserID())
                          .uniqueResult();
                          
    } catch (Exception e) {
        System.err.println("Lỗi khi tải thông tin khách hàng: " + e.getMessage());
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Không thể tải thông tin khách hàng. Vui lòng thử lại.", "Lỗi Dữ Liệu", JOptionPane.ERROR_MESSAGE);
    } finally {
        if (session != null) session.close();
    }

    // << *** THÊM DÒNG SỬA LỖI VÀO ĐÂY *** >>
    // Gán kết quả truy vấn (dù null hay không) cho biến TOÀN CỤC (class variable)
    this.currentCustomer = customer; 
    
    // --- Cập nhật thông tin lên các JLabel ---
    lbl_Ten.setText(loggedInUser.getFullName() != null ? loggedInUser.getFullName() : chuaCapNhat);
    lbl_Email.setText(loggedInUser.getEmail() != null ? loggedInUser.getEmail() : chuaCapNhat);
    
    // Code bên dưới vẫn dùng biến local 'customer' để cập nhật giao diện
    if (customer != null) { 
        lbl_SoDienThoat.setText(customer.getPhone() != null && !customer.getPhone().isEmpty() ? customer.getPhone() : chuaCapNhat);
        lbl_Gender.setText(customer.getGender() != null && !customer.getGender().isEmpty() ? customer.getGender() : chuaCapNhat);
        lbl_DiaChi.setText(customer.getAddress() != null && !customer.getAddress().isEmpty() ? customer.getAddress() : chuaCapNhat);
        
        String avatarFileName = customer.getAvatar();
        if (avatarFileName != null && !avatarFileName.isEmpty()) {
            try {
                URL avatarUrl = null;
                try {
                    File jarDir = new File(MainKhachHang.class.getProtectionDomain().getCodeSource().getLocation().toURI()).getParentFile();
                    File avatarFile = new File(jarDir, "AvatarKhachHang" + File.separator + avatarFileName); 
                    if (avatarFile.exists() && avatarFile.isFile()) {
                        avatarUrl = avatarFile.toURI().toURL();
                    }
                } catch (Exception e) { }

                if (avatarUrl == null) {
                    avatarUrl = getClass().getResource("/AvatarKhachHang/" + avatarFileName); 
                }
                
                if (avatarUrl != null) {
                    ImageIcon avatarIcon = new ImageIcon(avatarUrl);
                    int w = pb_avatar.getWidth() > 0 ? pb_avatar.getWidth() : 87;
                    int h = pb_avatar.getHeight() > 0 ? pb_avatar.getHeight() : 81;
                    Image img = avatarIcon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
                    pb_avatar.setImage(img);
                    pb_avatar.setSizeMode(com.mycompany.doanjava.custom.JPictureBox.SizeMode.STRETCH);
                } else {
                    setDefaultAvatar();
                }
            } catch (Exception e) {
                setDefaultAvatar();
            }
        } else {
            setDefaultAvatar();
        }
    } else {
        // Không tìm thấy Customer
        lbl_SoDienThoat.setText(chuaCapNhat);
        lbl_Gender.setText(chuaCapNhat);
        lbl_DiaChi.setText(chuaCapNhat);
        setDefaultAvatar();
        System.err.println("Không tìm thấy thông tin Customer cho UserID: " + loggedInUser.getUserID());
    }
}
private void setDefaultAvatar() {
    try {
        // Lấy URL của ảnh mặc định từ thư mục resources/icon
        java.net.URL defaultUrl = getClass().getResource("/icon/avatarnull.png");

        if (defaultUrl != null) {
            ImageIcon defaultIcon = new ImageIcon(defaultUrl);
            int w = pb_avatar.getWidth() > 0 ? pb_avatar.getWidth() : 87;
            int h = pb_avatar.getHeight() > 0 ? pb_avatar.getHeight() : 81;
            
            // Scale ảnh cho mượt
            Image img = defaultIcon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
            
            // Đặt ảnh đã scale vào JPictureBox
            pb_avatar.setImage(img);
            pb_avatar.setSizeMode(com.mycompany.doanjava.custom.JPictureBox.SizeMode.STRETCH);
        } else {
            // Nếu không tìm thấy file ảnh mặc định
            System.err.println("❌ Không tìm thấy ảnh mặc định: /icon/avatarnull.png");
            pb_avatar.setImage((Image) null); // Xóa ảnh
        }
    } catch (Exception e) {
        // Nếu có lỗi khác (ví dụ: file bị hỏng)
        System.err.println("❌ Lỗi khi hiển thị avatar mặc định: " + e.getMessage());
        pb_avatar.setImage((Image) null); // Xóa ảnh
    }
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        pb_avatar = new com.mycompany.doanjava.custom.JPictureBox();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        lbl_Ten = new javax.swing.JLabel();
        lbl_DiaChi = new javax.swing.JLabel();
        lbl_SoDienThoat = new javax.swing.JLabel();
        lbl_Gender = new javax.swing.JLabel();
        lbl_Email = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jPictureBox3 = new com.mycompany.doanjava.custom.JPictureBox();
        jPictureBox2 = new com.mycompany.doanjava.custom.JPictureBox();
        jLabel7 = new javax.swing.JLabel();
        pb_Phoi = new com.mycompany.doanjava.custom.JPictureBox();
        jPanel3 = new javax.swing.JPanel();
        jPictureBox4 = new com.mycompany.doanjava.custom.JPictureBox();
        jLabel6 = new javax.swing.JLabel();
        jPictureBox5 = new com.mycompany.doanjava.custom.JPictureBox();
        jLabel8 = new javax.swing.JLabel();
        pb_HieuThuoc = new com.mycompany.doanjava.custom.JPictureBox();
        lb_sangtoi = new javax.swing.JLabel();
        jPictureBox7 = new com.mycompany.doanjava.custom.JPictureBox();
        jLabel10 = new javax.swing.JLabel();
        pb_DoiQua = new com.mycompany.doanjava.custom.JPictureBox();
        jPictureBox8 = new com.mycompany.doanjava.custom.JPictureBox();
        jLabel11 = new javax.swing.JLabel();
        pb_TroGiup = new com.mycompany.doanjava.custom.JPictureBox();
        jPictureBox9 = new com.mycompany.doanjava.custom.JPictureBox();
        jLabel12 = new javax.swing.JLabel();
        pb_KhamBenh = new com.mycompany.doanjava.custom.JPictureBox();
        jPictureBox6 = new com.mycompany.doanjava.custom.JPictureBox();
        jLabel9 = new javax.swing.JLabel();
        pb_ProfileSetting = new com.mycompany.doanjava.custom.JPictureBox();
        jLabel13 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pb_avatar.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        javax.swing.GroupLayout pb_avatarLayout = new javax.swing.GroupLayout(pb_avatar);
        pb_avatar.setLayout(pb_avatarLayout);
        pb_avatarLayout.setHorizontalGroup(
            pb_avatarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 87, Short.MAX_VALUE)
        );
        pb_avatarLayout.setVerticalGroup(
            pb_avatarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 81, Short.MAX_VALUE)
        );

        jPanel1.add(pb_avatar, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 91, 85));

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel1.setText("Tên: ");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 10, 41, -1));

        jLabel2.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel2.setText("Giới tính:");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 70, 60, -1));

        jLabel3.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel3.setText("Địa chỉ:");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 130, 52, -1));

        jLabel4.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel4.setText("Email:");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 41, 40));

        jLabel5.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel5.setText("Số Điện Thoại:");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 40, 94, -1));

        lbl_Ten.setText("Ten");
        jPanel1.add(lbl_Ten, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 10, -1, -1));

        lbl_DiaChi.setText("DiaChi");
        jPanel1.add(lbl_DiaChi, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 130, -1, -1));

        lbl_SoDienThoat.setText("SDT");
        jPanel1.add(lbl_SoDienThoat, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 40, -1, -1));

        lbl_Gender.setText("Gender");
        jPanel1.add(lbl_Gender, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 70, -1, -1));

        lbl_Email.setText("mail");
        jPanel1.add(lbl_Email, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 100, -1, -1));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(479, 0, 338, 160));

        jPanel2.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        javax.swing.GroupLayout jPictureBox3Layout = new javax.swing.GroupLayout(jPictureBox3);
        jPictureBox3.setLayout(jPictureBox3Layout);
        jPictureBox3Layout.setHorizontalGroup(
            jPictureBox3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 476, Short.MAX_VALUE)
        );
        jPictureBox3Layout.setVerticalGroup(
            jPictureBox3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 156, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPictureBox3, javax.swing.GroupLayout.DEFAULT_SIZE, 476, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPictureBox3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 156, Short.MAX_VALUE)
        );

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 480, 160));

        jPictureBox2.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPictureBox2.setDoubleBuffered(false);
        jPictureBox2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel7.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel7.setText("(Beta)Chuẩn Đoán phổi ");
        jPictureBox2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 120, 160, -1));

        pb_Phoi.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pb_PhoiMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout pb_PhoiLayout = new javax.swing.GroupLayout(pb_Phoi);
        pb_Phoi.setLayout(pb_PhoiLayout);
        pb_PhoiLayout.setHorizontalGroup(
            pb_PhoiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 120, Short.MAX_VALUE)
        );
        pb_PhoiLayout.setVerticalGroup(
            pb_PhoiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 80, Short.MAX_VALUE)
        );

        jPictureBox2.add(pb_Phoi, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 120, 80));

        getContentPane().add(jPictureBox2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 220, 180, 150));

        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        javax.swing.GroupLayout jPictureBox4Layout = new javax.swing.GroupLayout(jPictureBox4);
        jPictureBox4.setLayout(jPictureBox4Layout);
        jPictureBox4Layout.setHorizontalGroup(
            jPictureBox4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 30, Short.MAX_VALUE)
        );
        jPictureBox4Layout.setVerticalGroup(
            jPictureBox4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 30, Short.MAX_VALUE)
        );

        jPanel3.add(jPictureBox4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 30, 30));

        jLabel6.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel6.setText("Chức năng chính");
        jPanel3.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 20, 150, 20));

        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 160, 220, 50));

        jPictureBox5.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPictureBox5.setDoubleBuffered(false);
        jPictureBox5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel8.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("Hiệu thuốc");
        jLabel8.setToolTipText("");
        jPictureBox5.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 120, 150, -1));

        pb_HieuThuoc.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pb_HieuThuocMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout pb_HieuThuocLayout = new javax.swing.GroupLayout(pb_HieuThuoc);
        pb_HieuThuoc.setLayout(pb_HieuThuocLayout);
        pb_HieuThuocLayout.setHorizontalGroup(
            pb_HieuThuocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 120, Short.MAX_VALUE)
        );
        pb_HieuThuocLayout.setVerticalGroup(
            pb_HieuThuocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 80, Short.MAX_VALUE)
        );

        jPictureBox5.add(pb_HieuThuoc, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 120, 80));

        getContentPane().add(jPictureBox5, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 220, 180, 150));

        lb_sangtoi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-light-on-32.png"))); // NOI18N
        getContentPane().add(lb_sangtoi, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 170, -1, -1));

        jPictureBox7.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPictureBox7.setDoubleBuffered(false);
        jPictureBox7.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel10.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel10.setText("Đổi quà");
        jLabel10.setToolTipText("");
        jPictureBox7.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 120, 150, -1));

        pb_DoiQua.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pb_DoiQuaMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout pb_DoiQuaLayout = new javax.swing.GroupLayout(pb_DoiQua);
        pb_DoiQua.setLayout(pb_DoiQuaLayout);
        pb_DoiQuaLayout.setHorizontalGroup(
            pb_DoiQuaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 120, Short.MAX_VALUE)
        );
        pb_DoiQuaLayout.setVerticalGroup(
            pb_DoiQuaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 80, Short.MAX_VALUE)
        );

        jPictureBox7.add(pb_DoiQua, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 120, 80));

        getContentPane().add(jPictureBox7, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 400, 180, 150));

        jPictureBox8.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPictureBox8.setDoubleBuffered(false);
        jPictureBox8.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel11.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel11.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel11.setText("Đánh giá");
        jLabel11.setToolTipText("");
        jPictureBox8.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 120, 150, -1));

        pb_TroGiup.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pb_TroGiupMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout pb_TroGiupLayout = new javax.swing.GroupLayout(pb_TroGiup);
        pb_TroGiup.setLayout(pb_TroGiupLayout);
        pb_TroGiupLayout.setHorizontalGroup(
            pb_TroGiupLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 120, Short.MAX_VALUE)
        );
        pb_TroGiupLayout.setVerticalGroup(
            pb_TroGiupLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 80, Short.MAX_VALUE)
        );

        jPictureBox8.add(pb_TroGiup, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 120, 80));

        getContentPane().add(jPictureBox8, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 400, 180, 150));

        jPictureBox9.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPictureBox9.setDoubleBuffered(false);
        jPictureBox9.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel12.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel12.setText("Khám bệnh Online");
        jLabel12.setToolTipText("");
        jPictureBox9.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 120, 150, -1));

        pb_KhamBenh.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pb_KhamBenhMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout pb_KhamBenhLayout = new javax.swing.GroupLayout(pb_KhamBenh);
        pb_KhamBenh.setLayout(pb_KhamBenhLayout);
        pb_KhamBenhLayout.setHorizontalGroup(
            pb_KhamBenhLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 120, Short.MAX_VALUE)
        );
        pb_KhamBenhLayout.setVerticalGroup(
            pb_KhamBenhLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 80, Short.MAX_VALUE)
        );

        jPictureBox9.add(pb_KhamBenh, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 120, 80));

        getContentPane().add(jPictureBox9, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 220, 180, 150));

        jPictureBox6.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPictureBox6.setDoubleBuffered(false);
        jPictureBox6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel9.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel9.setText("Thông tin cá nhân");
        jLabel9.setToolTipText("");
        jPictureBox6.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 120, 150, -1));

        pb_ProfileSetting.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pb_ProfileSettingMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout pb_ProfileSettingLayout = new javax.swing.GroupLayout(pb_ProfileSetting);
        pb_ProfileSetting.setLayout(pb_ProfileSettingLayout);
        pb_ProfileSettingLayout.setHorizontalGroup(
            pb_ProfileSettingLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 120, Short.MAX_VALUE)
        );
        pb_ProfileSettingLayout.setVerticalGroup(
            pb_ProfileSettingLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 80, Short.MAX_VALUE)
        );

        jPictureBox6.add(pb_ProfileSetting, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 120, 80));

        getContentPane().add(jPictureBox6, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 400, 180, 150));

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-exit-32.png"))); // NOI18N
        jLabel13.setText("Đăng xuất");
        jLabel13.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel13MouseClicked(evt);
            }
        });
        getContentPane().add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 560, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void pb_PhoiMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pb_PhoiMouseClicked
        ChuanDoanPhoi cd = new ChuanDoanPhoi(this);
        cd.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_pb_PhoiMouseClicked

    private void pb_HieuThuocMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pb_HieuThuocMouseClicked
        Pharmacy ph=new Pharmacy(this, loggedInUser);
        ph.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_pb_HieuThuocMouseClicked

    private void pb_ProfileSettingMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pb_ProfileSettingMouseClicked
        ProfileSetting pf = new ProfileSetting(this, loggedInUser);
        pf.setVisible(true);
       this.setVisible(false);
    }//GEN-LAST:event_pb_ProfileSettingMouseClicked

    private void pb_DoiQuaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pb_DoiQuaMouseClicked
        DoiQua dq = new DoiQua(this, loggedInUser);
       dq.setVisible(true);
       this.setVisible(false);
    }//GEN-LAST:event_pb_DoiQuaMouseClicked

    private void pb_TroGiupMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pb_TroGiupMouseClicked
        DanhGia tg=new DanhGia(this,loggedInUser);
        tg.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_pb_TroGiupMouseClicked

    private void pb_KhamBenhMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pb_KhamBenhMouseClicked
     KhamBenh kb = new KhamBenh(this, loggedInUser);
     kb.setVisible(true);
    this.setVisible(false);
    }//GEN-LAST:event_pb_KhamBenhMouseClicked

    private void jLabel13MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel13MouseClicked
       LoginChinh lg=new LoginChinh();
       lg.setVisible(true);
       this.dispose();
    }//GEN-LAST:event_jLabel13MouseClicked

    public static void main(String args[]) {
    try {
        com.formdev.flatlaf.FlatDarkLaf.setup();
        javax.swing.UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatDarkLaf());
    } catch (Exception ex) {
        System.err.println("Không thể khởi động FlatLaf!");
    }

    java.awt.EventQueue.invokeLater(new Runnable() {
        public void run() {
            User dummyUser = new User();
            dummyUser.setUserID(99); // ID tạm
            dummyUser.setEmail("test@khachhang.com");
            dummyUser.setFullName("Khách Hàng Test");
            dummyUser.setRole("KhachHang"); // Đặt vai trò là KhachHang
            dummyUser.setActive(true);
            dummyUser.setVerified(true);

            new MainKhachHang(dummyUser).setVisible(true);
        }
    });
}
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private com.mycompany.doanjava.custom.JPictureBox jPictureBox2;
    private com.mycompany.doanjava.custom.JPictureBox jPictureBox3;
    private com.mycompany.doanjava.custom.JPictureBox jPictureBox4;
    private com.mycompany.doanjava.custom.JPictureBox jPictureBox5;
    private com.mycompany.doanjava.custom.JPictureBox jPictureBox6;
    private com.mycompany.doanjava.custom.JPictureBox jPictureBox7;
    private com.mycompany.doanjava.custom.JPictureBox jPictureBox8;
    private com.mycompany.doanjava.custom.JPictureBox jPictureBox9;
    private javax.swing.JLabel lb_sangtoi;
    private javax.swing.JLabel lbl_DiaChi;
    private javax.swing.JLabel lbl_Email;
    private javax.swing.JLabel lbl_Gender;
    private javax.swing.JLabel lbl_SoDienThoat;
    private javax.swing.JLabel lbl_Ten;
    private com.mycompany.doanjava.custom.JPictureBox pb_DoiQua;
    private com.mycompany.doanjava.custom.JPictureBox pb_HieuThuoc;
    private com.mycompany.doanjava.custom.JPictureBox pb_KhamBenh;
    private com.mycompany.doanjava.custom.JPictureBox pb_Phoi;
    private com.mycompany.doanjava.custom.JPictureBox pb_ProfileSetting;
    private com.mycompany.doanjava.custom.JPictureBox pb_TroGiup;
    private com.mycompany.doanjava.custom.JPictureBox pb_avatar;
    // End of variables declaration//GEN-END:variables
}
