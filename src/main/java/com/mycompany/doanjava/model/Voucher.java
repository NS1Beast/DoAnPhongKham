package com.mycompany.doanjava.model;

import jakarta.persistence.*;
import java.util.Date;      

@Entity              
@Table(name = "Voucher") 
public class Voucher {

    @Id            
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Configures auto-increment
    @Column(name = "VoucherID") // Maps to the VoucherID column
    private int voucherID;

    @Column(name = "MaVoucher", unique = true, nullable = false, length = 50) // Maps to MaVoucher, enforces constraints
    private String maVoucher;

    @Column(name = "MucGiam", nullable = false) // Maps to MucGiam
    private int mucGiam; // Percentage (0-100)

    @Column(name = "LuotSuDung", nullable = false) // Maps to LuotSuDung
    private int luotSuDung; // Number of uses remaining

    @Temporal(TemporalType.DATE) // Specifies mapping for Date type (only date, no time)
    @Column(name = "NgayHetHan", nullable = false) // Maps to NgayHetHan
    private Date ngayHetHan;

    // --- Constructors (Optional but good practice) ---
    public Voucher() {
        // Default constructor required by JPA
    }

    // --- Getters and Setters ---
    public int getVoucherID() {
        return voucherID;
    }

    public void setVoucherID(int voucherID) {
        this.voucherID = voucherID;
    }

    public String getMaVoucher() {
        return maVoucher;
    }

    public void setMaVoucher(String maVoucher) {
        this.maVoucher = maVoucher;
    }

    public int getMucGiam() {
        return mucGiam;
    }

    public void setMucGiam(int mucGiam) {
        // Optional validation
        if (mucGiam >= 0 && mucGiam <= 100) {
            this.mucGiam = mucGiam;
        } else {
            // Handle invalid value, e.g., throw exception or default
            throw new IllegalArgumentException("MucGiam must be between 0 and 100.");
        }
    }

    public int getLuotSuDung() {
        return luotSuDung;
    }

    public void setLuotSuDung(int luotSuDung) {
         // Optional validation
        if (luotSuDung >= 0) {
            this.luotSuDung = luotSuDung;
        } else {
            throw new IllegalArgumentException("LuotSuDung cannot be negative.");
        }
    }

    public Date getNgayHetHan() {
        return ngayHetHan;
    }

    public void setNgayHetHan(Date ngayHetHan) {
        this.ngayHetHan = ngayHetHan;
    }
}