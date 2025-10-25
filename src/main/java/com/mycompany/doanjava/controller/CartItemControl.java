package com.mycompany.doanjava.controller;

import com.mycompany.doanjava.Pharmacy;
import com.mycompany.doanjava.model.Medicine;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;


public class CartItemControl extends JPanel {

    private JLabel lblTenVaSoLuong;
    private JLabel lblThanhTien;
    private JButton btnXoa;

    private Medicine medicine;
    private int quantity;
    private Pharmacy parentPharmacy;

    public CartItemControl(Medicine medicine, int quantity, Pharmacy parent) {
        this.medicine = medicine;
        this.quantity = quantity;
        this.parentPharmacy = parent;
        initComponents();
    }

    private void initComponents() {
        this.setLayout(new BorderLayout(5, 5));
        this.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY)); // Viền dưới
        this.setMaximumSize(new Dimension(Short.MAX_VALUE, 40)); // Cố định chiều cao
        this.setPreferredSize(new Dimension(350, 40));

        // Tên và số lượng (ví dụ: "Paracetamol (x2)")
        lblTenVaSoLuong = new JLabel(String.format("%s (x%d)", medicine.getMedicineName(), quantity));
        lblTenVaSoLuong.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        this.add(lblTenVaSoLuong, BorderLayout.CENTER);

        // Thành tiền (ví dụ: 20,000 ₫)
        lblThanhTien = new JLabel(formatCurrency(getSubtotal()));
        lblThanhTien.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblThanhTien.setHorizontalAlignment(SwingConstants.RIGHT);
        this.add(lblThanhTien, BorderLayout.EAST);
        
        // Nút Xóa
        btnXoa = new JButton("X");
        btnXoa.setForeground(Color.RED);
        btnXoa.setMargin(new java.awt.Insets(2, 2, 2, 2));
        btnXoa.addActionListener((ActionEvent e) -> {
            parentPharmacy.removeFromCart(this); // Gọi hàm xóa của cha
        });
        this.add(btnXoa, BorderLayout.WEST);
    }

    // --- Các hàm public để Pharmacy truy cập ---
    
    public int getMedicineID() {
        return this.medicine.getMedicineID();
    }
    
    public Medicine getMedicine() {
        return this.medicine;
    }

    public int getQuantity() {
        return this.quantity;
    }
    
    // Cập nhật số lượng (nếu thêm món đã có)
    public void updateQuantity(int additionalQuantity) {
        this.quantity += additionalQuantity;
        lblTenVaSoLuong.setText(String.format("%s (x%d)", medicine.getMedicineName(), quantity));
        lblThanhTien.setText(formatCurrency(getSubtotal()));
    }

    // Lấy tổng tiền của món này
    public BigDecimal getSubtotal() {
        // Đảm bảo getPrice() trả về BigDecimal
        if (medicine.getPrice() == null) {
            return BigDecimal.ZERO;
        }
        return medicine.getPrice().multiply(new BigDecimal(quantity));
    }
    
    // Hàm tiện ích định dạng tiền tệ
    private String formatCurrency(BigDecimal amount) {
         try {
            Locale vn = new Locale("vi", "VN");
            NumberFormat vnFormat = NumberFormat.getCurrencyInstance(vn);
            return vnFormat.format(amount);
        } catch (Exception e) {
             return amount.toString() + " VND";
        }
    }
}