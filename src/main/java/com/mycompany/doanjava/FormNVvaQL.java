/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.doanjava;

import com.mycompany.doanjava.model.Score;
import com.mycompany.doanjava.model.Staff; 
import com.mycompany.doanjava.model.User;
import com.mycompany.doanjava.util.HibernateUtil;

// Import thư viện
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.io.File;
import java.math.BigDecimal;
import java.net.URL;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane; 
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PiePlot;
import org.jfree.data.general.DefaultPieDataset;
/**
 *
 * @author USER
 */
public class FormNVvaQL extends javax.swing.JFrame {

    private User loggedInUser;
    private Staff currentStaff;       
    private final NumberFormat CURRENCY_FORMATTER = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
    public FormNVvaQL(User loggedInUser) {
        try {
            com.formdev.flatlaf.FlatLightLaf.setup();
            javax.swing.UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatLightLaf());
        } catch (Exception ex) {
            System.err.println("Không thể khởi động FlatLaf!");
        }
        
        this.loggedInUser = loggedInUser;
        initComponents();
        this.setLocationRelativeTo(null); // Căn giữa
        
        loadStaffInfo(); // Tải thông tin
        hienThiBieuDo(); // Tải biểu đồ
        hienThiTopKhachHang(); // Tải Top 5
    }

    // << SỬA: Hàm này không cần constructor rỗng, xóa đi >>
    // public FormNVvaQL() { ... }

    private void loadStaffInfo() {
        Session session = null;
        String chuaCapNhat = "chưa cập nhật";
        
        // 1. Tải thông tin cơ bản từ User
        lbl_Ten.setText(loggedInUser.getFullName() != null ? loggedInUser.getFullName() : chuaCapNhat);
        lbl_Email.setText(loggedInUser.getEmail() != null ? loggedInUser.getEmail() : chuaCapNhat);
        lbl_ChucVu.setText(loggedInUser.getRole() != null ? loggedInUser.getRole() : "N/A");

        // 2. Tải thông tin chi tiết từ Staff
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            currentStaff = session.createQuery("FROM Staff s WHERE s.user.userID = :userId", Staff.class)
                                  .setParameter("userId", loggedInUser.getUserID())
                                  .uniqueResult();
            
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi tải thông tin nhân viên: " + e.getMessage());
        } finally {
            if (session != null) session.close();
        }

        // 3. Cập nhật giao diện
        if (currentStaff != null) {
            lbl_SoDienThoat.setText(currentStaff.getPhone() != null && !currentStaff.getPhone().isEmpty() ? currentStaff.getPhone() : chuaCapNhat);
            lbl_Gender.setText(currentStaff.getGender() != null && !currentStaff.getGender().isEmpty() ? currentStaff.getGender() : chuaCapNhat);
            lbl_DiaChi.setText(currentStaff.getAddress() != null && !currentStaff.getAddress().isEmpty() ? currentStaff.getAddress() : chuaCapNhat);
            
            // 4. Tải Avatar
            loadStaffAvatar(currentStaff.getAvatar());
        } else {
            lbl_SoDienThoat.setText(chuaCapNhat);
            lbl_Gender.setText(chuaCapNhat);
            lbl_DiaChi.setText(chuaCapNhat);
            setDefaultAvatar();
            System.err.println("Không tìm thấy thông tin Staff cho UserID: " + loggedInUser.getUserID());
        }
    }
    
    // Hàm này đã ĐÚNG (đọc từ AvatarNhanVien)
    private void loadStaffAvatar(String avatarFileName) {
        if (avatarFileName == null || avatarFileName.trim().isEmpty()) {
            setDefaultAvatar(); 
            return;
        }
        try {
            URL avatarUrl = null;
            try {
                File jarDir = new File(MainKhachHang.class.getProtectionDomain().getCodeSource().getLocation().toURI()).getParentFile();
                File avatarFile = new File(jarDir, "AvatarNhanVien" + File.separator + avatarFileName); 
                if (avatarFile.exists() && avatarFile.isFile()) {
                    avatarUrl = avatarFile.toURI().toURL();
                }
            } catch (Exception e) { /* Bỏ qua */ }

            if (avatarUrl == null) {
                avatarUrl = getClass().getResource("/AvatarNhanVien/" + avatarFileName); 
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
                System.err.println("Không tìm thấy avatar nhân viên: " + avatarFileName);
            }
        } catch (Exception e) {
            setDefaultAvatar(); 
        }
    }

    // Hàm này đã ĐÚNG
    private void setDefaultAvatar() {
        try {
            java.net.URL defaultUrl = getClass().getResource("/icon/avatarnull.png");
            if (defaultUrl != null) {
                ImageIcon defaultIcon = new ImageIcon(defaultUrl);
                int w = pb_avatar.getWidth() > 0 ? pb_avatar.getWidth() : 87;
                int h = pb_avatar.getHeight() > 0 ? pb_avatar.getHeight() : 81;
                Image img = defaultIcon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
                pb_avatar.setImage(img);
                pb_avatar.setSizeMode(com.mycompany.doanjava.custom.JPictureBox.SizeMode.STRETCH);
            } else {
                pb_avatar.setImage((Image) null);
            }
        } catch (Exception e) {
            pb_avatar.setImage((Image) null);
        }
    }
    
    // Hàm này đã ĐÚNG
    private void hienThiBieuDo() {
    double doanhThu = 0.0;
    double mucTieu = 100000000.0;

    Session session = null;
    try {
        session = HibernateUtil.getSessionFactory().openSession();
        BigDecimal totalRevenue = session.createQuery(
                "SELECT SUM(s.totalSpent) FROM Score s", BigDecimal.class
        ).uniqueResult();

        if (totalRevenue != null) {
            doanhThu = totalRevenue.doubleValue();
        }

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Lỗi khi tải dữ liệu doanh thu: " + e.getMessage());
    } finally {
        if (session != null) session.close();
    }

    double phanTramDatDuoc = (doanhThu / mucTieu) * 100;
    double conLai = Math.max(0, mucTieu - doanhThu);

    DefaultPieDataset dataset = new DefaultPieDataset();
    dataset.setValue("Doanh thu", doanhThu);
    dataset.setValue("Còn lại", conLai);

    JFreeChart chart = ChartFactory.createPieChart(
            "Tiến độ doanh thu (Mục tiêu: 100 Tr VNĐ)",
            dataset, false, true, false
    );

    PiePlot plot = (PiePlot) chart.getPlot();
    plot.setSectionPaint("Doanh thu", new Color(46, 204, 113));
    plot.setSectionPaint("Còn lại", new Color(230, 230, 230));
    plot.setSimpleLabels(true);
    plot.setCircular(true);
    plot.setLabelFont(new Font("Segoe UI", Font.PLAIN, 13));
    plot.setLabelGap(0.02);
    plot.setExplodePercent("Doanh thu", 0.04);

    chart.getTitle().setFont(new Font("Segoe UI", Font.BOLD, 16));
    chart.setBackgroundPaint(new Color(245, 245, 245));

    ChartPanel chartPanel = new ChartPanel(chart);
    chartPanel.setMouseWheelEnabled(true);
    chartPanel.setPreferredSize(new Dimension(panel_BieuDo.getWidth(), panel_BieuDo.getHeight()));
    chartPanel.setOpaque(false);

    JLabel lblThongTin = new JLabel(String.format(
            "<html><div style='text-align:center;'>"
            + "<b>Mục tiêu:</b> %s&nbsp;&nbsp;&nbsp;"
            + "<b>Doanh thu:</b> %s&nbsp;&nbsp;&nbsp;"
            + "<b>Đạt:</b> %.1f%%</div></html>",
            CURRENCY_FORMATTER.format(mucTieu),
            CURRENCY_FORMATTER.format(doanhThu),
            phanTramDatDuoc
    ));
    lblThongTin.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    lblThongTin.setHorizontalAlignment(SwingConstants.CENTER);

    JPanel thongTinPanel = new JPanel(new BorderLayout());
    thongTinPanel.setBackground(Color.WHITE);
    thongTinPanel.add(lblThongTin, BorderLayout.CENTER);

    JPanel mainPanel = new JPanel(new BorderLayout());
    mainPanel.add(chartPanel, BorderLayout.CENTER);
    mainPanel.add(thongTinPanel, BorderLayout.SOUTH);

    panel_BieuDo.removeAll();
    panel_BieuDo.setLayout(new BorderLayout());
    panel_BieuDo.add(mainPanel, BorderLayout.CENTER);
    panel_BieuDo.revalidate();
    panel_BieuDo.repaint();
}

    // Hàm này đã ĐÚNG
    public void refreshStaffInfoIfNeeded() {
        loadStaffInfo(); 
    }
    
    // Hàm này đã ĐÚNG
    private void hienThiTopKhachHang() {
        JLabel[] topLabels = {lb_KhachHang1, lb_KhachHang2, lb_KhachHang3, lb_KhachHang4, lb_KhachHang5};
        Session session = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            String hql = "FROM Score s JOIN FETCH s.customer c JOIN FETCH c.user u ORDER BY s.totalSpent DESC";
            Query<Score> query = session.createQuery(hql, Score.class);
            query.setMaxResults(5);
            List<Score> topScores = query.list();

            for (int i = 0; i < topLabels.length; i++) {
                if (i < topScores.size()) {
                    Score score = topScores.get(i);
                    String ten = score.getCustomer().getUser().getFullName();
                    String chiTieu = CURRENCY_FORMATTER.format(score.getTotalSpent());
                    topLabels[i].setText(String.format("%s - %s", ten, chiTieu));
                } else {
                    topLabels[i].setText((i + 1) + ". (Chưa có dữ liệu)");
                }
            }
        } catch (Exception e) {
            // ... (xử lý lỗi)
        } finally {
            if (session != null) session.close();
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        jMenu2 = new javax.swing.JMenu();
        jInternalFrame1 = new javax.swing.JInternalFrame();
        panel_ChucNang = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        pb_avatar = new com.mycompany.doanjava.custom.JPictureBox();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        lbl_Ten = new javax.swing.JLabel();
        lbl_DiaChi = new javax.swing.JLabel();
        lbl_SoDienThoat = new javax.swing.JLabel();
        lbl_Gender = new javax.swing.JLabel();
        lbl_Email = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        lbl_ChucVu = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        bt_ThongKeKhachHang = new javax.swing.JButton();
        bt_CaiDatHoSo = new javax.swing.JButton();
        bt_XemDanhGia = new javax.swing.JButton();
        bt_QuanLyNguoiDung = new javax.swing.JButton();
        bt_QuanLySanPham = new javax.swing.JButton();
        panel_BieuDo = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        lb_KhachHang1 = new javax.swing.JLabel();
        lb_KhachHang2 = new javax.swing.JLabel();
        lb_KhachHang4 = new javax.swing.JLabel();
        lb_KhachHang3 = new javax.swing.JLabel();
        lb_KhachHang5 = new javax.swing.JLabel();
        panel_LoGo = new javax.swing.JPanel();
        jPictureBox1 = new com.mycompany.doanjava.custom.JPictureBox();
        jLabel1 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();

        jMenu1.setText("File");
        jMenuBar1.add(jMenu1);

        jMenu2.setText("Edit");
        jMenuBar1.add(jMenu2);

        jInternalFrame1.setVisible(true);

        javax.swing.GroupLayout jInternalFrame1Layout = new javax.swing.GroupLayout(jInternalFrame1.getContentPane());
        jInternalFrame1.getContentPane().setLayout(jInternalFrame1Layout);
        jInternalFrame1Layout.setHorizontalGroup(
            jInternalFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jInternalFrame1Layout.setVerticalGroup(
            jInternalFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panel_ChucNang.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        panel_ChucNang.setToolTipText("");

        jPanel2.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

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

        jPanel2.add(pb_avatar, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 91, 85));

        jLabel8.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel8.setText("Tên: ");
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 10, 41, -1));

        jLabel9.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel9.setText("Giới tính:");
        jPanel2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 70, 60, -1));

        jLabel10.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel10.setText("Địa chỉ:");
        jPanel2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 130, 52, -1));

        jLabel11.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel11.setText("Email:");
        jPanel2.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 41, 40));

        jLabel12.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel12.setText("Số Điện Thoại:");
        jPanel2.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 40, 94, -1));

        lbl_Ten.setText("Ten");
        jPanel2.add(lbl_Ten, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 10, -1, -1));

        lbl_DiaChi.setText("DiaChi");
        jPanel2.add(lbl_DiaChi, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 130, -1, -1));

        lbl_SoDienThoat.setText("SDT");
        jPanel2.add(lbl_SoDienThoat, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 40, -1, -1));

        lbl_Gender.setText("Gender");
        jPanel2.add(lbl_Gender, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 70, -1, -1));

        lbl_Email.setText("mail");
        jPanel2.add(lbl_Email, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 100, -1, -1));

        jLabel13.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel13.setText("Chức vụ:");
        jPanel2.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 130, -1, -1));

        lbl_ChucVu.setText("Role");
        jPanel2.add(lbl_ChucVu, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 130, 40, -1));

        jLabel14.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel14.setText("Chức năng ");

        bt_ThongKeKhachHang.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        bt_ThongKeKhachHang.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-user-32.png"))); // NOI18N
        bt_ThongKeKhachHang.setText("Thống kê khách hàng");
        bt_ThongKeKhachHang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_ThongKeKhachHangActionPerformed(evt);
            }
        });

        bt_CaiDatHoSo.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        bt_CaiDatHoSo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-user-32.png"))); // NOI18N
        bt_CaiDatHoSo.setText("Cài đặt hồ sơ");
        bt_CaiDatHoSo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_CaiDatHoSoActionPerformed(evt);
            }
        });

        bt_XemDanhGia.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        bt_XemDanhGia.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-score-32.png"))); // NOI18N
        bt_XemDanhGia.setText("Đánh giá, góp ý");
        bt_XemDanhGia.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_XemDanhGiaActionPerformed(evt);
            }
        });

        bt_QuanLyNguoiDung.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        bt_QuanLyNguoiDung.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-score-32.png"))); // NOI18N
        bt_QuanLyNguoiDung.setText("Quản lý người dùng");
        bt_QuanLyNguoiDung.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_QuanLyNguoiDungActionPerformed(evt);
            }
        });

        bt_QuanLySanPham.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        bt_QuanLySanPham.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-attach-32.png"))); // NOI18N
        bt_QuanLySanPham.setText("Quản lý sản phẩm");
        bt_QuanLySanPham.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_QuanLySanPhamActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panel_ChucNangLayout = new javax.swing.GroupLayout(panel_ChucNang);
        panel_ChucNang.setLayout(panel_ChucNangLayout);
        panel_ChucNangLayout.setHorizontalGroup(
            panel_ChucNangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_ChucNangLayout.createSequentialGroup()
                .addContainerGap(37, Short.MAX_VALUE)
                .addGroup(panel_ChucNangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_ChucNangLayout.createSequentialGroup()
                        .addComponent(jLabel14)
                        .addGap(101, 101, 101))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_ChucNangLayout.createSequentialGroup()
                        .addGroup(panel_ChucNangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(bt_CaiDatHoSo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(bt_ThongKeKhachHang, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                            .addComponent(bt_XemDanhGia, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(bt_QuanLyNguoiDung, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(bt_QuanLySanPham, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(33, 33, 33))))
        );
        panel_ChucNangLayout.setVerticalGroup(
            panel_ChucNangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_ChucNangLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel14)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(bt_ThongKeKhachHang)
                .addGap(18, 18, 18)
                .addComponent(bt_XemDanhGia, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(bt_QuanLyNguoiDung, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(bt_QuanLySanPham)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(bt_CaiDatHoSo)
                .addContainerGap())
        );

        getContentPane().add(panel_ChucNang, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 294, 460));

        panel_BieuDo.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        javax.swing.GroupLayout panel_BieuDoLayout = new javax.swing.GroupLayout(panel_BieuDo);
        panel_BieuDo.setLayout(panel_BieuDoLayout);
        panel_BieuDoLayout.setHorizontalGroup(
            panel_BieuDoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 512, Short.MAX_VALUE)
        );
        panel_BieuDoLayout.setVerticalGroup(
            panel_BieuDoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 199, Short.MAX_VALUE)
        );

        getContentPane().add(panel_BieuDo, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 248, -1, -1));

        jPanel1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-ranking-32.png"))); // NOI18N
        jLabel2.setText("Xếp hạng chi tiêu khách hàng");

        jLabel3.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel3.setText("1");

        jLabel4.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel4.setText("2");

        jLabel5.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel5.setText("3");

        jLabel6.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel6.setText("5");

        jLabel7.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel7.setText("4");

        lb_KhachHang1.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        lb_KhachHang1.setText("jLabel8");

        lb_KhachHang2.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        lb_KhachHang2.setText("jLabel8");

        lb_KhachHang4.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        lb_KhachHang4.setText("jLabel8");

        lb_KhachHang3.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        lb_KhachHang3.setText("jLabel8");

        lb_KhachHang5.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        lb_KhachHang5.setText("jLabel8");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 244, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(lb_KhachHang2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(lb_KhachHang3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(lb_KhachHang5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(lb_KhachHang4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(lb_KhachHang1, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(lb_KhachHang1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(lb_KhachHang2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(lb_KhachHang3))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(lb_KhachHang4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 19, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(lb_KhachHang5))
                .addGap(30, 30, 30))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(554, 6, 260, 236));

        panel_LoGo.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jPictureBox1.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        javax.swing.GroupLayout jPictureBox1Layout = new javax.swing.GroupLayout(jPictureBox1);
        jPictureBox1.setLayout(jPictureBox1Layout);
        jPictureBox1Layout.setHorizontalGroup(
            jPictureBox1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPictureBox1Layout.setVerticalGroup(
            jPictureBox1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 178, Short.MAX_VALUE)
        );

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-user-32.png"))); // NOI18N
        jLabel1.setText("Quản lý phòng khám");

        javax.swing.GroupLayout panel_LoGoLayout = new javax.swing.GroupLayout(panel_LoGo);
        panel_LoGo.setLayout(panel_LoGoLayout);
        panel_LoGoLayout.setHorizontalGroup(
            panel_LoGoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_LoGoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 232, Short.MAX_VALUE)
                .addContainerGap())
            .addComponent(jPictureBox1, javax.swing.GroupLayout.DEFAULT_SIZE, 244, Short.MAX_VALUE)
        );
        panel_LoGoLayout.setVerticalGroup(
            panel_LoGoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_LoGoLayout.createSequentialGroup()
                .addComponent(jPictureBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel1)
                .addGap(0, 6, Short.MAX_VALUE))
        );

        getContentPane().add(panel_LoGo, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 6, -1, -1));

        jLabel15.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-exit-32.png"))); // NOI18N
        jLabel15.setText("Đăng xuất");
        jLabel15.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel15MouseClicked(evt);
            }
        });
        getContentPane().add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 470, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
          jPictureBox1.setSizeMode(com.mycompany.doanjava.custom.JPictureBox.SizeMode.STRETCH);
         URL url = getClass().getResource("/Picture/logoSunLight.jpg");
    System.out.println("URL ảnh: " + url);
    if (url != null) {
        jPictureBox1.setImage(new javax.swing.ImageIcon(url).getImage());
    } else {
        System.out.println(" Không tìm thấy ảnh!");
    }
    }//GEN-LAST:event_formWindowOpened

    private void bt_ThongKeKhachHangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_ThongKeKhachHangActionPerformed
        TK_KhachHang kh = new TK_KhachHang(this); 
        kh.setVisible(true);
       this.setVisible(false);
    }//GEN-LAST:event_bt_ThongKeKhachHangActionPerformed

    private void bt_CaiDatHoSoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_CaiDatHoSoActionPerformed
       StaffProfileSetting pf = new StaffProfileSetting(this, loggedInUser);
        pf.setVisible(true);
        this.setVisible(false);    
    }//GEN-LAST:event_bt_CaiDatHoSoActionPerformed

    private void bt_XemDanhGiaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_XemDanhGiaActionPerformed
         TK_DanhGia kh = new TK_DanhGia(this); 
        kh.setVisible(true);
       this.setVisible(false);
    }//GEN-LAST:event_bt_XemDanhGiaActionPerformed

    private void bt_QuanLyNguoiDungActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_QuanLyNguoiDungActionPerformed
       if (loggedInUser != null && "QuanLy".equals(loggedInUser.getRole())) {
        QL_NguoiDung kh = new QL_NguoiDung(this);
        kh.setVisible(true);
        this.setVisible(false);
    } else {
        JOptionPane.showMessageDialog(this, 
                "Bạn không có quyền truy cập chức năng này!", 
                "Truy Cập Bị Từ Chối", 
                JOptionPane.WARNING_MESSAGE);
    }
    }//GEN-LAST:event_bt_QuanLyNguoiDungActionPerformed

    private void bt_QuanLySanPhamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_QuanLySanPhamActionPerformed
       QL_SanPham ql = new QL_SanPham(this); 
      ql.setVisible(true);
      this.setVisible(false);
    }//GEN-LAST:event_bt_QuanLySanPhamActionPerformed

    private void jLabel15MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel15MouseClicked
        LoginChinh lg=new LoginChinh();
        lg.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jLabel15MouseClicked

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bt_CaiDatHoSo;
    private javax.swing.JButton bt_QuanLyNguoiDung;
    private javax.swing.JButton bt_QuanLySanPham;
    private javax.swing.JButton bt_ThongKeKhachHang;
    private javax.swing.JButton bt_XemDanhGia;
    private javax.swing.JInternalFrame jInternalFrame1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private com.mycompany.doanjava.custom.JPictureBox jPictureBox1;
    private javax.swing.JLabel lb_KhachHang1;
    private javax.swing.JLabel lb_KhachHang2;
    private javax.swing.JLabel lb_KhachHang3;
    private javax.swing.JLabel lb_KhachHang4;
    private javax.swing.JLabel lb_KhachHang5;
    private javax.swing.JLabel lbl_ChucVu;
    private javax.swing.JLabel lbl_DiaChi;
    private javax.swing.JLabel lbl_Email;
    private javax.swing.JLabel lbl_Gender;
    private javax.swing.JLabel lbl_SoDienThoat;
    private javax.swing.JLabel lbl_Ten;
    private javax.swing.JPanel panel_BieuDo;
    private javax.swing.JPanel panel_ChucNang;
    private javax.swing.JPanel panel_LoGo;
    private com.mycompany.doanjava.custom.JPictureBox pb_avatar;
    // End of variables declaration//GEN-END:variables
}
