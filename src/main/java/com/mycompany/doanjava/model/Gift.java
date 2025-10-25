package com.mycompany.doanjava.model;

import jakarta.persistence.*;

@Entity
@Table(name = "Gift")
public class Gift {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "GiftID") // 1. Ánh xạ rõ ràng tới cột "GiftID"
    private int giftID; // 2. Đổi tên biến theo chuẩn Java (camelCase)

    @Column(name = "TenQua") // 1. Ánh xạ rõ ràng tới cột "TenQua"
    private String tenQua; // 2. Đổi tên biến

    @Column(name = "Diem") // 1. Ánh xạ rõ ràng tới cột "Diem"
    private int diem; // 2. Đổi tên biến
    
    @Column(name ="HinhAnh")
    private String hinhAnh;

    public int getGiftID() {
        return giftID;
    }

    public void setGiftID(int giftID) {
        this.giftID = giftID;
    }

    public String getTenQua() {
        return tenQua;
    }

    public void setTenQua(String tenQua) {
        this.tenQua = tenQua;
    }

    public int getDiem() {
        return diem;
    }

    public void setDiem(int diem) {
        this.diem = diem;
    }
    public String getHinhAnh(){
        return hinhAnh;
    }
    public void setHinhAnh(String hinhAnh){
        this.hinhAnh=hinhAnh;
    }
}