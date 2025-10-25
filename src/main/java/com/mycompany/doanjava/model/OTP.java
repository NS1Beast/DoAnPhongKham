package com.mycompany.doanjava.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "OTP")
public class OTP {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "OTP_ID")
    private int otpId;

    @Column(name = "Email", nullable = false)
    private String email;

    @Column(name = "OTP_Code", nullable = false)
    private String otpCode;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ExpiredAt")
    private Date expiredAt;

    @Column(name = "IsUsed")
    private boolean used;

    // ===== Getter & Setter =====
    public int getOtpId() {
        return otpId;
    }

    public void setOtpId(int otpId) {
        this.otpId = otpId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getOtpCode() {
        return otpCode;
    }

    public void setOtpCode(String otpCode) {
        this.otpCode = otpCode;
    }

    public Date getExpiredAt() {
        return expiredAt;
    }

    public void setExpiredAt(Date expiredAt) {
        this.expiredAt = expiredAt;
    }

    public boolean isUsed() {
        return used;
    }

    public void setUsed(boolean used) {
        this.used = used;
    }
}
