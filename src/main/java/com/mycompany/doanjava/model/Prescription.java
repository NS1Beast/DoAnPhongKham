package com.mycompany.doanjava.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "Prescription")
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PrescriptionID") 
    private int prescriptionID; 

    
    @ManyToOne(fetch = FetchType.LAZY) 
    @JoinColumn(name = "RecordID", nullable = false)
    private MedicalRecord medicalRecord; 

    
    @ManyToOne(fetch = FetchType.LAZY) 
    @JoinColumn(name = "PatientID", nullable = false) 
    private Customer customer; 

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CreatedAt") 
    private Date createdAt; 
    public Prescription() {
    }

    

    public int getPrescriptionID() {
        return prescriptionID;
    }

    public void setPrescriptionID(int prescriptionID) {
        this.prescriptionID = prescriptionID;
    }

    public MedicalRecord getMedicalRecord() { 
        return medicalRecord;
    }

    public void setMedicalRecord(MedicalRecord medicalRecord) { 
        this.medicalRecord = medicalRecord;
    }

    
    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }
}