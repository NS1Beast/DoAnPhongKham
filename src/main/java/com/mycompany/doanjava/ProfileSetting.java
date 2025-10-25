/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.doanjava;
import com.mycompany.doanjava.model.Customer;
import com.mycompany.doanjava.model.Score;
import com.mycompany.doanjava.model.User;
import com.mycompany.doanjava.util.HibernateUtil; 
import java.util.List; 
import java.awt.Image;
import java.awt.datatransfer.DataFlavor;
import java.io.File;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Calendar;
import java.util.Date;
import java.util.regex.Pattern;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.TransferHandler;
import javax.swing.filechooser.FileNameExtensionFilter;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.mindrot.jbcrypt.BCrypt; 
/**
 *
 * @author USER
 */
public class ProfileSetting extends javax.swing.JFrame {
private MainKhachHang parentForm;
    private User currentUser; // User đang đăng nhập
    private Customer currentCustomer; // Thông tin customer tương ứng
    private Score currentScore; // Thông tin điểm tương ứng
    private File selectedAvatarFile = null; // File avatar mới nếu người dùng chọn
    private final String CHUA_CAP_NHAT = "chưa cập nhật";

    // Constructor nhận cả parent và user
    public ProfileSetting(MainKhachHang parentForm, User user) {
        this.parentForm = parentForm;
        this.currentUser = user;
        initComponents();
        this.setLocationRelativeTo(null); // Căn giữa màn hình
        setupDragAndDrop(); // Giữ nguyên drag-drop (nếu bạn có)
        lb_KeoTha.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lb_KeoTha.setVerticalAlignment(javax.swing.SwingConstants.CENTER);
        disableAllFields(); // Khóa các trường ban đầu
        loadInitialData(); // Tải dữ liệu hiện tại
        setupActionListeners(); // Cài đặt sự kiện cho các nút
    }
    private boolean isImageFile(File file) {
        String name = file.getName().toLowerCase();
        return name.endsWith(".jpg") || name.endsWith(".jpeg") || name.endsWith(".png") || name.endsWith(".gif") || name.endsWith(".bmp");
    }
    private void handleSelectedFile(File file) {
        if (file == null) return;
        // Nếu là ảnh, hiển thị preview
        if (isImageFile(file)) {
            showImagePreview(file);
        } else {
            // Nếu không phải ảnh, xóa icon (hoặc thay bằng icon mặc định)
            lb_KeoTha.setIcon(null);
            lb_KeoTha.setText("Đã gán file: " + file.getName());
        }
    }
    private void disableAllFields() {
        txt_Ten.setEnabled(false);
        txt_SDT.setEnabled(false);
        txt_DiaChi.setEnabled(false);
        jComboBox1.setEnabled(false);
        jDateChooser1.setEnabled(false);
        txt_MK2.setEnabled(false);
        txt_MK.setEnabled(false);
        lb_KeoTha.setEnabled(false); // Khóa luôn label avatar
    }
    private void toggleEnable(javax.swing.JComponent component) {
        component.setEnabled(!component.isEnabled());
        if (component.isEnabled()) {
            component.requestFocusInWindow();
        }
    }
   private void setupActionListeners() {
    // Listener cho các nút cập nhật thông tin (Tên, SĐT,...) - Giữ nguyên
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
    lb_KeoTha.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            toggleAvatarEditMode(); // Gọi hàm bật/tắt mới
        }
    });
}
   private void toggleAvatarEditMode() {
    boolean enableEdit = !bt_GanFile.isEnabled(); // Trạng thái mới là đảo ngược
    bt_GanFile.setEnabled(enableEdit);
    if (enableEdit) {
        lb_KeoTha.setToolTipText("Click để chọn file hoặc Kéo thả file vào đây");
        lb_KeoTha.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.BLUE, 2)); // Viền xanh khi sửa
        bt_GanFile.requestFocusInWindow(); // Focus nút Gán File khi bật sửa
    } else { // Khi tắt chế độ sửa
        lb_KeoTha.setToolTipText("Click để thay đổi avatar");
        lb_KeoTha.setBorder(javax.swing.BorderFactory.createEtchedBorder()); // Viền mặc định
        selectedAvatarFile = null; // Reset file đã chọn
        loadAvatar(); // Tải lại ảnh gốc/mặc định vào lb_KeoTha
    }
}
    private void showImagePreview(File file) {
        try {
            ImageIcon icon = new ImageIcon(file.getAbsolutePath());
            // Lấy kích thước hiện tại của label (nếu bằng 0 vì layout chưa sẵn sàng, dùng kích thước mặc định)
            int w = lb_KeoTha.getWidth() > 0 ? lb_KeoTha.getWidth() : 250;
            int h = lb_KeoTha.getHeight() > 0 ? lb_KeoTha.getHeight() : 200;
            Image img = icon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
            lb_KeoTha.setIcon(new ImageIcon(img));
            lb_KeoTha.setText("");
        } catch (Exception ex) {
            ex.printStackTrace();
            lb_KeoTha.setText("Không thể hiển thị ảnh");
        }
    }
    private void openFileChooser() {
    JFileChooser chooser = new JFileChooser();
    FileNameExtensionFilter filter = new FileNameExtensionFilter(
            "Hình ảnh (jpg, png, jpeg)", "jpg", "png", "jpeg"
    );
    chooser.setFileFilter(filter);
    int ret = chooser.showOpenDialog(this);
    if (ret == JFileChooser.APPROVE_OPTION) {
        File selected = chooser.getSelectedFile();
        if (isImageFile(selected)) {
            selectedAvatarFile = selected; // Lưu file đã chọn
            showImagePreview(selectedAvatarFile); // Hiển thị preview
            lb_KeoTha.setEnabled(true); // Đảm bảo label được bật để lưu
        } else {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn file ảnh hợp lệ (jpg, png, jpeg).");
        }
    }
}
    private void exitProfileSetting() {
     this.dispose();
     if (parentForm != null) {
         parentForm.setVisible(true);
         parentForm.refreshUserInfoIfNeeded();
     }
 }
    private void setupDragAndDrop() {
       lb_KeoTha.setTransferHandler(new TransferHandler() {
        @Override
        public boolean canImport(TransferHandler.TransferSupport support) {
            // << CHỈ CHO PHÉP KÉO THẢ KHI NÚT GÁN FILE ĐANG BẬT >>
            if (!bt_GanFile.isEnabled()) {
                return false;
            }
            return support.isDataFlavorSupported(DataFlavor.javaFileListFlavor);
        }

        @Override
        public boolean importData(TransferHandler.TransferSupport support) {
            if (!canImport(support)) { return false; }
            try {
                @SuppressWarnings("unchecked")
                java.util.List<File> files = (java.util.List<File>) support.getTransferable()
                        .getTransferData(DataFlavor.javaFileListFlavor);

                if (files != null && !files.isEmpty()) {
                    File f = files.get(0);
                    if (isImageFile(f)) {
                        selectedAvatarFile = f;
                        handleSelectedFile(f); // Gọi handleSelectedFile để nó gọi showImagePreview
                        return true;
                    } else {
                         JOptionPane.showMessageDialog(ProfileSetting.this, "Chỉ chấp nhận file ảnh (jpg, png, jpeg).");
                    }
                }
            } catch (Exception ex) { ex.printStackTrace(); }
            return false;
        }
    });
    }
    private void loadInitialData() {
        if (currentUser == null) return;

        Session session = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            // Lấy Customer
            currentCustomer = session.createQuery("FROM Customer c WHERE c.user.userID = :userId", Customer.class)
                                     .setParameter("userId", currentUser.getUserID())
                                     .uniqueResult();
            // Lấy Score
            currentScore = session.createQuery("FROM Score s WHERE s.customer.PatientID = :customerId", Score.class)
                                  .setParameter("customerId", currentCustomer != null ? currentCustomer.getPatientID() : -1) // Dùng ID customer
                                  .uniqueResult();

        } catch (Exception e) {
            System.err.println("Lỗi khi tải thông tin ban đầu: " + e.getMessage());
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Không thể tải thông tin người dùng.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        } finally {
            if (session != null) session.close();
        }

        // --- Hiển thị dữ liệu lên form ---
        txt_Ten.setText(currentUser.getFullName() != null ? currentUser.getFullName() : "");
        // Mật khẩu không hiển thị
        txt_MK2.setText("");
        txt_MK.setText("");

        if (currentCustomer != null) {
            txt_SDT.setText(currentCustomer.getPhone() != null && !currentCustomer.getPhone().isEmpty() ? currentCustomer.getPhone() : CHUA_CAP_NHAT);
            txt_DiaChi.setText(currentCustomer.getAddress() != null && !currentCustomer.getAddress().isEmpty() ? currentCustomer.getAddress() : CHUA_CAP_NHAT);
            jComboBox1.setSelectedItem(currentCustomer.getGender() != null ? currentCustomer.getGender() : "Nam"); // Mặc định là Nam nếu null
            jDateChooser1.setDate(currentCustomer.getDateOfBirth()); // JDateChooser có thể nhận null
            loadAvatar(); // Tải avatar hiện tại
        } else {
            // Xử lý trường hợp không tìm thấy Customer (hiếm)
            txt_SDT.setText(CHUA_CAP_NHAT);
            txt_DiaChi.setText(CHUA_CAP_NHAT);
            jComboBox1.setSelectedItem("Nam");
            jDateChooser1.setDate(null);
            lb_KeoTha.setIcon(null);
            lb_KeoTha.setText("Avatar");
        }

        if (currentScore != null) {
            // Dùng String.format để định dạng số tiền nếu cần
            txt_Spend.setText(currentScore.getTotalSpent() != null ? currentScore.getTotalSpent().toPlainString() : "0.00");
            txt_Point.setText(String.valueOf(currentScore.getPoints()));
        } else {
            txt_Spend.setText("0.00");
            txt_Point.setText("0");
        }
    }
    private void loadAvatar() {
   if (currentCustomer != null && currentCustomer.getAvatar() != null && !currentCustomer.getAvatar().isEmpty()) {
        String avatarFileName = currentCustomer.getAvatar();
        try {
            URL avatarUrl = null;
            // Tìm file ảnh (logic tìm kiếm giữ nguyên)
            try {
                 File jarDir = new File(ProfileSetting.class.getProtectionDomain().getCodeSource().getLocation().toURI()).getParentFile();
                 File avatarFile = new File(jarDir, "avatars" + File.separator + avatarFileName);
                 if (avatarFile.exists() && avatarFile.isFile()) { avatarUrl = avatarFile.toURI().toURL(); }
            } catch (Exception e) { /* Bỏ qua lỗi này, thử tìm trong resources */ }
            if (avatarUrl == null) {
                avatarUrl = getClass().getResource("/avatars/" + avatarFileName); // Sửa đường dẫn nếu cần
            }

            // Hiển thị ảnh nếu tìm thấy URL (Chỉ vào lb_KeoTha)
            if (avatarUrl != null) {
                ImageIcon avatarIcon = new ImageIcon(avatarUrl);
                int w = lb_KeoTha.getWidth() > 0 ? lb_KeoTha.getWidth() : 90;
                int h = lb_KeoTha.getHeight() > 0 ? lb_KeoTha.getHeight() : 70;
                Image imgPreview = avatarIcon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
                lb_KeoTha.setIcon(new ImageIcon(imgPreview));
                lb_KeoTha.setText("");
            } else {
                setDefaultAvatarDisplay(); // Ảnh mặc định nếu file không tồn tại
                System.err.println("Không tìm thấy file avatar: " + avatarFileName);
            }
        } catch (Exception e) {
            setDefaultAvatarDisplay(); // Ảnh mặc định nếu có lỗi khác
            System.err.println("Lỗi khi tải avatar '" + avatarFileName + "': " + e.getMessage());
        }
    } else {
        setDefaultAvatarDisplay(); // Ảnh mặc định nếu không có tên file avatar trong DB
    }
     // << XÓA PHẦN CẬP NHẬT jPictureBox1 >>
}
    private void setDefaultAvatarDisplay() {
   try {
        URL defaultUrl = getClass().getResource("/icon/avatarnull.png");
        if (defaultUrl != null) {
            ImageIcon defaultIcon = new ImageIcon(defaultUrl);
            int w = lb_KeoTha.getWidth() > 0 ? lb_KeoTha.getWidth() : 90;
            int h = lb_KeoTha.getHeight() > 0 ? lb_KeoTha.getHeight() : 70;
            Image imgSmall = defaultIcon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
            lb_KeoTha.setIcon(new ImageIcon(imgSmall));
            lb_KeoTha.setText("");
        } else {
            System.err.println("❌ Không tìm thấy ảnh mặc định: /icon/avatarnull.png");
            lb_KeoTha.setIcon(null);
            lb_KeoTha.setText("Lỗi ảnh");
        }
    } catch (Exception e) {
        System.err.println("❌ Lỗi khi hiển thị avatar mặc định: " + e.getMessage());
        lb_KeoTha.setIcon(null);
        lb_KeoTha.setText("Lỗi ảnh");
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
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txt_Point = new javax.swing.JTextField();
        txt_Spend = new javax.swing.JTextField();
        jDateChooser1 = new com.toedter.calendar.JDateChooser();
        bt_XoaTaiKhoan = new javax.swing.JLabel();
        jPictureBox1 = new com.mycompany.doanjava.custom.JPictureBox();
        txt_MK = new javax.swing.JTextField();
        bt_MK = new javax.swing.JButton();
        txt_MK2 = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-user-32.png"))); // NOI18N
        jLabel1.setText("Thông tin người dùng ");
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
        getContentPane().add(bt_Exit, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 340, 90, 50));

        bt_GanFile.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        bt_GanFile.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-attach-32.png"))); // NOI18N
        bt_GanFile.setText("Gán File");
        bt_GanFile.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                bt_GanFileMouseClicked(evt);
            }
        });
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
        getContentPane().add(bt_save, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 340, 90, 50));

        bt_NgaySinh.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        bt_NgaySinh.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-birthday-date-32.png"))); // NOI18N
        bt_NgaySinh.setText("Cập nhật ngày sinh");
        getContentPane().add(bt_NgaySinh, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 250, 180, 30));

        jLabel2.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-score-32.png"))); // NOI18N
        jLabel2.setText("Điểm đã tích: ");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 260, 130, 30));

        jLabel3.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/spend.png"))); // NOI18N
        jLabel3.setText("Đã tiêu: ");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 220, 90, 30));

        txt_Point.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        txt_Point.setEnabled(false);
        getContentPane().add(txt_Point, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 260, 120, 30));

        txt_Spend.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        txt_Spend.setEnabled(false);
        getContentPane().add(txt_Spend, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 220, 120, -1));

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
        getContentPane().add(bt_XoaTaiKhoan, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 360, 140, 50));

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
        getContentPane().add(txt_MK, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 100, 180, -1));

        bt_MK.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        bt_MK.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-password-32.png"))); // NOI18N
        bt_MK.setText("Cập nhật mật khẩu");
        getContentPane().add(bt_MK, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 130, 180, 30));

        txt_MK2.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        getContentPane().add(txt_MK2, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 70, 180, -1));

        jLabel4.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel4.setText("*Liên hệ quản trị viên nếu cần hỗ trợ");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 390, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void bt_ExitMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_bt_ExitMouseClicked
            this.dispose();
        if (parentForm != null) {
            parentForm.setVisible(true);
            parentForm.refreshUserInfoIfNeeded(); 
        }
    }//GEN-LAST:event_bt_ExitMouseClicked
     private void saveProfileChanges() {
        boolean anythingToUpdate = false; // Cờ kiểm tra xem có gì để lưu không
        String errors = ""; // Chuỗi báo lỗi

        // --- Lấy và Validate dữ liệu từ các trường đang ENABLED ---
        String newName = currentUser.getFullName(); // Lấy tên cũ làm mặc định
        if (txt_Ten.isEnabled()) {
            newName = txt_Ten.getText().trim();
            if (newName.length() < 5 || !Pattern.matches("^[\\p{L}\\s]+$", newName)) { // Chỉ chữ cái và khoảng trắng
                errors += "- Tên không hợp lệ (ít nhất 5 ký tự, chỉ chữ cái và khoảng trắng).\n";
            } else {
                anythingToUpdate = true;
            }
        }

        String newPhone = currentCustomer != null ? currentCustomer.getPhone() : null;
        if (txt_SDT.isEnabled()) {
            newPhone = txt_SDT.getText().trim();
            if (!Pattern.matches("\\d{9,}", newPhone)) { // Ít nhất 9 chữ số
                errors += "- Số điện thoại không hợp lệ (ít nhất 9 chữ số).\n";
            } else {
                anythingToUpdate = true;
            }
        }

        String newAddress = currentCustomer != null ? currentCustomer.getAddress() : null;
        if (txt_DiaChi.isEnabled()) {
            newAddress = txt_DiaChi.getText().trim();
            // Cho phép chữ, số, khoảng trắng, và một số ký tự đặc biệt cơ bản trong địa chỉ
            if (newAddress.length() < 10 || !Pattern.matches("^[\\p{L}\\p{N}\\s,\\-/.]+$", newAddress)) {
                errors += "- Địa chỉ không hợp lệ (ít nhất 10 ký tự, chỉ chữ, số, khoảng trắng, ,-/.).\n";
            } else {
                anythingToUpdate = true;
            }
        }

        String newGender = currentCustomer != null ? currentCustomer.getGender() : null;
        if (jComboBox1.isEnabled()) {
            newGender = (String) jComboBox1.getSelectedItem();
            anythingToUpdate = true;
        }

        java.util.Date newDob = currentCustomer != null ? currentCustomer.getDateOfBirth() : null;
        if (jDateChooser1.isEnabled()) {
            newDob = jDateChooser1.getDate();
            Date today = new Date();
            Calendar cal1900 = Calendar.getInstance();
            cal1900.set(1900, Calendar.JANUARY, 1);
            if (newDob == null || newDob.before(cal1900.getTime()) || newDob.after(today)) {
                errors += "- Ngày sinh không hợp lệ (phải từ 1900 đến ngày hiện tại).\n";
            } else {
                anythingToUpdate = true;
            }
        }

        String newPassword = null; // Chỉ hash khi cần
        if (txt_MK2.isEnabled() || txt_MK.isEnabled()) { 
           String pass1 = txt_MK2.getText().trim(); 
            String pass2 = txt_MK.getText().trim();
            if (pass1.isEmpty() || pass2.isEmpty()) {
                 errors += "- Vui lòng nhập đầy đủ mật khẩu mới và xác nhận.\n";
            } else if (pass1.length() < 8) {
                errors += "- Mật khẩu mới phải có ít nhất 8 ký tự.\n";
            } else if (!pass1.equals(pass2)) {
                errors += "- Mật khẩu nhập lại không khớp.\n";
            } else if (BCrypt.checkpw(pass1, currentUser.getPassword())) { // Kiểm tra trùng MK cũ
                errors += "- Mật khẩu mới không được trùng với mật khẩu cũ.\n";
            } else {
                newPassword = BCrypt.hashpw(pass1, BCrypt.gensalt(12)); // Hash mật khẩu mới
                anythingToUpdate = true;
            }
        }

        // Kiểm tra xem có avatar mới được chọn không
        String newAvatarFileName = null;
        if (selectedAvatarFile != null && lb_KeoTha.isEnabled()) { // Chỉ lưu avatar mới nếu label đang bật
             newAvatarFileName = saveAvatarFile(selectedAvatarFile);
             if (newAvatarFileName != null) {
                 anythingToUpdate = true;
             } else {
                 errors += "- Không thể lưu file avatar mới.\n"; // Lỗi xảy ra khi lưu file
             }
        }

        // --- Kiểm tra tổng hợp lỗi và có gì để cập nhật không ---
        if (!errors.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng sửa các lỗi sau:\n" + errors, "Lỗi Nhập Liệu", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!anythingToUpdate) {
            JOptionPane.showMessageDialog(this, "Không có thay đổi nào để lưu.");
             disableAllFields(); // Khóa lại nếu không có gì thay đổi
            return;
        }

        // --- Tiến hành cập nhật vào DB ---
        Session session = null;
        Transaction tx = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tx = session.beginTransaction();

            // Lấy lại User và Customer từ DB để cập nhật
            User userToUpdate = session.get(User.class, currentUser.getUserID());
            Customer customerToUpdate = session.createQuery("FROM Customer c WHERE c.user.userID = :userId", Customer.class)
                                            .setParameter("userId", currentUser.getUserID())
                                            .uniqueResult(); // Nên luôn tìm thấy

            boolean userUpdated = false;
            boolean customerUpdated = false;

            if (userToUpdate != null) {
                if (txt_Ten.isEnabled()) {
                    userToUpdate.setFullName(newName);
                    userUpdated = true;
                }
                if (newPassword != null) { // Chỉ cập nhật nếu MK mới hợp lệ
                    userToUpdate.setPassword(newPassword);
                    userUpdated = true;
                }
                if (userUpdated) session.merge(userToUpdate);
            }

            if (customerToUpdate != null) {
                if (txt_SDT.isEnabled()) customerToUpdate.setPhone(newPhone);
                if (txt_DiaChi.isEnabled()) customerToUpdate.setAddress(newAddress);
                if (jComboBox1.isEnabled()) customerToUpdate.setGender(newGender);
                if (jDateChooser1.isEnabled()) customerToUpdate.setDateOfBirth(newDob);
                if (newAvatarFileName != null) customerToUpdate.setAvatar(newAvatarFileName); // Cập nhật tên file avatar mới

                // Chỉ merge nếu có ít nhất 1 trường customer thay đổi
                 if (txt_SDT.isEnabled() || txt_DiaChi.isEnabled() || jComboBox1.isEnabled() || jDateChooser1.isEnabled() || newAvatarFileName != null) {
                     session.merge(customerToUpdate);
                     customerUpdated = true;
                 }
            }

            tx.commit();
            JOptionPane.showMessageDialog(this, "Cập nhật thông tin thành công!");
            disableAllFields(); // Khóa lại các ô
            selectedAvatarFile = null; // Reset file đã chọn

            // Cập nhật lại dữ liệu hiển thị trên form này và form cha
            loadInitialData(); // Load lại dữ liệu mới nhất lên form này
            if (parentForm != null) {
                 parentForm.refreshUserInfoIfNeeded();
            }

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi lưu: " + e.getMessage(), "Lỗi Hệ Thống", JOptionPane.ERROR_MESSAGE);
        } finally {
            if (session != null) session.close();
        }
    }
     
     private String saveAvatarFile(File fileToSave) {
        try {
        String extension = "";
        String originalFileName = fileToSave.getName();
        int i = originalFileName.lastIndexOf('.');
        if (i > 0) {
            extension = originalFileName.substring(i); // e.g., ".png"
        }
        String newFileName = currentUser.getUserID() + "_" + System.currentTimeMillis() + extension;
        Path projectBasePath = Paths.get("").toAbsolutePath(); // Gets the project root directory
        Path resourcesPath = projectBasePath.resolve("src").resolve("main").resolve("resources");
        Path avatarDirPath = resourcesPath.resolve("AvatarKhachHang"); // Your target folder
        if (!Files.exists(avatarDirPath)) {
            Files.createDirectories(avatarDirPath);
            System.out.println("Created directory: " + avatarDirPath);
        } else if (!Files.isDirectory(avatarDirPath)) {
             throw new Exception("Path exists but is not a directory: " + avatarDirPath);
        }
        Path destinationPath = avatarDirPath.resolve(newFileName);
        Files.copy(fileToSave.toPath(), destinationPath, StandardCopyOption.REPLACE_EXISTING);
        System.out.println("Avatar saved to source resources: " + destinationPath);
        return newFileName;
    } catch (Exception e) {
        e.printStackTrace(); // Log the full error
        JOptionPane.showMessageDialog(this,
                "Lỗi nghiêm trọng khi lưu ảnh avatar:\n" + e.getMessage(),
                "Lỗi Lưu File",
                JOptionPane.ERROR_MESSAGE);
        return null; // Return null indicates failure
    }
    }
    private void bt_saveMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_bt_saveMouseClicked
       saveProfileChanges();
    }//GEN-LAST:event_bt_saveMouseClicked

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
       try {
        URL url = getClass().getResource("/Picture/logoSunLight.jpg"); // Đảm bảo đúng đường dẫn logo
        if (url != null) {
            jPictureBox1.setImage(new ImageIcon(url).getImage());
            jPictureBox1.setSizeMode(com.mycompany.doanjava.custom.JPictureBox.SizeMode.STRETCH);
        } else {
            System.out.println("❌ Không tìm thấy ảnh logo!");
             jPictureBox1.setImage((Image)null); // Xóa ảnh nếu không tìm thấy logo
        }
    } catch (Exception e) {
        System.err.println("Lỗi khi tải logo: " + e.getMessage());
         jPictureBox1.setImage((Image)null); // Xóa ảnh nếu có lỗi
    }
    // Tải avatar ban đầu vào lb_KeoTha
    SwingUtilities.invokeLater(this::loadAvatar);
    }//GEN-LAST:event_formWindowOpened

    private void bt_XoaTaiKhoanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_bt_XoaTaiKhoanMouseClicked
        deleteAccount();
    }//GEN-LAST:event_bt_XoaTaiKhoanMouseClicked

    private void bt_GanFileMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_bt_GanFileMouseClicked
        openFileChooser();
    }//GEN-LAST:event_bt_GanFileMouseClicked
    private void deleteAccount() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc chắn muốn vô hiệu hóa tài khoản này không?\n" +
                "Bạn sẽ không thể đăng nhập lại trừ khi được Quản trị viên kích hoạt.",
                "Xác Nhận Vô Hiệu Hóa",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            Session session = null;
            Transaction tx = null;
            try {
                session = HibernateUtil.getSessionFactory().openSession();
                tx = session.beginTransaction();
                User userToDisable = session.get(User.class, currentUser.getUserID());
                if (userToDisable != null) {
                    userToDisable.setActive(false); // Đặt IsActive = 0 (false)
                    session.merge(userToDisable);
                    tx.commit();
                    JOptionPane.showMessageDialog(this, "Tài khoản đã được vô hiệu hóa.");

                    // Đóng các form và quay lại Login
                    if (parentForm != null) parentForm.dispose();
                    this.dispose();
                    new LoginChinh().setVisible(true);
                } else {
                     JOptionPane.showMessageDialog(this, "Không tìm thấy người dùng để xóa.", "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception e) {
                if (tx != null) tx.rollback();
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Lỗi khi vô hiệu hóa tài khoản: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            } finally {
                if (session != null) session.close();
            }
        }
    }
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
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private com.mycompany.doanjava.custom.JPictureBox jPictureBox1;
    private javax.swing.JLabel lb_KeoTha;
    private javax.swing.JTextField txt_DiaChi;
    private javax.swing.JTextField txt_MK;
    private javax.swing.JTextField txt_MK2;
    private javax.swing.JTextField txt_Point;
    private javax.swing.JTextField txt_SDT;
    private javax.swing.JTextField txt_Spend;
    private javax.swing.JTextField txt_Ten;
    // End of variables declaration//GEN-END:variables
}
