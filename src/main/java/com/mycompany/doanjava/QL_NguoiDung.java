/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.doanjava;

import com.mycompany.doanjava.model.User;
import com.mycompany.doanjava.util.HibernateUtil;
import java.text.SimpleDateFormat;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableModel;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

/**
 *
 * @author USER
 */
public class QL_NguoiDung extends javax.swing.JFrame {

    private FormNVvaQL parentForm; // Form cha (FormNVvaQL)
    private DefaultTableModel tableModel; // << SỬA: Khai báo tableModel ở đây
    private final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("dd/MM/yyyy HH:mm");

    /**
     * Constructor chính, nhận form cha
     */
    public QL_NguoiDung(FormNVvaQL parent) {
        this.parentForm = parent;
        
        // Cài đặt Look and Feel
        try {
            com.formdev.flatlaf.FlatLightLaf.setup();
            javax.swing.UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatLightLaf());
        } catch (Exception ex) {
            System.err.println("Không thể khởi động FlatLaf!");
        }

        initComponents(); // Gọi hàm initComponents tự tạo
        
        // << SỬA: Gán tableModel SAU KHI initComponents >>
        this.tableModel = (DefaultTableModel) jTable1.getModel();
        
        this.setTitle("Quản Lý Người Dùng");
        this.setLocationRelativeTo(null); // Căn giữa
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE); // Chỉ đóng form này
        
        // Tải dữ liệu
        loadUserData();
    }

    /**
     * Constructor rỗng (Dùng cho NetBeans Design)
     */
    public QL_NguoiDung() {
        initComponents();
        this.tableModel = (DefaultTableModel) jTable1.getModel(); // << SỬA
        loadUserData(); // Tải dữ liệu khi test
    }

    /**
     * Tải dữ liệu User lên JTable
     */
    private void loadUserData() {
        Session session = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            
            Query<User> query = session.createQuery("FROM User u ORDER BY u.userID", User.class);
            List<User> userList = query.list();
            
            tableModel.setRowCount(0); // Xóa dữ liệu cũ
            
            for (User u : userList) {
                String trangThai = u.isActive() ? "Hoạt động" : "Bị khóa";
                String ngayTao = (u.getCreatedAt() != null) ? DATE_FORMAT.format(u.getCreatedAt()) : "N/A";
                
                Object[] row = new Object[] {
                    u.getUserID(),
                    u.getFullName(),
                    u.getEmail(),
                    u.getRole(),
                    trangThai,
                    ngayTao
                };
                tableModel.addRow(row);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi tải dữ liệu Người dùng: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        } finally {
            if (session != null) session.close();
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        bt_Active = new javax.swing.JButton();
        bt_Thoat = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-user-32.png"))); // NOI18N
        jLabel1.setText("Quản lý người dùng");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "UserID", "FullName", "Email", "Role", "IsActive", "CreatedAt"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        bt_Active.setText("Active");
        bt_Active.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_ActiveActionPerformed(evt);
            }
        });

        bt_Thoat.setText("Thoát");
        bt_Thoat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_ThoatActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(154, 154, 154)
                .addComponent(bt_Active)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(bt_Thoat)
                .addGap(146, 146, 146))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(29, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 217, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(191, 191, 191))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 572, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(22, 22, 22))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 318, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(bt_Active)
                    .addComponent(bt_Thoat))
                .addContainerGap(25, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void bt_ThoatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_ThoatActionPerformed
       this.dispose();
        if (parentForm != null) {
            parentForm.setVisible(true);
        }
    }//GEN-LAST:event_bt_ThoatActionPerformed

    private void bt_ActiveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_ActiveActionPerformed
      int selectedRow = jTable1.getSelectedRow(); 
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một người dùng trên bảng.", "Chưa chọn", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 2. Lấy thông tin từ hàng đã chọn
        Integer userID = (Integer) tableModel.getValueAt(selectedRow, 0);
        String role = (String) tableModel.getValueAt(selectedRow, 3);
        String currentState = (String) tableModel.getValueAt(selectedRow, 4);

        // 3. Kiểm tra logic: Không cho phép đổi trạng thái "QuanLy"
        if ("QuanLy".equals(role)) {
            JOptionPane.showMessageDialog(this, "Không thể thay đổi trạng thái của tài khoản Quản Lý.", "Hành động bị cấm", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 4. Xác nhận thay đổi
        boolean newStatus = !currentState.equals("Hoạt động"); // Đảo ngược trạng thái
        String actionText = newStatus ? "KÍCH HOẠT" : "KHÓA";
        int confirm = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc muốn " + actionText + " tài khoản này không?",
                "Xác Nhận", JOptionPane.YES_NO_OPTION);
        
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        // 5. Cập nhật vào Database
        Session session = null;
        Transaction tx = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tx = session.beginTransaction();
            
            User userToUpdate = session.get(User.class, userID); // Lấy user từ DB
            if (userToUpdate != null) {
                userToUpdate.setActive(newStatus); // Cập nhật trạng thái mới
                session.merge(userToUpdate); // Lưu thay đổi
                tx.commit();
                
                JOptionPane.showMessageDialog(this, "Cập nhật trạng thái thành công!");
                loadUserData(); // Tải lại bảng để hiển thị thay đổi
                
            } else {
                JOptionPane.showMessageDialog(this, "Không tìm thấy người dùng trong CSDL.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi cập nhật trạng thái: " + e.getMessage(), "Lỗi Hệ Thống", JOptionPane.ERROR_MESSAGE);
        } finally {
            if (session != null) session.close();
        }
    }//GEN-LAST:event_bt_ActiveActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
       try {
            com.formdev.flatlaf.FlatLightLaf.setup();
            javax.swing.UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatLightLaf());
        } catch (Exception ex) {
            System.err.println("Không thể khởi động FlatLaf!");
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                User dummyUser = new User();
                FormNVvaQL dummyParent = new FormNVvaQL(dummyUser);
                
                new QL_NguoiDung(dummyParent).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bt_Active;
    private javax.swing.JButton bt_Thoat;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables
}
