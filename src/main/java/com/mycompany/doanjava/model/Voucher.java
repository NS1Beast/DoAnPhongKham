package com.mycompany.doanjava.model;

import jakarta.persistence.*;
import java.util.Date;      

@Entity              
@Table(name = "Voucher") 
public class Voucher {

    @Id            
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    @Column(name = "VoucherID") 
    private int voucherID;

    @Column(name = "MaVoucher", unique = true, nullable = false, length = 50) 
    private String maVoucher;

    @Column(name = "MucGiam", nullable = false) 
    private int mucGiam; 

    @Column(name = "LuotSuDung", nullable = false) 
    private int luotSuDung; 

    @Temporal(TemporalType.DATE) 
    @Column(name = "NgayHetHan", nullable = false) 
    private Date ngayHetHan;

    
    public Voucher() {
        
    }

    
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
        
        if (mucGiam >= 0 && mucGiam <= 100) {
            this.mucGiam = mucGiam;
        } else {
            
            throw new IllegalArgumentException("MucGiam must be between 0 and 100.");
        }
    }

    public int getLuotSuDung() {
        return luotSuDung;
    }

    public void setLuotSuDung(int luotSuDung) {
         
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