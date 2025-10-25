/*
 * Click nbfs:
 * Click nbfs:
 */
package com.mycompany.doanjava;

import com.mycompany.doanjava.controller.CartItemControl;
import com.mycompany.doanjava.controller.MedicineControl;
import com.mycompany.doanjava.model.Customer;
import com.mycompany.doanjava.model.Medicine;
import com.mycompany.doanjava.model.User;
import com.mycompany.doanjava.model.Voucher;
import com.mycompany.doanjava.util.HibernateUtil;
import java.awt.Dimension;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.swing.BoxLayout;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import org.hibernate.Session;

/**
 *
 * @author USER
 */
public class Pharmacy extends javax.swing.JFrame {

    private MainKhachHang parentForm;
    private User currentUser;
    private Customer currentCustomer;

    private Map<Integer, CartItemControl> cart = new HashMap<>();

    private BigDecimal originalTotal = BigDecimal.ZERO;
    private BigDecimal discountedTotal = BigDecimal.ZERO;
    private Voucher appliedVoucher = null;

    private final Locale VIETNAM = new Locale("vi", "VN");
    private final NumberFormat CURRENCY_FORMATTER = NumberFormat.getCurrencyInstance(VIETNAM);

    private JScrollPane scrollPaneCart;

    public Pharmacy(MainKhachHang parent, User user) {
        this.parentForm = parent;
        this.currentUser = user;

        initComponents();
        this.setLocationRelativeTo(null);

        pnlMedicineList.setLayout(new BoxLayout(pnlMedicineList, BoxLayout.Y_AXIS));

        panel_ListMua.setLayout(new BoxLayout(panel_ListMua, BoxLayout.Y_AXIS));

        loadMedicines();
        loadCustomerData();

        setupActionListeners();
    }

    private void loadMedicines() {
        Session session = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            List<Medicine> medicineList = session.createQuery("FROM Medicine", Medicine.class).list();
            pnlMedicineList.removeAll();

            for (Medicine med : medicineList) {
                MedicineControl medControl = new MedicineControl(med, this);
                pnlMedicineList.add(medControl);
                pnlMedicineList.add(javax.swing.Box.createRigidArea(new Dimension(0, 5)));
            }

            pnlMedicineList.revalidate();
            pnlMedicineList.repaint();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi tải danh sách thuốc: " + e.getMessage());
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    private void loadCustomerData() {
        Session session = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            currentCustomer = session.createQuery("FROM Customer c WHERE c.user.userID = :userId", Customer.class)
                    .setParameter("userId", currentUser.getUserID())
                    .uniqueResult();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi tải thông tin khách hàng.");
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    public void addToCart(Medicine med, int quantity) {
        if (quantity <= 0) {
            return;
        }

        if (cart.containsKey(med.getMedicineID())) {

            CartItemControl existingItem = cart.get(med.getMedicineID());
            existingItem.updateQuantity(quantity);
        } else {

            CartItemControl newItem = new CartItemControl(med, quantity, this);
            panel_ListMua.add(newItem);
            cart.put(med.getMedicineID(), newItem);
        }

        panel_ListMua.revalidate();
        panel_ListMua.repaint();

        updateTotalPrice();
    }

    public void removeFromCart(CartItemControl item) {
        panel_ListMua.remove(item);
        cart.remove(item.getMedicineID());

        panel_ListMua.revalidate();
        panel_ListMua.repaint();

        updateTotalPrice();
    }

    private void updateTotalPrice() {
        originalTotal = BigDecimal.ZERO;

        for (CartItemControl item : cart.values()) {
            originalTotal = originalTotal.add(item.getSubtotal());
        }

        if (appliedVoucher != null) {
            BigDecimal discountPercent = new BigDecimal(appliedVoucher.getMucGiam()).divide(new BigDecimal(100));
            BigDecimal discountAmount = originalTotal.multiply(discountPercent);
            discountedTotal = originalTotal.subtract(discountAmount);
        } else {
            discountedTotal = originalTotal;
        }

        txt_TongGia.setText(CURRENCY_FORMATTER.format(discountedTotal));
    }

    private void setupActionListeners() {

        bt_ApDungMa.addActionListener(e -> applyVoucher());

        bt_Thoat.addActionListener(e -> {
            this.dispose();
            parentForm.setVisible(true);
        });

        bt_ThanhToan.addActionListener(e -> proceedToCheckout());
    }

    private void applyVoucher() {
        String code = txt_Voucher.getText().trim();
        if (code.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập mã voucher.");
            return;
        }

        Session session = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            Voucher voucher = session.createQuery(
                    "FROM Voucher v WHERE v.maVoucher = :code AND v.luotSuDung > 0 AND v.ngayHetHan >= :today",
                    Voucher.class
            )
                    .setParameter("code", code)
                    .setParameter("today", LocalDate.now())
                    .uniqueResult();

            if (voucher != null) {
                appliedVoucher = voucher;
                JOptionPane.showMessageDialog(this, "Áp dụng mã giảm giá " + voucher.getMucGiam() + "% thành công!");
            } else {
                appliedVoucher = null;
                txt_Voucher.setText("");
                JOptionPane.showMessageDialog(this, "Mã voucher không hợp lệ hoặc đã hết hạn.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            appliedVoucher = null;
            JOptionPane.showMessageDialog(this, "Lỗi khi kiểm tra voucher.");
        } finally {
            if (session != null) {
                session.close();
            }
        }

        updateTotalPrice();
    }

    private void proceedToCheckout() {

        if (cart.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Giỏ hàng của bạn đang trống!");
            return;
        }
        if (currentCustomer == null
                || currentCustomer.getPhone() == null || currentCustomer.getPhone().trim().isEmpty()
                || currentCustomer.getAddress() == null || currentCustomer.getAddress().trim().isEmpty()) {

            int choice = JOptionPane.showConfirmDialog(this,
                    "Vui lòng cập nhật Số điện thoại và Địa chỉ trước khi thanh toán.\nBạn có muốn cập nhật thông tin cá nhân ngay bây giờ không?",
                    "Thiếu Thông Tin",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);

            if (choice == JOptionPane.YES_OPTION) {

                ProfileSetting pf = new ProfileSetting(this.parentForm, this.currentUser);
                pf.setVisible(true);
                this.dispose();
            }
            return;
        }
        JOptionPane.showMessageDialog(this, "Đủ điều kiện! Chuyển sang Form Thanh Toán .");
        FormThanhToan pf = new FormThanhToan(
                this,
                currentUser,
                currentCustomer,
                cart,
                originalTotal,
                discountedTotal,
                appliedVoucher
        );

        pf.setVisible(true);
        this.setVisible(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton1 = new javax.swing.JButton();
        jScrollPane = new javax.swing.JScrollPane();
        pnlMedicineList = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        panel_ListMua = new javax.swing.JPanel();
        panel_ThanhToan = new javax.swing.JPanel();
        bt_ApDungMa = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        txt_TongGia = new javax.swing.JLabel();
        txt_Voucher = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        bt_Thoat = new javax.swing.JButton();
        bt_ThanhToan = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();

        jButton1.setText("jButton1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlMedicineList.setLayout(new java.awt.GridLayout());
        jScrollPane.setViewportView(pnlMedicineList);

        getContentPane().add(jScrollPane, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 143, 440, 442));

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-pharmacy-shop-100.png"))); // NOI18N
        jLabel1.setText("Hiệu thuốc SunLight");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(112, 25, 294, -1));

        panel_ListMua.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        javax.swing.GroupLayout panel_ListMuaLayout = new javax.swing.GroupLayout(panel_ListMua);
        panel_ListMua.setLayout(panel_ListMuaLayout);
        panel_ListMuaLayout.setHorizontalGroup(
            panel_ListMuaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 346, Short.MAX_VALUE)
        );
        panel_ListMuaLayout.setVerticalGroup(
            panel_ListMuaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 446, Short.MAX_VALUE)
        );

        getContentPane().add(panel_ListMua, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 0, 350, 450));

        panel_ThanhToan.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        bt_ApDungMa.setText("Áp dụng ");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-money-32.png"))); // NOI18N
        jLabel2.setText("  Tổng tiền:");

        txt_TongGia.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txt_TongGia.setText("0");

        txt_Voucher.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txt_Voucher.setToolTipText("");

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-voucher-32.png"))); // NOI18N

        bt_Thoat.setText("Thoát");

        bt_ThanhToan.setText("Thanh Toán");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("VNĐ");

        javax.swing.GroupLayout panel_ThanhToanLayout = new javax.swing.GroupLayout(panel_ThanhToan);
        panel_ThanhToan.setLayout(panel_ThanhToanLayout);
        panel_ThanhToanLayout.setHorizontalGroup(
            panel_ThanhToanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_ThanhToanLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(panel_ThanhToanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panel_ThanhToanLayout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txt_TongGia, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panel_ThanhToanLayout.createSequentialGroup()
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panel_ThanhToanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panel_ThanhToanLayout.createSequentialGroup()
                                .addComponent(bt_ThanhToan)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(bt_Thoat, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(panel_ThanhToanLayout.createSequentialGroup()
                                .addComponent(txt_Voucher, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(bt_ApDungMa)))))
                .addContainerGap(34, Short.MAX_VALUE))
        );
        panel_ThanhToanLayout.setVerticalGroup(
            panel_ThanhToanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_ThanhToanLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(panel_ThanhToanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txt_TongGia)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panel_ThanhToanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addGroup(panel_ThanhToanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txt_Voucher, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(bt_ApDungMa)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panel_ThanhToanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(bt_Thoat)
                    .addComponent(bt_ThanhToan))
                .addContainerGap(7, Short.MAX_VALUE))
        );

        getContentPane().add(panel_ThanhToan, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 450, 350, 130));

        pack();
    }// </editor-fold>//GEN-END:initComponents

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
                dummyUser.setUserID(1);
                dummyUser.setRole("KhachHang");

                MainKhachHang dummyParent = new MainKhachHang(dummyUser);

                new Pharmacy(dummyParent, dummyUser).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bt_ApDungMa;
    private javax.swing.JButton bt_ThanhToan;
    private javax.swing.JButton bt_Thoat;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane;
    private javax.swing.JPanel panel_ListMua;
    private javax.swing.JPanel panel_ThanhToan;
    private javax.swing.JPanel pnlMedicineList;
    private javax.swing.JLabel txt_TongGia;
    private javax.swing.JTextField txt_Voucher;
    // End of variables declaration//GEN-END:variables
}
