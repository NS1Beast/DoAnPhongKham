/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.doanjava;

import com.mycompany.doanjava.model.Customer;
import com.mycompany.doanjava.util.HibernateUtil;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import org.hibernate.Session;
import org.hibernate.annotations.Parent;
import org.hibernate.query.Query;

/**
 *
 * @author USER
 */
public class TK_KhachHang extends javax.swing.JFrame {

    // Định dạng ngày tháng và tiền tệ
    private final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("dd/MM/yyyy");
    private final NumberFormat CURRENCY_FORMATTER = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
    private FormNVvaQL parentForm;
    /**
     * Creates new form TK_KhachHang
     */
    public TK_KhachHang(FormNVvaQL parent) {
        this.parentForm = parent;
        try {
            com.formdev.flatlaf.FlatLightLaf.setup();
            javax.swing.UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatLightLaf());
        } catch (Exception ex) {
            System.err.println("Không thể khởi động FlatLaf!");
        }
        
        initComponents(); // Khởi tạo giao diện
        this.setLocationRelativeTo(null); // Căn giữa
        
        // Vô hiệu hóa chỉnh sửa bảng
        jTable1.setEnabled(false); 
        
        // Tải dữ liệu ngay khi mở form
        loadStatistics();
    }

    /**
     * Hàm chính để tải tất cả dữ liệu
     */
    private void loadStatistics() {
        Session session = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            
            // 1. Tải dữ liệu Bảng Khách Hàng (Kết hợp Customer và User)
            loadCustomerTable(session);
            
            // 2. Tải Tổng Doanh Thu (từ Score)
            loadTotalRevenue(session);
            
            // 3. Tải Tổng Thuốc Đã Bán (từ PrescriptionDetail)
            loadTotalMedicinesSold(session);
            
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi tải dữ liệu thống kê: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        } finally {
            if (session != null) session.close();
        }
    }
    
    /**
     * Tải dữ liệu vào jTable1
     * Sử dụng HQL JOIN FETCH để lấy thông tin User cùng lúc
     */
    private void loadCustomerTable(Session session) {
        // HQL: Lấy Customer (c) và tự động lấy User (c.user) liên quan
        Query<Customer> query = session.createQuery("FROM Customer c JOIN FETCH c.user", Customer.class);
        List<Customer> customerList = query.list();
        
        // Chuẩn bị mô hình bảng
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0); // Xóa tất cả các hàng cũ
        
        // Định dạng ngày tháng (nếu có)
        String chuaCapNhat = "Chưa cập nhật";
        
        for (Customer c : customerList) {
            String ngaySinh = (c.getDateOfBirth() != null) ? DATE_FORMAT.format(c.getDateOfBirth()) : chuaCapNhat;
            
            Object[] row = new Object[] {
                c.getPatientID(), // ID (từ Customer)
                c.getUser().getFullName(), // Tên (từ User)
                ngaySinh, // Ngày sinh (từ Customer)
                c.getGender() != null ? c.getGender() : chuaCapNhat, // Giới tính
                c.getAddress() != null ? c.getAddress() : chuaCapNhat, // Địa chỉ
                c.getPhone() != null ? c.getPhone() : chuaCapNhat // SĐT
            };
            model.addRow(row);
        }
    }
    
    /**
     * Tải tổng doanh thu (jLabel3) từ bảng Score
     */
    private void loadTotalRevenue(Session session) {
        try {
            // Tính tổng (SUM) của cột TotalSpent trong bảng Score
            // Kiểu trả về là BigDecimal
            BigDecimal totalRevenue = session.createQuery(
                    "SELECT SUM(s.totalSpent) FROM Score s", BigDecimal.class
            ).uniqueResult();
            
            if (totalRevenue == null) {
                totalRevenue = BigDecimal.ZERO; // Nếu bảng rỗng
            }
            
            jLabel3.setText(CURRENCY_FORMATTER.format(totalRevenue)); // Hiển thị
            
        } catch (Exception e) {
            jLabel3.setText("Lỗi");
            System.err.println("Lỗi tính tổng doanh thu: " + e.getMessage());
        }
    }
    
    /**
     * Tải tổng số lượng thuốc đã bán (jLabel5) từ PrescriptionDetail
     */
    private void loadTotalMedicinesSold(Session session) {
        try {
            // Tính tổng (SUM) của cột Quantity.
            // Kiểu trả về có thể là Long (vì SUM(INT) thường trả về BIGINT)
            Long totalItems = session.createQuery(
                    "SELECT SUM(pd.Quantity) FROM PrescriptionDetail pd", Long.class
            ).uniqueResult();
            
            if (totalItems == null) {
                totalItems = 0L; // Nếu bảng rỗng
            }
            
            jLabel5.setText(String.valueOf(totalItems) + " (viên/chai)"); // Hiển thị
            
        } catch (Exception e) {
            jLabel5.setText("Lỗi");
            System.err.println("Lỗi tính tổng thuốc: " + e.getMessage());
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        bt_Thoat = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-user-32.png"))); // NOI18N
        jLabel1.setText("Thống kê khách hàng");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Tên", "Ngày sinh", "Giới tính", "Địa chỉ", "Số điện thoại"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        bt_Thoat.setText("Thoát");
        bt_Thoat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_ThoatActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Tổng doanh thu: ");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("Dt");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setText("Lượng thuốc đã bán: ");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setText("Lt");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(252, 252, 252))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jScrollPane1)
                        .addGap(24, 24, 24))))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(56, 56, 56)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(66, 66, 66)
                        .addComponent(jLabel4)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(298, 298, 298)
                        .addComponent(bt_Thoat)))
                .addGap(0, 48, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 196, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 30, Short.MAX_VALUE)
                .addComponent(bt_Thoat)
                .addGap(20, 20, 20))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void bt_ThoatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_ThoatActionPerformed
       this.dispose(); 
        if (parentForm != null) {
            parentForm.setVisible(true); 
        }
    }//GEN-LAST:event_bt_ThoatActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bt_Thoat;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables
}
