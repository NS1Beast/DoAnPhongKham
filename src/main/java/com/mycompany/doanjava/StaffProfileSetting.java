package com.mycompany.doanjava;

import javax.swing.JOptionPane;
import com.mycompany.doanjava.model.Staff;
import com.mycompany.doanjava.model.User;
import com.mycompany.doanjava.FormNVvaQL;
import com.mycompany.doanjava.util.HibernateUtil;
import java.awt.Image;
import java.io.File;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Date;
import java.util.regex.Pattern;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.WindowConstants;
import javax.swing.filechooser.FileNameExtensionFilter;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.mindrot.jbcrypt.BCrypt;

/**
 *
 * @author USER
 */
public class StaffProfileSetting extends javax.swing.JFrame {

    // --- Biến toàn cục ---
    private FormNVvaQL parentForm;
    private User currentUser;
    private Staff currentStaff;
    private File selectedAvatarFile = null;
    private final String CHUA_CAP_NHAT = "chưa cập nhật";
    
    /**
     * Constructor chính (Dùng khi chạy)
     */
    public StaffProfileSetting(FormNVvaQL parentForm, User user) {
        this.parentForm = parentForm;
        this.currentUser = user;
        
        // Cài đặt Look and Feel (Phải gọi trước initComponents)
        try {
            com.formdev.flatlaf.FlatLightLaf.setup();
            javax.swing.UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatLightLaf());
        } catch (Exception ex) {
            System.err.println("Không thể khởi động FlatLaf!");
        }

        initComponents(); // Khởi tạo giao diện
        this.setLocationRelativeTo(null); // Căn giữa
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE); // Chỉ đóng form này
        
        loadInitialData(); // Tải dữ liệu
        disableAllFields(); // Khóa các trường
        setupActionListeners(); // Gán sự kiện
    }
    
    /**
     * Constructor rỗng (Dùng cho NetBeans Design)
     */
    public StaffProfileSetting() {
        initComponents();
        this.setLocationRelativeTo(null);
    }
    
    // -----------------------------------------------------------------
    // CÁC HÀM LOGIC (Tải, Hiển thị, Lưu)
    // -----------------------------------------------------------------

    private void disableAllFields() {
     txt_Ten.setEnabled(false);
    txt_SDT.setEnabled(false);
    txt_DiaChi.setEnabled(false);
    jComboBox1.setEnabled(false);
    jDateChooser1.setEnabled(false);
    txt_MK2.setEnabled(false);
    txt_MK.setEnabled(false);
    bt_GanFile.setEnabled(true);
    lb_KeoTha.setEnabled(true); 
    jPictureBox1.setToolTipText("Click để chọn avatar"); // Sửa Tooltip
    lb_KeoTha.setToolTipText("Click vào đây để chọn avatar"); // Sửa Tooltip
    lb_KeoTha.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.BLUE, 2));
    }

    private void loadInitialData() {
        if (currentUser == null) return;

        Session session = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            currentStaff = session.createQuery("FROM Staff s WHERE s.user.userID = :userId", Staff.class)
                                  .setParameter("userId", currentUser.getUserID())
                                  .uniqueResult();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Không thể tải thông tin nhân viên.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        } finally {
            if (session != null) session.close();
        }

        txt_Ten.setText(currentUser.getFullName() != null ? currentUser.getFullName() : "");
        txt_MK2.setText("********"); 
        txt_MK.setText("********");

        if (currentStaff != null) {
            txt_SDT.setText(currentStaff.getPhone() != null && !currentStaff.getPhone().isEmpty() ? currentStaff.getPhone() : CHUA_CAP_NHAT);
            txt_DiaChi.setText(currentStaff.getAddress() != null && !currentStaff.getAddress().isEmpty() ? currentStaff.getAddress() : CHUA_CAP_NHAT);
            jComboBox1.setSelectedItem(currentStaff.getGender() != null ? currentStaff.getGender() : "Nam");
            jDateChooser1.setDate(currentStaff.getDateOfBirth());
            loadAvatar(); 
        } else {
            txt_SDT.setText(CHUA_CAP_NHAT);
            txt_DiaChi.setText(CHUA_CAP_NHAT);
            setDefaultAvatarDisplay();
        }
    }
    
    private void loadAvatar() {
      if (currentStaff != null && currentStaff.getAvatar() != null && !currentStaff.getAvatar().isEmpty()) {
        String avatarFileName = currentStaff.getAvatar();
        try {
            URL avatarUrl = null;
            // 1. Tìm bên ngoài JAR (Thư mục "AvatarNhanVien")
            try {
                File jarDir = new File(getClass().getProtectionDomain().getCodeSource().getLocation().toURI()).getParentFile();
                // << SỬA ĐƯỜNG DẪN >>
                File avatarFile = new File(jarDir, "AvatarNhanVien" + File.separator + avatarFileName);
                if (avatarFile.exists() && avatarFile.isFile()) {
                    avatarUrl = avatarFile.toURI().toURL();
                }
            } catch (Exception e) { /* Bỏ qua */ }
            
            // 2. Tìm trong resources (nếu không thấy)
            if (avatarUrl == null) {
                // << SỬA ĐƯỜNG DẪN >>
                avatarUrl = getClass().getResource("/AvatarNhanVien/" + avatarFileName);
            }

            if (avatarUrl != null) {
                ImageIcon icon = new ImageIcon(avatarUrl);
                int w = lb_KeoTha.getWidth() > 0 ? lb_KeoTha.getWidth() : 90;
                int h = lb_KeoTha.getHeight() > 0 ? lb_KeoTha.getHeight() : 70;
                Image img = icon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
                lb_KeoTha.setIcon(new ImageIcon(img));
                lb_KeoTha.setText("");
            } else {
                setDefaultAvatarDisplay(); // Không tìm thấy file
                System.err.println("Không tìm thấy avatar nhân viên: " + avatarFileName);
            }
        } catch (Exception e) {
            setDefaultAvatarDisplay();
            e.printStackTrace();
        }
    } else {
        setDefaultAvatarDisplay(); // Không có avatar trong DB
    }
    }
    
    private void setDefaultAvatarDisplay() {
         try {
            URL defaultUrl = getClass().getResource("/icon/avatarnull.png");
            if (defaultUrl != null) {
                ImageIcon icon = new ImageIcon(defaultUrl);
                int w = lb_KeoTha.getWidth() > 0 ? lb_KeoTha.getWidth() : 90;
                int h = lb_KeoTha.getHeight() > 0 ? lb_KeoTha.getHeight() : 70;
                Image img = icon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
                lb_KeoTha.setIcon(new ImageIcon(img));
                lb_KeoTha.setText("");
            } else {
                lb_KeoTha.setIcon(null); lb_KeoTha.setText("Lỗi ảnh");
            }
        } catch (Exception e) {
            lb_KeoTha.setIcon(null); lb_KeoTha.setText("Lỗi ảnh");
        }
    }
    
    private void showImagePreview(File file) {
        try {
            ImageIcon icon = new ImageIcon(file.getAbsolutePath());
            int w = lb_KeoTha.getWidth() > 0 ? lb_KeoTha.getWidth() : 90;
            int h = lb_KeoTha.getHeight() > 0 ? lb_KeoTha.getHeight() : 70;
            Image img = icon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
            lb_KeoTha.setIcon(new ImageIcon(img));
            lb_KeoTha.setText("");
        } catch (Exception ex) {
            lb_KeoTha.setText("Không thể hiển thị");
        }
    }
    
    private void openFileChooser() {
        JFileChooser chooser = new JFileChooser();
        FileNameExtensionFilter filter = new FileNameExtensionFilter("Hình ảnh (jpg, png, jpeg)", "jpg", "png", "jpeg");
        chooser.setFileFilter(filter);
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            selectedAvatarFile = chooser.getSelectedFile();
            showImagePreview(selectedAvatarFile);
        }
    }
    private void toggleEnable(javax.swing.JComponent component) {
        component.setEnabled(!component.isEnabled());
        if (component.isEnabled()) {
            component.requestFocusInWindow();
        }
    }
    
    private void setupActionListeners() {
        bt_Ten.addActionListener(e -> toggleEnable(txt_Ten));
        bt_SDT.addActionListener(e -> toggleEnable(txt_SDT));
        bt_DiaChi.addActionListener(e -> toggleEnable(txt_DiaChi));
        bt_GioiTinh.addActionListener(e -> toggleEnable(jComboBox1));
        bt_NgaySinh.addActionListener(e -> toggleEnable(jDateChooser1));
        
        bt_MK.addActionListener(e -> {
            boolean isEnabled = !txt_MK2.isEnabled();
            txt_MK2.setEnabled(isEnabled);
            txt_MK.setEnabled(isEnabled);
            if (isEnabled) {
                txt_MK2.requestFocusInWindow();
                txt_MK2.setText("");
                txt_MK.setText("");
            }
        });

        bt_GanFile.addActionListener(e -> openFileChooser());
        
        lb_KeoTha.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (bt_GanFile.isEnabled()) {
                    openFileChooser();
                }
            }
        });
    }
    
    private String saveAvatarFile(File fileToSave) {
       try {
        String extension = "";
        String fileName = fileToSave.getName();
        int i = fileName.lastIndexOf('.');
        if (i > 0) extension = fileName.substring(i);
        String newFileName = currentUser.getUserID() + "_" + System.currentTimeMillis() + extension;
        
        Path projectBasePath = Paths.get("").toAbsolutePath();
        Path resourcesPath = projectBasePath.resolve("src").resolve("main").resolve("resources");
        
        // << SỬA ĐƯỜNG DẪN >>
        Path avatarDirPath = resourcesPath.resolve("AvatarNhanVien"); 

        if (!Files.exists(avatarDirPath)) {
            Files.createDirectories(avatarDirPath);
        }
        
        Path destinationPath = avatarDirPath.resolve(newFileName);
        Files.copy(fileToSave.toPath(), destinationPath, StandardCopyOption.REPLACE_EXISTING);
        
        return newFileName;

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Lỗi khi lưu ảnh avatar: " + e.getMessage());
        return null;
    }
    }
    
    private void deleteAccount() {
        // ... (Code hàm deleteAccount của bạn đã đúng)
        if (currentUser.getRole().equals("QuanLy")) {
            JOptionPane.showMessageDialog(this, "Không thể vô hiệu hóa tài khoản Quản Lý.", "Hành động bị cấm", JOptionPane.ERROR_MESSAGE);
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc chắn muốn vô hiệu hóa tài khoản này không?",
                "Xác Nhận Vô Hiệu Hóa",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }
        Session session = null;
        Transaction tx = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tx = session.beginTransaction();
            User userToDisable = session.get(User.class, currentUser.getUserID());
            if (userToDisable != null) {
                userToDisable.setActive(false);
                session.merge(userToDisable);
                tx.commit();
                JOptionPane.showMessageDialog(this, "Tài khoản đã được vô hiệu hóa.");
                if (parentForm != null) parentForm.dispose();
                this.dispose();
                new LoginChinh().setVisible(true);
            }
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            JOptionPane.showMessageDialog(this, "Lỗi khi vô hiệu hóa tài khoản: " + e.getMessage());
        } finally {
            if (session != null) session.close();
        }
    }

    /**
     * Logic Lưu thay đổi
     */
    private void saveProfileChanges() {
        boolean anythingToUpdate = false;
        String errors = "";

        // Validate Tên
        String newName = currentUser.getFullName();
        if (txt_Ten.isEnabled()) {
            newName = txt_Ten.getText().trim();
            if (newName.length() < 5) {
                errors += "- Tên không hợp lệ.\n";
            } else {
                anythingToUpdate = true;
            }
        }

        // Validate SĐT
        String newPhone = (currentStaff != null) ? currentStaff.getPhone() : null;
        if (txt_SDT.isEnabled()) {
            newPhone = txt_SDT.getText().trim();
            if (!Pattern.matches("\\d{9,}", newPhone)) {
                errors += "- Số điện thoại không hợp lệ.\n";
            } else {
                anythingToUpdate = true;
            }
        }

        // Validate Địa chỉ
        String newAddress = (currentStaff != null) ? currentStaff.getAddress() : null;
        if (txt_DiaChi.isEnabled()) {
            newAddress = txt_DiaChi.getText().trim();
            if (newAddress.length() < 10) {
                 errors += "- Địa chỉ không hợp lệ.\n";
            } else {
                anythingToUpdate = true;
            }
        }
        
        // Validate Giới tính
        String newGender = (currentStaff != null) ? currentStaff.getGender() : null;
        if (jComboBox1.isEnabled()) {
            newGender = (String) jComboBox1.getSelectedItem();
            anythingToUpdate = true;
        }

        // Validate Ngày sinh
        java.util.Date newDob = (currentStaff != null) ? currentStaff.getDateOfBirth() : null;
        if (jDateChooser1.isEnabled()) {
            newDob = jDateChooser1.getDate();
            if (newDob == null || newDob.after(new Date())) {
                errors += "- Ngày sinh không hợp lệ.\n";
            } else {
                anythingToUpdate = true;
            }
        }

        // Validate Mật khẩu
        String newPassword = null;
        if (txt_MK2.isEnabled()) {
            String pass1 = new String(txt_MK2.getText()).trim(); 
            String pass2 = new String(txt_MK.getText()).trim();
            
            if (pass1.isEmpty() || pass2.isEmpty()) {
                 errors += "- Vui lòng nhập đầy đủ mật khẩu.\n";
            } else if (!pass1.equals(pass2)) {
                errors += "- Mật khẩu nhập lại không khớp.\n";
            } else if (pass1.length() < 8) {
                 errors += "- Mật khẩu mới phải có ít nhất 8 ký tự.\n";
            } else if (BCrypt.checkpw(pass1, currentUser.getPassword())) {
                errors += "- Mật khẩu mới không được trùng với mật khẩu cũ.\n";
            } else {
                newPassword = BCrypt.hashpw(pass1, BCrypt.gensalt(12));
                anythingToUpdate = true;
            }
        }
        
        // Validate Avatar
        String newAvatarFileName = null;
        if (selectedAvatarFile != null && bt_GanFile.isEnabled()) {
             newAvatarFileName = saveAvatarFile(selectedAvatarFile);
             if (newAvatarFileName != null) {
                 anythingToUpdate = true;
             } else {
                 errors += "- Không thể lưu file avatar mới.\n";
             }
        }

        if (!errors.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng sửa các lỗi sau:\n" + errors, "Lỗi Nhập Liệu", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!anythingToUpdate) {
            JOptionPane.showMessageDialog(this, "Không có thay đổi nào để lưu.");
            disableAllFields();
            return;
        }

        // --- Cập nhật vào DB ---
        Session session = null;
        Transaction tx = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tx = session.beginTransaction();

            User userToUpdate = session.get(User.class, currentUser.getUserID());
            Staff staffToUpdate = (Staff) session.createQuery("FROM Staff s WHERE s.user.userID = :userId")
                                            .setParameter("userId", currentUser.getUserID())
                                            .uniqueResult();
            
            if (staffToUpdate == null) {
                staffToUpdate = new Staff();
                staffToUpdate.setUser(userToUpdate);
            }

            // Cập nhật User
            if (txt_Ten.isEnabled()) userToUpdate.setFullName(newName);
            if (newPassword != null) userToUpdate.setPassword(newPassword);
            session.merge(userToUpdate); 

            // Cập nhật Staff
            if (txt_SDT.isEnabled()) staffToUpdate.setPhone(newPhone);
            if (txt_DiaChi.isEnabled()) staffToUpdate.setAddress(newAddress);
            if (jComboBox1.isEnabled()) staffToUpdate.setGender(newGender);
            if (jDateChooser1.isEnabled()) staffToUpdate.setDateOfBirth(newDob);
            if (newAvatarFileName != null) staffToUpdate.setAvatar(newAvatarFileName);
            session.merge(staffToUpdate); 

            tx.commit();
            JOptionPane.showMessageDialog(this, "Cập nhật thông tin thành công!");
            
            this.currentUser = userToUpdate;
            this.currentStaff = staffToUpdate;
            
            disableAllFields();
            selectedAvatarFile = null;
            loadAvatar(); 

            if (parentForm != null) {
                parentForm.refreshStaffInfoIfNeeded(); // << SỬA LỖI 1
            }

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi lưu: " + e.getMessage(), "Lỗi Hệ Thống", JOptionPane.ERROR_MESSAGE);
        } finally {
            if (session != null) session.close();
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        lb_KeoTha = new javax.swing.JLabel();
        bt_Exit = new javax.swing.JLabel();
        bt_GanFile = new javax.swing.JButton();
        txt_Ten = new javax.swing.JTextField();
        bt_Ten = new javax.swing.JButton();
        txt_SDT = new javax.swing.JTextField();
        bt_SDT = new javax.swing.JButton();
        txt_DiaChi = new javax.swing.JTextField();
        bt_GioiTinh = new javax.swing.JButton();
        jComboBox1 = new javax.swing.JComboBox<>();
        bt_DiaChi = new javax.swing.JButton();
        bt_save = new javax.swing.JLabel();
        bt_NgaySinh = new javax.swing.JButton();
        jDateChooser1 = new com.toedter.calendar.JDateChooser();
        bt_XoaTaiKhoan = new javax.swing.JLabel();
        jPictureBox1 = new com.mycompany.doanjava.custom.JPictureBox();
        txt_MK = new javax.swing.JTextField();
        bt_MK = new javax.swing.JButton();
        txt_MK2 = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-user-32.png"))); // NOI18N
        jLabel1.setText("Thông tin nhân viên");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 10, 220, -1));

        lb_KeoTha.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lb_KeoTha.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lb_KeoTha.setText("Avatar");
        lb_KeoTha.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        getContentPane().add(lb_KeoTha, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 140, 90, 70));

        bt_Exit.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        bt_Exit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-exit-32.png"))); // NOI18N
        bt_Exit.setText("Thoát");
        bt_Exit.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        bt_Exit.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                bt_ExitMouseClicked(evt);
            }
        });
        getContentPane().add(bt_Exit, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 320, 90, 50));

        bt_GanFile.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        bt_GanFile.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-attach-32.png"))); // NOI18N
        bt_GanFile.setText("Gán File");
        getContentPane().add(bt_GanFile, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 220, 130, 30));

        txt_Ten.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        getContentPane().add(txt_Ten, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 70, 170, -1));

        bt_Ten.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        bt_Ten.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-name-32.png"))); // NOI18N
        bt_Ten.setText("Cập nhật Tên");
        getContentPane().add(bt_Ten, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 103, 170, 30));

        txt_SDT.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        getContentPane().add(txt_SDT, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 140, 170, -1));

        bt_SDT.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        bt_SDT.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-phone-32.png"))); // NOI18N
        bt_SDT.setText("Cập nhật SĐT");
        getContentPane().add(bt_SDT, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 170, 170, 30));

        txt_DiaChi.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        getContentPane().add(txt_DiaChi, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 70, 180, -1));

        bt_GioiTinh.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        bt_GioiTinh.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-gender-32.png"))); // NOI18N
        bt_GioiTinh.setText("Cập nhật giới tính");
        getContentPane().add(bt_GioiTinh, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 170, 180, 30));

        jComboBox1.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Nam", "Nữ" }));
        getContentPane().add(jComboBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 140, 180, -1));

        bt_DiaChi.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        bt_DiaChi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-address-32.png"))); // NOI18N
        bt_DiaChi.setText("Cập nhật địa chỉ");
        getContentPane().add(bt_DiaChi, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 100, 180, 30));

        bt_save.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        bt_save.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-save-32.png"))); // NOI18N
        bt_save.setText("Lưu");
        bt_save.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        bt_save.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                bt_saveMouseClicked(evt);
            }
        });
        getContentPane().add(bt_save, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 320, 90, 50));

        bt_NgaySinh.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        bt_NgaySinh.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-birthday-date-32.png"))); // NOI18N
        bt_NgaySinh.setText("Cập nhật ngày sinh");
        getContentPane().add(bt_NgaySinh, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 250, 180, 30));

        jDateChooser1.setDateFormatString("yyyy/MM/dd");
        jDateChooser1.setMinSelectableDate(new java.util.Date(-62135791113000L));
        getContentPane().add(jDateChooser1, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 220, 180, -1));

        bt_XoaTaiKhoan.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        bt_XoaTaiKhoan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-warning-32.png"))); // NOI18N
        bt_XoaTaiKhoan.setText("Xóa tài khoản");
        bt_XoaTaiKhoan.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        bt_XoaTaiKhoan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                bt_XoaTaiKhoanMouseClicked(evt);
            }
        });
        getContentPane().add(bt_XoaTaiKhoan, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 320, 140, 50));

        jPictureBox1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        javax.swing.GroupLayout jPictureBox1Layout = new javax.swing.GroupLayout(jPictureBox1);
        jPictureBox1.setLayout(jPictureBox1Layout);
        jPictureBox1Layout.setHorizontalGroup(
            jPictureBox1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 116, Short.MAX_VALUE)
        );
        jPictureBox1Layout.setVerticalGroup(
            jPictureBox1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 116, Short.MAX_VALUE)
        );

        getContentPane().add(jPictureBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 120, 120));

        txt_MK.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        txt_MK.setText("Nhập lại mật khẩu ");
        getContentPane().add(txt_MK, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 240, 180, -1));

        bt_MK.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        bt_MK.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-password-32.png"))); // NOI18N
        bt_MK.setText("Cập nhật mật khẩu");
        getContentPane().add(bt_MK, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 270, 180, 30));

        txt_MK2.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        getContentPane().add(txt_MK2, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 210, 180, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void bt_ExitMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_bt_ExitMouseClicked
    this.dispose();
    if (parentForm != null) {
        parentForm.setVisible(true);
        parentForm.refreshStaffInfoIfNeeded(); 
    }
    }//GEN-LAST:event_bt_ExitMouseClicked

    private void bt_saveMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_bt_saveMouseClicked
        saveProfileChanges();
    }//GEN-LAST:event_bt_saveMouseClicked

    private void bt_XoaTaiKhoanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_bt_XoaTaiKhoanMouseClicked
        deleteAccount();
    }//GEN-LAST:event_bt_XoaTaiKhoanMouseClicked

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bt_DiaChi;
    private javax.swing.JLabel bt_Exit;
    private javax.swing.JButton bt_GanFile;
    private javax.swing.JButton bt_GioiTinh;
    private javax.swing.JButton bt_MK;
    private javax.swing.JButton bt_NgaySinh;
    private javax.swing.JButton bt_SDT;
    private javax.swing.JButton bt_Ten;
    private javax.swing.JLabel bt_XoaTaiKhoan;
    private javax.swing.JLabel bt_save;
    private javax.swing.JComboBox<String> jComboBox1;
    private com.toedter.calendar.JDateChooser jDateChooser1;
    private javax.swing.JLabel jLabel1;
    private com.mycompany.doanjava.custom.JPictureBox jPictureBox1;
    private javax.swing.JLabel lb_KeoTha;
    private javax.swing.JTextField txt_DiaChi;
    private javax.swing.JTextField txt_MK;
    private javax.swing.JTextField txt_MK2;
    private javax.swing.JTextField txt_SDT;
    private javax.swing.JTextField txt_Ten;
    // End of variables declaration//GEN-END:variables
}
