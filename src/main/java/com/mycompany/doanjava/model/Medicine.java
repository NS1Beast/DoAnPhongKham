package com.mycompany.doanjava.model;

import jakarta.persistence.*;
import java.util.Date;
import java.math.BigDecimal;

@Entity
@Table(name = "Medicine")
public class Medicine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MedicineID") // Ánh xạ tới cột DB
    private int medicineID; // Tên biến Java chuẩn
    @Column(name = "MedicineName", nullable = false) // Giả sử tên thuốc không được null
    private String medicineName;
    @Column(name = "Unit")
    private String unit;
    @Column(name = "Stock")
    private int stock;

    @Temporal(TemporalType.DATE)
    @Column(name = "ExpiryDate")
    private Date expiryDate;

    @Column(name = "Price", precision = 10, scale = 2)
    private BigDecimal price;

    // << THÊM MỚI: Cột hình ảnh >>
    @Column(name = "HinhAnh")
    private String hinhAnh; // Lưu đường dẫn hoặc tên file ảnh

    // ===== Getter & Setter =====

    public int getMedicineID() {
        return medicineID;
    }

    public void setMedicineID(int medicineID) {
        this.medicineID = medicineID;
    }

    public String getMedicineName() {
        return medicineName;
    }

    public void setMedicineName(String medicineName) {
        this.medicineName = medicineName;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public Date getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(Date expiryDate) {
        this.expiryDate = expiryDate;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
    public String getHinhAnh() {
        return hinhAnh;
    }
    public void setHinhAnh(String hinhAnh) {
        this.hinhAnh = hinhAnh;
    }
}