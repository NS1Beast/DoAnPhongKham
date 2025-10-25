/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.doanjava;

import com.mycompany.doanjava.model.Gift;
import com.mycompany.doanjava.model.Medicine;
import com.mycompany.doanjava.model.Voucher;
import com.mycompany.doanjava.util.HibernateUtil;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.WindowConstants;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

/**
 *
 * @author USER
 */
public class QL_SanPham extends javax.swing.JFrame {

    // Model cho 3 bảng
    private DefaultTableModel medicineTableModel;
    private DefaultTableModel voucherTableModel;
    private DefaultTableModel giftTableModel; 
    
    private final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");
    private final NumberFormat CURRENCY_PARSER = NumberFormat.getNumberInstance(new Locale("vi", "VN"));
    private FormNVvaQL parentForm; // << THÊM FORM CHA

    public QL_SanPham(FormNVvaQL parent) {
        this.parentForm = parent; // Lưu form cha
        
        try {
            com.formdev.flatlaf.FlatLightLaf.setup();
            javax.swing.UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatLightLaf());
        } catch (Exception ex) {
            System.err.println("Không thể khởi động FlatLaf!");
        }
        
        initComponents();
        this.setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        
        // Gán tableModel
        this.medicineTableModel = (DefaultTableModel) jTable1.getModel();
        this.voucherTableModel = (DefaultTableModel) jTable2.getModel();
        this.giftTableModel = (DefaultTableModel) jTable3.getModel(); 

        // Cài đặt bảng
        jTable1.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        jTable2.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        jTable3.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Thêm sự kiện click cho 3 JTable
        addMedicineTableClickListener(); // Sửa tên
        addVoucherTableClickListener();
        addGiftTableClickListener(); // << THÊM
        
        // Tải dữ liệu
        loadMedicineData();
        loadVoucherData();
        loadGiftData(); // << THÊM
    }
    
    /**
     * Constructor rỗng (Dùng cho NetBeans Design)
     */
    public QL_SanPham() {
         try {
            com.formdev.flatlaf.FlatLightLaf.setup();
            javax.swing.UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatLightLaf());
        } catch (Exception ex) { /*...*/ }
        initComponents();
        this.setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        this.medicineTableModel = (DefaultTableModel) jTable1.getModel();
        this.voucherTableModel = (DefaultTableModel) jTable2.getModel();
        this.giftTableModel = (DefaultTableModel) jTable3.getModel();
        addMedicineTableClickListener();
        addVoucherTableClickListener();
        addGiftTableClickListener();
        loadMedicineData();
        loadVoucherData();
        loadGiftData();
    }

    // --- (Hàm loadMedicineData) ---
    private void loadMedicineData() {
        Session session = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            List<Medicine> medicineList = session.createQuery("FROM Medicine", Medicine.class).list();
            medicineTableModel.setRowCount(0); 
            for (Medicine med : medicineList) {
                String hsd = (med.getExpiryDate() != null) ? DATE_FORMAT.format(med.getExpiryDate()) : "N/A";
                Object[] row = {
                    med.getMedicineID(), med.getMedicineName(), med.getUnit(),
                    med.getStock(), hsd, med.getPrice(), med.getHinhAnh()
                };
                medicineTableModel.addRow(row);
            }
        } catch (Exception e) { e.printStackTrace(); } 
        finally { if (session != null) session.close(); }
    }

    // << SỬA LỖI LOGIC: Đổi tên và sửa trường >>
private void clearMedicineForm() {
    txt_TenThuoc.setText("");
    txt_LoaiThuoc.setText("");
    txt_SoLuong1.setText(""); // Sửa: Dùng txt_SoLuong1
    txt_Gia1.setText(""); // Sửa: Dùng txt_Gia1
    txt_HinhAnh1.setText(""); // Sửa: Dùng txt_HinhAnh1
    jDateChooser1.setDate(null);
    jTable1.clearSelection();
}
    
    // << SỬA LỖI LOGIC: Sửa tên hàm và tên biến >>
    private void addMedicineTableClickListener() { 
       jTable1.getSelectionModel().addListSelectionListener(e -> {
        if (!e.getValueIsAdjusting() && jTable1.getSelectedRow() != -1) {
            int row = jTable1.getSelectedRow();
            
            txt_TenThuoc.setText(getTableModelValue(medicineTableModel, row, 1));
            txt_LoaiThuoc.setText(getTableModelValue(medicineTableModel, row, 2));
            txt_SoLuong1.setText(getTableModelValue(medicineTableModel, row, 3)); // Sửa: Dùng txt_SoLuong1
            
            try {
                Date hsd = DATE_FORMAT.parse(getTableModelValue(medicineTableModel, row, 4));
                jDateChooser1.setDate(hsd);
            } catch (ParseException | NullPointerException ex) {
                jDateChooser1.setDate(null);
            }
            
            txt_Gia1.setText(getTableModelValue(medicineTableModel, row, 5)); // Sửa: Dùng txt_Gia1
            txt_HinhAnh1.setText(getTableModelValue(medicineTableModel, row, 6)); // Sửa: Dùng txt_HinhAnh1
        }
    });
    }

    // =================================================================
    // LOGIC CHO VOUCHER (Giữ nguyên)
    // =================================================================
    private void loadVoucherData() {
        Session session = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            List<Voucher> voucherList = session.createQuery("FROM Voucher", Voucher.class).list();
            voucherTableModel.setRowCount(0);
            for (Voucher v : voucherList) {
                String hsd = (v.getNgayHetHan() != null) ? DATE_FORMAT.format(v.getNgayHetHan()) : "N/A";
                Object[] row = {
                    v.getVoucherID(), v.getMaVoucher(), v.getMucGiam() + "%",
                    v.getLuotSuDung(), hsd
                };
                voucherTableModel.addRow(row);
            }
        } catch (Exception e) { e.printStackTrace(); } 
        finally { if (session != null) session.close(); }
    }

    private void addVoucherTableClickListener() {
        jTable2.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && jTable2.getSelectedRow() != -1) {
                int row = jTable2.getSelectedRow();
                txt_MaVoucher.setText(getTableModelValue(voucherTableModel, row, 1));
                String mucGiamStr = getTableModelValue(voucherTableModel, row, 2).replace("%", "");
                txt_MucGiam.setText(mucGiamStr);
                txt_LuotSuDung.setText(getTableModelValue(voucherTableModel, row, 3));
                try {
                    Date hsd = DATE_FORMAT.parse(getTableModelValue(voucherTableModel, row, 4));
                    jDateChooser2.setDate(hsd);
                } catch (ParseException | NullPointerException ex) {
                    jDateChooser2.setDate(null);
                }
            }
        });
    }

    private void clearVoucherForm() {
        txt_MaVoucher.setText("");
        txt_MucGiam.setText("");
        txt_LuotSuDung.setText("");
        jDateChooser2.setDate(null);
        jTable2.clearSelection();
    }
    
    // =================================================================
    // LOGIC MỚI CHO GIFT (QUÀ)
    // =================================================================
    
    private void loadGiftData() {
        Session session = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            Query<Gift> query = session.createQuery("FROM Gift", Gift.class);
            List<Gift> giftList = query.list();
            
            giftTableModel.setRowCount(0);
            
            for (Gift g : giftList) {
                Object[] row = new Object[] {
                    g.getGiftID(),
                    g.getTenQua(),
                    g.getDiem(),
                    g.getHinhAnh()
                };
                giftTableModel.addRow(row);
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi tải danh sách quà: " + e.getMessage());
        } finally {
            if (session != null) session.close();
        }
    }
    
    private void addGiftTableClickListener() {
        jTable3.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting() && jTable3.getSelectedRow() != -1) {
                    int selectedRow = jTable3.getSelectedRow();
                    
                    // Điền vào các ô Quà (txt_TenQua, txt_Diem, txt_HinhAnh)
                    txt_TenQua.setText(getTableModelValue(giftTableModel, selectedRow, 1));
                    txt_Diem.setText(getTableModelValue(giftTableModel, selectedRow, 2));
                    txt_HinhAnh.setText(getTableModelValue(giftTableModel, selectedRow, 3)); // Sửa: Dùng txt_HinhAnh
                }
            }
        });
    }
    
    private void clearGiftForm() {
        txt_TenQua.setText("");
        txt_Diem.setText("");
        txt_HinhAnh.setText(""); // Sửa: Dùng txt_HinhAnh
        jTable3.clearSelection();
    }
    
    // Hàm tiện ích lấy giá trị từ model (tránh lỗi NullPointer)
    private String getTableModelValue(DefaultTableModel model, int row, int col) {
        Object value = model.getValueAt(row, col);
        return (value != null) ? value.toString() : "";
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jDateChooser1 = new com.toedter.calendar.JDateChooser();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txt_TenThuoc = new javax.swing.JTextField();
        txt_TenQua = new javax.swing.JTextField();
        txt_LoaiThuoc = new javax.swing.JTextField();
        txt_HinhAnh = new javax.swing.JTextField();
        txt_Diem = new javax.swing.JTextField();
        bt_ThemSua = new javax.swing.JButton();
        bt_XoaThuoc = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        txt_MaVoucher = new javax.swing.JTextField();
        txt_MucGiam = new javax.swing.JTextField();
        txt_LuotSuDung = new javax.swing.JTextField();
        jDateChooser2 = new com.toedter.calendar.JDateChooser();
        bt_ThemSuaVoucher = new javax.swing.JButton();
        bt_XoaVoucher = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTable3 = new javax.swing.JTable();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        txt_Gia1 = new javax.swing.JTextField();
        txt_SoLuong1 = new javax.swing.JTextField();
        txt_HinhAnh1 = new javax.swing.JTextField();
        bt_ThemSuaQua = new javax.swing.JButton();
        bt_XoaQua = new javax.swing.JButton();
        bt_Thoat = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-attach-32.png"))); // NOI18N
        jLabel1.setText("Quản Lý Sản Phẩm");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(289, 6, 211, -1));

        jDateChooser1.setDateFormatString("yyyy/MM/dd");
        jDateChooser1.setMinSelectableDate(new java.util.Date(-62135791113000L));
        getContentPane().add(jDateChooser1, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 230, 130, 30));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Tên thuốc", "Unit", "Stock", "HSD", "Giá", "Hình Ảnh"
            }
        ));
        jScrollPane1.setViewportView(jTable1);
        if (jTable1.getColumnModel().getColumnCount() > 0) {
            jTable1.getColumnModel().getColumn(4).setHeaderValue("HSD");
            jTable1.getColumnModel().getColumn(5).setHeaderValue("Giá");
            jTable1.getColumnModel().getColumn(6).setHeaderValue("Hình Ảnh");
        }

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 50, 730, 160));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Tên thuốc");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 230, 80, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("Hình ảnh");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 740, 62, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setText("Loại");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 230, 40, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setText("Hạn sử dụng");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 230, 100, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setText("Tên quà");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 730, 62, -1));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel7.setText("Điểm");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 740, 90, -1));

        txt_TenThuoc.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        getContentPane().add(txt_TenThuoc, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 230, 110, -1));

        txt_TenQua.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        getContentPane().add(txt_TenQua, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 730, 110, -1));

        txt_LoaiThuoc.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        getContentPane().add(txt_LoaiThuoc, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 230, 110, -1));

        txt_HinhAnh.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        getContentPane().add(txt_HinhAnh, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 730, 110, -1));

        txt_Diem.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        getContentPane().add(txt_Diem, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 730, 110, -1));

        bt_ThemSua.setText("Thêm/Sửa");
        bt_ThemSua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_ThemSuaActionPerformed(evt);
            }
        });
        getContentPane().add(bt_ThemSua, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 220, -1, -1));

        bt_XoaThuoc.setText("Xóa thuốc");
        bt_XoaThuoc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_XoaThuocActionPerformed(evt);
            }
        });
        getContentPane().add(bt_XoaThuoc, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 270, -1, -1));

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "Mã Voucher", "Mức Giảm", "Lượt sử dụng", "HSD"
            }
        ));
        jScrollPane2.setViewportView(jTable2);
        if (jTable2.getColumnModel().getColumnCount() > 0) {
            jTable2.getColumnModel().getColumn(4).setHeaderValue("HSD");
        }

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 330, 730, 160));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel8.setText("Mã voucher");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 500, 100, -1));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel9.setText("Lượt sử dụng");
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 500, 100, -1));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel10.setText("Mức giảm");
        getContentPane().add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 540, 70, -1));

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel11.setText("Hạn sử dụng");
        getContentPane().add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 540, 90, -1));

        txt_MaVoucher.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        getContentPane().add(txt_MaVoucher, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 500, 110, -1));

        txt_MucGiam.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        getContentPane().add(txt_MucGiam, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 540, 110, -1));

        txt_LuotSuDung.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        getContentPane().add(txt_LuotSuDung, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 500, 110, -1));

        jDateChooser2.setDateFormatString("yyyy/MM/dd");
        jDateChooser2.setMinSelectableDate(new java.util.Date(-62135791113000L));
        getContentPane().add(jDateChooser2, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 540, 130, 30));

        bt_ThemSuaVoucher.setText("Thêm/Sửa");
        bt_ThemSuaVoucher.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_ThemSuaVoucherActionPerformed(evt);
            }
        });
        getContentPane().add(bt_ThemSuaVoucher, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 500, 100, -1));

        bt_XoaVoucher.setText("Xóa voucher");
        bt_XoaVoucher.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_XoaVoucherActionPerformed(evt);
            }
        });
        getContentPane().add(bt_XoaVoucher, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 540, -1, -1));

        jTable3.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID", "Tên quà", "Điểm", "Hình ảnh"
            }
        ));
        jScrollPane3.setViewportView(jTable3);

        getContentPane().add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 590, 730, 130));

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel12.setText("Số lượng");
        getContentPane().add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 280, 62, 20));

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel13.setText("Giá");
        getContentPane().add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 280, 62, 20));

        jLabel14.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel14.setText("Hình Ảnh");
        getContentPane().add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 280, 90, 20));

        txt_Gia1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        getContentPane().add(txt_Gia1, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 270, 110, 30));

        txt_SoLuong1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        getContentPane().add(txt_SoLuong1, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 270, 110, 30));

        txt_HinhAnh1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        getContentPane().add(txt_HinhAnh1, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 270, 110, 30));

        bt_ThemSuaQua.setText("Thêm/Sửa");
        bt_ThemSuaQua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_ThemSuaQuaActionPerformed(evt);
            }
        });
        getContentPane().add(bt_ThemSuaQua, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 730, -1, -1));

        bt_XoaQua.setText("Xóa");
        bt_XoaQua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_XoaQuaActionPerformed(evt);
            }
        });
        getContentPane().add(bt_XoaQua, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 760, 90, -1));

        bt_Thoat.setText("Thoát");
        bt_Thoat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_ThoatActionPerformed(evt);
            }
        });
        getContentPane().add(bt_Thoat, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void bt_ThemSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_ThemSuaActionPerformed
        String tenThuoc = txt_TenThuoc.getText().trim();
    if (tenThuoc.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Tên thuốc không được để trống.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        return;
    }

    Session session = null;
    Transaction tx = null;
    try {
        session = HibernateUtil.getSessionFactory().openSession();
        tx = session.beginTransaction();
        
        // 1. Kiểm tra thuốc tồn tại (dựa trên Tên Thuốc)
        Query<Medicine> query = session.createQuery("FROM Medicine WHERE medicineName = :name", Medicine.class);
        query.setParameter("name", tenThuoc);
        Medicine existingMedicine = query.uniqueResult();
        
        Medicine med;
        String message;
        
        if (existingMedicine != null) {
            // --- CẬP NHẬT (SỬA) ---
            med = existingMedicine;
            message = "Cập nhật thuốc thành công!";
        } else {
            // --- THÊM MỚI ---
            med = new Medicine();
            med.setMedicineName(tenThuoc);
            message = "Thêm thuốc mới thành công!";
        }
        
        // 2. Gán (hoặc cập nhật) các giá trị từ JTextField (ĐÃ SỬA LỖI)
        med.setUnit(txt_LoaiThuoc.getText().trim());
        med.setHinhAnh(txt_HinhAnh1.getText().trim()); // << SỬA: Lấy từ txt_HinhAnh1
        
        // 3. Xử lý số và ngày (ĐÃ SỬA LỖI)
        try {
            med.setStock(Integer.parseInt(txt_SoLuong1.getText().trim())); // << SỬA: Lấy từ txt_SoLuong1
        } catch (NumberFormatException e) {
            med.setStock(0); 
        }
        
        try {
            Number priceNumber = CURRENCY_PARSER.parse(txt_Gia1.getText().trim()); // << SỬA: Lấy từ txt_Gia1
            med.setPrice(BigDecimal.valueOf(priceNumber.doubleValue()));
        } catch (ParseException | NumberFormatException e) {
            med.setPrice(BigDecimal.ZERO);
        }
        
        med.setExpiryDate(jDateChooser1.getDate());
        
        // 4. Lưu
        if (existingMedicine != null) {
            session.merge(med);
        } else {
            session.persist(med);
        }
        
        tx.commit();
        JOptionPane.showMessageDialog(this, message);
        
        loadMedicineData();
        clearMedicineForm(); // Sửa: gọi hàm clear medicine

    } catch (Exception e) {
        if (tx != null) tx.rollback();
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Lỗi khi lưu thuốc: " + e.getMessage(), "Lỗi Hệ Thống", JOptionPane.ERROR_MESSAGE);
    } finally {
        if (session != null) session.close();
    }
    }//GEN-LAST:event_bt_ThemSuaActionPerformed

    private void bt_XoaThuocActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_XoaThuocActionPerformed
        int selectedRow = jTable1.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một loại thuốc để xóa.", "Chưa chọn", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Xác nhận xóa
        int confirm = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc chắn muốn xóa thuốc này không?\nHành động này không thể hoàn tác.",
                "Xác Nhận Xóa", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        // Lấy ID từ bảng
        Integer medicineID = (Integer) medicineTableModel.getValueAt(selectedRow, 0);

        Session session = null;
        Transaction tx = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tx = session.beginTransaction();
            
            Medicine medToDelete = session.get(Medicine.class, medicineID);
            
            if (medToDelete != null) {
                session.delete(medToDelete); // Xóa
                tx.commit();
                
                JOptionPane.showMessageDialog(this, "Xóa thuốc thành công!");
                loadMedicineData(); // Tải lại bảng
            } else {
                JOptionPane.showMessageDialog(this, "Không tìm thấy thuốc để xóa.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            // Lỗi này thường xảy ra nếu thuốc đang được dùng trong PrescriptionDetail
            if (e.getMessage().contains("constraint violation")) {
                 JOptionPane.showMessageDialog(this, "Không thể xóa thuốc này!\nThuốc đã được sử dụng trong một đơn thuốc.", "Lỗi Ràng Buộc", JOptionPane.ERROR_MESSAGE);
            } else {
                 JOptionPane.showMessageDialog(this, "Lỗi khi xóa thuốc: " + e.getMessage(), "Lỗi Hệ Thống", JOptionPane.ERROR_MESSAGE);
            }
        } finally {
            if (session != null) session.close();
        }
    }//GEN-LAST:event_bt_XoaThuocActionPerformed

    private void bt_ThemSuaVoucherActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_ThemSuaVoucherActionPerformed
        String maVoucher = txt_MaVoucher.getText().trim();
        if (maVoucher.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Mã voucher không được để trống.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Session session = null;
        Transaction tx = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tx = session.beginTransaction();
            
            // 1. Kiểm tra voucher tồn tại (dựa trên Mã Voucher)
            Voucher existingVoucher = session.createQuery("FROM Voucher WHERE maVoucher = :code", Voucher.class)
                                              .setParameter("code", maVoucher)
                                              .uniqueResult();
            
            Voucher v;
            String message;
            
            if (existingVoucher != null) {
                // --- CẬP NHẬT (SỬA) ---
                v = existingVoucher;
                message = "Cập nhật voucher thành công!";
            } else {
                // --- THÊM MỚI ---
                v = new Voucher();
                v.setMaVoucher(maVoucher);
                message = "Thêm voucher mới thành công!";
            }
            
            // 2. Gán (hoặc cập nhật) các giá trị
            try {
                v.setMucGiam(Integer.parseInt(txt_MucGiam.getText().trim()));
            } catch (NumberFormatException e) {
                v.setMucGiam(0); // Mặc định 0%
            }
            
            try {
                v.setLuotSuDung(Integer.parseInt(txt_LuotSuDung.getText().trim()));
            } catch (NumberFormatException e) {
                v.setLuotSuDung(0); // Mặc định 0 lượt
            }
            
            v.setNgayHetHan(jDateChooser2.getDate());
            
            // 4. Lưu
            if (existingVoucher != null) {
                session.merge(v);
            } else {
                session.persist(v);
            }
            
            tx.commit();
            JOptionPane.showMessageDialog(this, message);
            
            // Tải lại bảng và xóa trắng các ô
            loadVoucherData();
            clearVoucherForm();

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi lưu voucher: " + e.getMessage(), "Lỗi Hệ Thống", JOptionPane.ERROR_MESSAGE);
        } finally {
            if (session != null) session.close();
        }
    }//GEN-LAST:event_bt_ThemSuaVoucherActionPerformed

    private void bt_XoaVoucherActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_XoaVoucherActionPerformed
        int selectedRow = jTable2.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một voucher để xóa.", "Chưa chọn", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc chắn muốn xóa voucher này không?",
                "Xác Nhận Xóa", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        Integer voucherID = (Integer) voucherTableModel.getValueAt(selectedRow, 0);

        Session session = null;
        Transaction tx = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tx = session.beginTransaction();
            
            Voucher vToDelete = session.get(Voucher.class, voucherID);
            
            if (vToDelete != null) {
                session.delete(vToDelete); // Xóa
                tx.commit();
                
                JOptionPane.showMessageDialog(this, "Xóa voucher thành công!");
                loadVoucherData(); // Tải lại bảng voucher
                clearVoucherForm(); // Xóa trắng các ô voucher
            } else {
                JOptionPane.showMessageDialog(this, "Không tìm thấy voucher để xóa.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi xóa voucher: " + e.getMessage(), "Lỗi Hệ Thống", JOptionPane.ERROR_MESSAGE);
        } finally {
            if (session != null) session.close();
        }
    }//GEN-LAST:event_bt_XoaVoucherActionPerformed

    private void bt_ThemSuaQuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_ThemSuaQuaActionPerformed
        String tenQua = txt_TenQua.getText().trim();
        if (tenQua.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tên quà không được để trống.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Session session = null;
        Transaction tx = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tx = session.beginTransaction();
            
            // 1. Kiểm tra quà tồn tại (dựa trên Tên Quà)
            Gift existingGift = session.createQuery("FROM Gift WHERE tenQua = :name", Gift.class)
                                        .setParameter("name", tenQua)
                                        .uniqueResult();
            
            Gift g;
            String message;
            
            if (existingGift != null) {
                // --- CẬP NHẬT (SỬA) ---
                g = existingGift;
                message = "Cập nhật quà thành công!";
            } else {
                // --- THÊM MỚI ---
                g = new Gift();
                g.setTenQua(tenQua);
                message = "Thêm quà mới thành công!";
            }
            
            // 2. Gán (hoặc cập nhật) các giá trị
            g.setHinhAnh(txt_HinhAnh1.getText().trim());
            
            try {
                g.setDiem(Integer.parseInt(txt_Diem.getText().trim()));
            } catch (NumberFormatException e) {
                g.setDiem(0); // Mặc định 0 điểm
            }
            
            // 3. Lưu
            if (existingGift != null) {
                session.merge(g);
            } else {
                session.persist(g);
            }
            
            tx.commit();
            JOptionPane.showMessageDialog(this, message);
            
            loadGiftData();
            clearGiftForm();

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi lưu quà: " + e.getMessage(), "Lỗi Hệ Thống", JOptionPane.ERROR_MESSAGE);
        } finally {
            if (session != null) session.close();
        }
    }//GEN-LAST:event_bt_ThemSuaQuaActionPerformed

    private void bt_XoaQuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_XoaQuaActionPerformed
        int selectedRow = jTable3.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một món quà để xóa.", "Chưa chọn", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc chắn muốn xóa món quà này không?",
                "Xác Nhận Xóa", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        Integer giftID = (Integer) giftTableModel.getValueAt(selectedRow, 0);

        Session session = null;
        Transaction tx = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tx = session.beginTransaction();
            
            Gift gToDelete = session.get(Gift.class, giftID);
            
            if (gToDelete != null) {
                session.delete(gToDelete);
                tx.commit();
                JOptionPane.showMessageDialog(this, "Xóa quà thành công!");
                loadGiftData();
                clearGiftForm();
            } else {
                JOptionPane.showMessageDialog(this, "Không tìm thấy quà để xóa.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi xóa quà: " + e.getMessage(), "Lỗi Hệ Thống", JOptionPane.ERROR_MESSAGE);
        } finally {
            if (session != null) session.close();
        }
    }//GEN-LAST:event_bt_XoaQuaActionPerformed

    private void bt_ThoatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_ThoatActionPerformed
        this.dispose();
        if (parentForm != null) {
            parentForm.setVisible(true);
        }
    }//GEN-LAST:event_bt_ThoatActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bt_ThemSua;
    private javax.swing.JButton bt_ThemSuaQua;
    private javax.swing.JButton bt_ThemSuaVoucher;
    private javax.swing.JButton bt_Thoat;
    private javax.swing.JButton bt_XoaQua;
    private javax.swing.JButton bt_XoaThuoc;
    private javax.swing.JButton bt_XoaVoucher;
    private com.toedter.calendar.JDateChooser jDateChooser1;
    private com.toedter.calendar.JDateChooser jDateChooser2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JTable jTable3;
    private javax.swing.JTextField txt_Diem;
    private javax.swing.JTextField txt_Gia1;
    private javax.swing.JTextField txt_HinhAnh;
    private javax.swing.JTextField txt_HinhAnh1;
    private javax.swing.JTextField txt_LoaiThuoc;
    private javax.swing.JTextField txt_LuotSuDung;
    private javax.swing.JTextField txt_MaVoucher;
    private javax.swing.JTextField txt_MucGiam;
    private javax.swing.JTextField txt_SoLuong1;
    private javax.swing.JTextField txt_TenQua;
    private javax.swing.JTextField txt_TenThuoc;
    // End of variables declaration//GEN-END:variables
}
