package com.mycompany.doanjava.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "Customer")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PatientID") 
    private int PatientID;
    @ManyToOne(fetch = FetchType.LAZY) //Tot cho hieu nang
    @JoinColumn(name = "UserID", nullable = false)
    private User user;

    @Temporal(TemporalType.DATE)
    @Column(name = "DateOfBirth") 
    private Date DateOfBirth;

    @Column(name = "Gender") 
    private String Gender;

    @Column(name = "Address") 
    private String Address;

    @Column(name = "Phone") 
    private String Phone;

    @Column(name = "Avatar") 
    private String Avatar;

    // ===== Getter & Setter =====
    public int getPatientID() { return PatientID; }
    public void setPatientID(int patientID) { this.PatientID = patientID; } 

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Date getDateOfBirth() { return DateOfBirth; }
    public void setDateOfBirth(Date dateOfBirth) { this.DateOfBirth = dateOfBirth; } 

    public String getGender() { return Gender; }
    public void setGender(String gender) { this.Gender = gender; } 

    public String getAddress() { return Address; }
    public void setAddress(String address) { this.Address = address; } 

    public String getPhone() { return Phone; }
    public void setPhone(String phone) { this.Phone = phone; } 

    public String getAvatar(){ return Avatar; }
    public void setAvatar(String avatar) { this.Avatar = avatar; } 
}