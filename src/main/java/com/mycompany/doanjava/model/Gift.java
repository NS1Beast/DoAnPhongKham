package com.mycompany.doanjava.model;

import jakarta.persistence.*;

@Entity
@Table(name = "Gift")
public class Gift {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "GiftID") 
    private int giftID; 

    @Column(name = "TenQua") 
    private String tenQua; 

    @Column(name = "Diem") 
    private int diem; 
    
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