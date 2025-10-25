/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.doanjava;

import com.mycompany.doanjava.model.Appointment;
import com.mycompany.doanjava.model.Customer;
import com.mycompany.doanjava.model.User;
import com.mycompany.doanjava.util.HibernateUtil;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author USER
 */
public class KhamBenh extends javax.swing.JFrame {

    private MainKhachHang parentForm;
    private User currentUser;
    private Customer currentCustomer;

    // Danh sách để lưu các triệu chứng đã chọn
    private List<String> trieuChungDaChon = new ArrayList<>();

    // Danh sách tất cả các nút triệu chứng
    private List<JButton> symptomButtons = new ArrayList<>();

    public KhamBenh(MainKhachHang parent, User user) { // << SỬA LỖI 1: Sửa tên tham số 'customerr'
        this.parentForm = parent;
        this.currentUser = user; 
        
        try {
            com.formdev.flatlaf.FlatLightLaf.setup();
            javax.swing.UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatLightLaf());
        } catch (Exception ex) {
            System.err.println("Không thể khởi động FlatLaf!");
        }
        
        initComponents();
        this.setLocationRelativeTo(null);
        bt_XacNhan.setEnabled(false);
        bt_Xoa.setEnabled(false);
        addButtonsToList();
        setupSymptomButtonListeners();
        loadCustomerData();
    }

    /**
     * Constructor rỗng (Dùng cho NetBeans Design và test nhanh)
     */
    public KhamBenh() {
         try { // Thêm FlatLaf
            com.formdev.flatlaf.FlatLightLaf.setup();
            javax.swing.UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatLightLaf());
        } catch (Exception ex) {
            System.err.println("Không thể khởi động FlatLaf!");
        }
        initComponents();
        this.setLocationRelativeTo(null);
        addButtonsToList();
        setupSymptomButtonListeners();
    }
    private void loadCustomerData() {
        if (currentUser == null) {
            JOptionPane.showMessageDialog(this, "Lỗi: Không có thông tin người dùng.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            bt_XacNhan.setEnabled(false);
            return;
        }
        
        Session session = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            // Lấy Customer từ UserID
            this.currentCustomer = session.createQuery("FROM Customer c WHERE c.user.userID = :userId", Customer.class)
                                     .setParameter("userId", currentUser.getUserID())
                                     .uniqueResult();
            
            if (this.currentCustomer == null) {
                 System.err.println("Không tìm thấy thông tin khách hàng cho UserID: " + currentUser.getUserID());
                 JOptionPane.showMessageDialog(this, "Lỗi: Không tìm thấy thông tin khách hàng liên kết.", "Lỗi", JOptionPane.ERROR_MESSAGE);
                 bt_XacNhan.setEnabled(false); // Không cho phép xác nhận nếu không có Customer
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi tải thông tin khách hàng: " + e.getMessage());
            bt_XacNhan.setEnabled(false);
        } finally {
            if (session != null) session.close();
        }
    }
    
    private void addButtonsToList() {
        symptomButtons.add(bt_DauBung);
        symptomButtons.add(bt_NhucDau);
        symptomButtons.add(bt_Ho);
        symptomButtons.add(bt_Cam);
        symptomButtons.add(bt_Ngua);
        symptomButtons.add(bt_SoMui);
        symptomButtons.add(bt_KhoNgu);
        symptomButtons.add(bt_TieuChay);
        symptomButtons.add(bt_PhatBan);
        symptomButtons.add(bt_BuonNon);
        symptomButtons.add(bt_KhoTho);
        symptomButtons.add(bt_KhoTieu);
    }
    
    // Gán sự kiện click cho các nút triệu chứng
    private void setupSymptomButtonListeners() {
        ActionListener symptomListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JButton clickedButton = (JButton) e.getSource();
                String symptom = clickedButton.getText();

                if (trieuChungDaChon.contains(symptom)) {
                    trieuChungDaChon.remove(symptom);
                    clickedButton.setBackground(null);
                } else {
                    trieuChungDaChon.add(symptom);
                    clickedButton.setBackground(Color.CYAN);
                }
                updateSymptomTextField();
            }
        };
        for (JButton button : symptomButtons) {
            button.addActionListener(symptomListener);
        }
    }
    
    // Cập nhật nội dung của txt_Benh
    private void updateSymptomTextField() {
        String displayText = String.join(", ", trieuChungDaChon);
        txt_Benh.setText(displayText);
        
        boolean hasSymptoms = !trieuChungDaChon.isEmpty();
        bt_XacNhan.setEnabled(hasSymptoms);
        bt_Xoa.setEnabled(hasSymptoms);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        bt_DauBung = new javax.swing.JButton();
        bt_NhucDau = new javax.swing.JButton();
        bt_Ho = new javax.swing.JButton();
        bt_Cam = new javax.swing.JButton();
        bt_Ngua = new javax.swing.JButton();
        bt_SoMui = new javax.swing.JButton();
        bt_KhoNgu = new javax.swing.JButton();
        bt_TieuChay = new javax.swing.JButton();
        bt_PhatBan = new javax.swing.JButton();
        bt_BuonNon = new javax.swing.JButton();
        bt_KhoTho = new javax.swing.JButton();
        bt_KhoTieu = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        txt_Benh = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        bt_XacNhan = new javax.swing.JButton();
        txt_KetQua = new javax.swing.JTextField();
        bt_Thoat = new javax.swing.JButton();
        bt_Xoa = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("Khám bệnh Online");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 20, -1, -1));

        bt_DauBung.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        bt_DauBung.setText("Đau Bụng");
        getContentPane().add(bt_DauBung, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 70, -1, -1));

        bt_NhucDau.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        bt_NhucDau.setText("Nhức đầu");
        getContentPane().add(bt_NhucDau, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 130, -1, -1));

        bt_Ho.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        bt_Ho.setText("Ho ");
        getContentPane().add(bt_Ho, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 190, -1, -1));

        bt_Cam.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        bt_Cam.setText("Cảm");
        getContentPane().add(bt_Cam, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 70, -1, -1));

        bt_Ngua.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        bt_Ngua.setText("Ngứa");
        getContentPane().add(bt_Ngua, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 130, -1, -1));

        bt_SoMui.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        bt_SoMui.setText("Sổ mũi");
        getContentPane().add(bt_SoMui, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 190, -1, -1));

        bt_KhoNgu.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        bt_KhoNgu.setText("Khó ngủ");
        getContentPane().add(bt_KhoNgu, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 70, -1, -1));

        bt_TieuChay.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        bt_TieuChay.setText("Tiêu chảy");
        getContentPane().add(bt_TieuChay, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 130, -1, -1));

        bt_PhatBan.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        bt_PhatBan.setText("Phát ban");
        getContentPane().add(bt_PhatBan, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 190, -1, -1));

        bt_BuonNon.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        bt_BuonNon.setText("Buồn nôn");
        getContentPane().add(bt_BuonNon, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 70, -1, -1));

        bt_KhoTho.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        bt_KhoTho.setText("Khó thở");
        getContentPane().add(bt_KhoTho, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 130, -1, -1));

        bt_KhoTieu.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        bt_KhoTieu.setText("Khó tiêu");
        getContentPane().add(bt_KhoTieu, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 190, -1, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setText("Hãy chọn các triệu chứng mà bạn đang mắc phải:");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 230, -1, -1));

        txt_Benh.setEnabled(false);
        getContentPane().add(txt_Benh, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 260, 300, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setText("Kết quả: ");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 330, -1, -1));

        bt_XacNhan.setText("Xác nhận");
        bt_XacNhan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_XacNhanActionPerformed(evt);
            }
        });
        getContentPane().add(bt_XacNhan, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 290, -1, -1));
        getContentPane().add(txt_KetQua, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 330, 230, 30));

        bt_Thoat.setText("Thoát");
        bt_Thoat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_ThoatActionPerformed(evt);
            }
        });
        getContentPane().add(bt_Thoat, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 330, -1, -1));

        bt_Xoa.setText("Xóa");
        bt_Xoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_XoaActionPerformed(evt);
            }
        });
        getContentPane().add(bt_Xoa, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 290, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void bt_ThoatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_ThoatActionPerformed
        this.dispose();
        if (parentForm != null) {
            parentForm.setVisible(true);
        }
    }//GEN-LAST:event_bt_ThoatActionPerformed

    private void bt_XoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_XoaActionPerformed
        // Xóa danh sách triệu chứng
        trieuChungDaChon.clear();
        
        // Đặt lại màu nền cho tất cả các nút
        for (JButton button : symptomButtons) {
            button.setBackground(null);
        }
        
        // Cập nhật lại text field
        updateSymptomTextField();
        
        // Xóa kết quả
        txt_KetQua.setText("");
    }//GEN-LAST:event_bt_XoaActionPerformed

    private void bt_XacNhanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_XacNhanActionPerformed
     String ketQuaChuanDoan = "";
        if (trieuChungDaChon.contains("Ho") && trieuChungDaChon.contains("Sổ mũi") && trieuChungDaChon.contains("Nhức đầu") && trieuChungDaChon.contains("Cảm")) {
            ketQuaChuanDoan = "Cảm cúm (Influenza). Nên nghỉ ngơi, uống nhiều nước.";
        } else if (trieuChungDaChon.contains("Ho") && trieuChungDaChon.contains("Sổ mũi") && trieuChungDaChon.contains("Cảm")) {
            ketQuaChuanDoan = "Cảm lạnh thông thường.";
        } else if (trieuChungDaChon.contains("Ho") && trieuChungDaChon.contains("Khó thở")) {
            ketQuaChuanDoan = "Cảnh báo: Viêm phế quản hoặc Hen suyễn. CẦN ĐI KHÁM NGAY.";
        } else if (trieuChungDaChon.contains("Ho") && trieuChungDaChon.contains("Nhức đầu")) {
            ketQuaChuanDoan = "Viêm họng hoặc cảm lạnh.";
        } else if (trieuChungDaChon.contains("Đau Bụng") && trieuChungDaChon.contains("Tiêu chảy") && trieuChungDaChon.contains("Buồn nôn")) {
            ketQuaChuanDoan = "Ngộ độc thực phẩm hoặc Viêm dạ dày-ruột (trúng thực). Cần bù nước.";
        } else if (trieuChungDaChon.contains("Đau Bụng") && trieuChungDaChon.contains("Buồn nôn") && trieuChungDaChon.contains("Khó tiêu")) {
            ketQuaChuanDoan = "Đau dạ dày (viêm loét) hoặc Trào ngược dạ dày (GERD).";
        } else if (trieuChungDaChon.contains("Đau Bụng") && trieuChungDaChon.contains("Tiêu chảy")) {
            ketQuaChuanDoan = "Rối loạn tiêu hóa.";
        } else if (trieuChungDaChon.contains("Đau Bụng") && trieuChungDaChon.contains("Khó tiêu")) {
            ketQuaChuanDoan = "Chứng khó tiêu hoặc đầy hơi.";
        } else if (trieuChungDaChon.contains("Ngứa") && trieuChungDaChon.contains("Phát ban")) {
            ketQuaChuanDoan = "Dị ứng (thời tiết, thức ăn) hoặc Viêm da tiếp xúc.";
        } else if (trieuChungDaChon.contains("Ngứa") && trieuChungDaChon.contains("Sổ mũi")) {
            ketQuaChuanDoan = "Viêm mũi dị ứng.";
        } else if (trieuChungDaChon.contains("Khó ngủ") && trieuChungDaChon.contains("Nhức đầu") && trieuChungDaChon.contains("Buồn nôn")) {
            ketQuaChuanDoan = "Đau nửa đầu (Migraine) hoặc Căng thẳng nghiêm trọng.";
        } else if (trieuChungDaChon.contains("Khó ngủ") && trieuChungDaChon.contains("Nhức đầu")) {
            ketQuaChuanDoan = "Căng thẳng (Stress) hoặc Rối loạn giấc ngủ.";
        } else if (trieuChungDaChon.contains("Cảm") && trieuChungDaChon.contains("Khó thở")) {
            ketQuaChuanDoan = "Cảm lạnh nặng hoặc dấu hiệu Viêm phổi. Cần đi khám.";
        } else if (trieuChungDaChon.contains("Buồn nôn") && trieuChungDaChon.contains("Nhức đầu")) {
            ketQuaChuanDoan = "Rối loạn tiền đình hoặc Huyết áp thấp.";
        } else if (trieuChungDaChon.contains("Phát ban") && trieuChungDaChon.contains("Nhức đầu")) { // Sửa "Phat ban"
            ketQuaChuanDoan = "Sốt phát ban hoặc Dị ứng thuốc. Cần theo dõi sát.";
        } else if (trieuChungDaChon.size() == 1) {
            String tc = trieuChungDaChon.get(0);
            if (tc.equals("Ho")) ketQuaChuanDoan = "Viêm họng hoặc kích ứng cổ họng."; // << SỬA LỖI 3: Dùng "Ho"
            else if (tc.equals("Nhức đầu")) ketQuaChuanDoan = "Thiếu ngủ hoặc căng thẳng.";
            else if (tc.equals("Đau Bụng")) ketQuaChuanDoan = "Rối loạn tiêu hóa nhẹ.";
            else if (tc.equals("Khó thở")) ketQuaChuanDoan = "Cảnh báo: Vấn đề về tim hoặc phổi. CẦN ĐI KHÁM NGAY.";
            else ketQuaChuanDoan = "Triệu chứng đơn lẻ, cần theo dõi thêm.";
        } else {
            ketQuaChuanDoan = "Các triệu chứng không rõ ràng, nên đi khám bác sĩ để chẩn đoán chính xác.";
        }
        
        txt_KetQua.setText(ketQuaChuanDoan);

        // --- Lưu kết quả vào Database ---
        if (currentUser == null || currentCustomer == null) {
            JOptionPane.showMessageDialog(this, "Không thể lưu lịch sử khám (Lỗi thông tin người dùng).\nKết quả: " + ketQuaChuanDoan);
            return;
        }
        
        Session session = null;
        Transaction tx = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tx = session.beginTransaction();

            Appointment appt = new Appointment();
            appt.setPatient(currentCustomer); 
            appt.setDoctorName("Máy khám bệnh");
            appt.setSpecialty("Khám bệnh Online");
            appt.setAppointmentDate(new Date());
            appt.setStatus("Confirmed");
            appt.setNote("Triệu chứng: " + txt_Benh.getText() + ". Chuẩn đoán: " + ketQuaChuanDoan);
            
            session.persist(appt);
            tx.commit();
            
            JOptionPane.showMessageDialog(this, "Đã lưu kết quả chẩn đoán vào lịch sử khám bệnh.");
            
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi lưu kết quả vào CSDL: " + e.getMessage(), "Lỗi Hệ Thống", JOptionPane.ERROR_MESSAGE);
        } finally {
            if (session != null) session.close();
        }
    }//GEN-LAST:event_bt_XacNhanActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bt_BuonNon;
    private javax.swing.JButton bt_Cam;
    private javax.swing.JButton bt_DauBung;
    private javax.swing.JButton bt_Ho;
    private javax.swing.JButton bt_KhoNgu;
    private javax.swing.JButton bt_KhoTho;
    private javax.swing.JButton bt_KhoTieu;
    private javax.swing.JButton bt_Ngua;
    private javax.swing.JButton bt_NhucDau;
    private javax.swing.JButton bt_PhatBan;
    private javax.swing.JButton bt_SoMui;
    private javax.swing.JButton bt_Thoat;
    private javax.swing.JButton bt_TieuChay;
    private javax.swing.JButton bt_XacNhan;
    private javax.swing.JButton bt_Xoa;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JTextField txt_Benh;
    private javax.swing.JTextField txt_KetQua;
    // End of variables declaration//GEN-END:variables
}
