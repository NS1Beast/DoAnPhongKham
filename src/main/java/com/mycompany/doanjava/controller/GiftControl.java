package com.mycompany.doanjava.controller;

import com.mycompany.doanjava.DoiQua;
import com.mycompany.doanjava.model.Gift; // Import model Gift
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.net.URL;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton; // Thêm import
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Panel tùy chỉnh (Controller) để hiển thị một món quà đổi thưởng
 */
public class GiftControl extends JPanel {

    private JLabel lblHinhAnh;
    private JLabel lblTenQua;
    private JLabel lblDiem;
    private JButton btnDoiQua; // Thêm nút đổi quà

    private Gift gift; // Lưu lại quà
    private DoiQua parentForm; // Tham chiếu đến form cha (DoiQua)

    public GiftControl(Gift gift, DoiQua parent) {
        this.gift = gift;
        this.parentForm = parent;
        initComponents();
        setData(gift);
    }

    private void initComponents() {
        // --- Cấu hình Panel chính (this) ---
        this.setLayout(new BorderLayout(10, 10));
        this.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        // Đặt kích thước cố định cho ô vuông
        this.setPreferredSize(new Dimension(180, 220));
        this.setMaximumSize(new Dimension(180, 220));
        this.setBackground(Color.WHITE);

        // --- 1. Ảnh (ở Trên) ---
        lblHinhAnh = new JLabel();
        lblHinhAnh.setPreferredSize(new Dimension(160, 120)); // Kích thước ảnh
        lblHinhAnh.setHorizontalAlignment(SwingConstants.CENTER);
        lblHinhAnh.setBorder(BorderFactory.createEtchedBorder());
        this.add(lblHinhAnh, BorderLayout.NORTH);

        // --- 2. Panel chứa Tên và Điểm (ở Giữa) ---
        JPanel infoPanel = new JPanel(new BorderLayout());
        infoPanel.setOpaque(false);

        // --- Tên quà ---
        lblTenQua = new JLabel("Tên Quà");
        lblTenQua.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblTenQua.setHorizontalAlignment(SwingConstants.CENTER);
        infoPanel.add(lblTenQua, BorderLayout.NORTH);

        // --- Điểm ---
        lblDiem = new JLabel("Điểm: 0");
        lblDiem.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblDiem.setForeground(Color.RED);
        lblDiem.setHorizontalAlignment(SwingConstants.CENTER);
        infoPanel.add(lblDiem, BorderLayout.CENTER);

        this.add(infoPanel, BorderLayout.CENTER);

        // --- 3. Nút Đổi Quà (ở Dưới) ---
        btnDoiQua = new JButton("Đổi Quà");
        btnDoiQua.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnDoiQua.addActionListener(e -> {
            // Gọi hàm xử lý ở form cha (DoiQua)
            parentForm.attemptRedeem(gift);
        });
        this.add(btnDoiQua, BorderLayout.SOUTH);
    }
    public void setData(Gift gift) {
        lblTenQua.setText(gift.getTenQua());
        lblDiem.setText("Cần: " + gift.getDiem() + " điểm");

        // Cập nhật Hình Ảnh
        // Giả sử ảnh nằm trong /gift_images/
        String imagePath = "/qua/" + gift.getHinhAnh();
        URL imageUrl = getClass().getResource(imagePath);

        if (imageUrl != null) {
            ImageIcon icon = new ImageIcon(imageUrl);
            Image img = icon.getImage().getScaledInstance(160, 120, Image.SCALE_SMOOTH);
            lblHinhAnh.setIcon(new ImageIcon(img));
            lblHinhAnh.setText("");
        } else {
            lblHinhAnh.setIcon(null);
            lblHinhAnh.setText("No Image");
            System.err.println("Không tìm thấy ảnh: " + imagePath);
        }
    }

    public void updateButtonState(int userPoints) {
        // Tắt nút nếu người dùng không đủ điểm
        btnDoiQua.setEnabled(userPoints >= gift.getDiem());
    }
}