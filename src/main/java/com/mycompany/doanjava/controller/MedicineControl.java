package com.mycompany.doanjava.controller;

import com.mycompany.doanjava.Pharmacy; // << THÊM IMPORT NÀY
import com.mycompany.doanjava.model.Medicine;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.net.URL;
import java.text.NumberFormat;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner; // << THÊM IMPORT NÀY
import javax.swing.SpinnerNumberModel; // << THÊM IMPORT NÀY
import javax.swing.SwingConstants;

public class MedicineControl extends JPanel {

    private JLabel lblHinhAnh;
    private JLabel lblTenThuoc;
    private JLabel lblGiaThuoc;
    private JSpinner spinnerSoLuong; // << THÊM SPINNER
    private Medicine medicine; // Lưu lại medicine
    private Pharmacy parentPharmacy; // Tham chiếu đến form cha

    // Sửa constructor để nhận cả Pharmacy
    public MedicineControl(Medicine medicine, Pharmacy parent) {
        this.medicine = medicine;
        this.parentPharmacy = parent;
        
        initComponents(); // Khởi tạo các component bên trong
        setData(medicine);  // Gán dữ liệu (tên, giá, ảnh)
        
        // Thêm sự kiện click chuột vào panel
        this.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                // Khi click, gọi hàm addToCart của form Pharmacy
                int soLuong = (Integer) spinnerSoLuong.getValue();
                if (soLuong > 0) {
                    parentPharmacy.addToCart(medicine, soLuong);
                }
            }
        });
    }

    private void initComponents() {
        // --- Cấu hình cho Panel chính (this) ---
        this.setLayout(new BorderLayout(10, 10));
        this.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        //this.setPreferredSize(new Dimension(450, 120));
        this.setMaximumSize(new Dimension(Short.MAX_VALUE, 120)); 

        // --- 1. Ảnh (phía Tây/Bên Trái) ---
        lblHinhAnh = new JLabel();
        lblHinhAnh.setPreferredSize(new Dimension(100, 100));
        lblHinhAnh.setHorizontalAlignment(SwingConstants.CENTER);
        lblHinhAnh.setBorder(BorderFactory.createEtchedBorder());
        this.add(lblHinhAnh, BorderLayout.WEST);

        // --- 2. Panel chứa Tên và Giá (ở Giữa) ---
        JPanel infoPanel = new JPanel(new BorderLayout());
        infoPanel.setOpaque(false); 

        // --- 3. Tên thuốc (phía Bắc/Trên) ---
        lblTenThuoc = new JLabel("Tên thuốc ở đây");
        lblTenThuoc.setFont(new Font("Segoe UI", Font.BOLD, 16));
        infoPanel.add(lblTenThuoc, BorderLayout.NORTH); 

        // --- 4. Giá thuốc (phía Nam/Dưới) ---
        lblGiaThuoc = new JLabel("Giá thuốc ở đây");
        lblGiaThuoc.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblGiaThuoc.setForeground(Color.RED);
        infoPanel.add(lblGiaThuoc, BorderLayout.SOUTH);

        this.add(infoPanel, BorderLayout.CENTER);
        
        // --- 5. Spinner Số Lượng (Phía Đông/Phải) ---
        spinnerSoLuong = new JSpinner();
        // Cấu hình: giá trị ban đầu 1, min 1, max 100, bước nhảy 1
        spinnerSoLuong.setModel(new SpinnerNumberModel(1, 1, 100, 1)); 
        spinnerSoLuong.setPreferredSize(new Dimension(60, 30));
        this.add(spinnerSoLuong, BorderLayout.EAST);
    }

    public void setData(Medicine medicine) {
        // 1. Cập nhật Tên
        lblTenThuoc.setText(medicine.getMedicineName());

        // 2. Cập nhật Giá (với định dạng tiền tệ VNĐ)
        try {
            Locale vn = new Locale("vi", "VN");
            NumberFormat vnFormat = NumberFormat.getCurrencyInstance(vn);
            lblGiaThuoc.setText(vnFormat.format(medicine.getPrice()));
        } catch (Exception e) {
             lblGiaThuoc.setText("Không rõ giá");
        }

        // 3. Cập nhật Hình Ảnh
        String imagePath = "/thuoc/" + medicine.getHinhAnh(); 
        URL imageUrl = getClass().getResource(imagePath);

        if (imageUrl != null) {
            ImageIcon icon = new ImageIcon(imageUrl);
            Image img = icon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
            lblHinhAnh.setIcon(new ImageIcon(img));
            lblHinhAnh.setText("");
        } else {
            lblHinhAnh.setIcon(null);
            lblHinhAnh.setText("No Image");
            System.err.println("Không tìm thấy ảnh: " + imagePath);
        }
    }
}