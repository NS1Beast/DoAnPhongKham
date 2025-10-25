package com.mycompany.doanjava.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "Prescription")
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PrescriptionID") // Thêm @Column cho rõ ràng
    private int prescriptionID; // Đổi tên biến theo convention

    // Giữ nguyên mối quan hệ với MedicalRecord
    @ManyToOne(fetch = FetchType.LAZY) // Thêm LAZY fetching
    @JoinColumn(name = "RecordID", nullable = false)
    private MedicalRecord medicalRecord; // Đổi tên biến theo convention

    // << THÊM MỚI: Mối quan hệ với Customer >>
    @ManyToOne(fetch = FetchType.LAZY) // Nhiều đơn thuốc cho một khách hàng
    @JoinColumn(name = "PatientID", nullable = false) // Liên kết qua cột PatientID
    private Customer customer; // Tham chiếu đến Customer

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CreatedAt") // Thêm @Column
    private Date createdAt; // Đổi tên biến theo convention
    public Prescription() {
    }

    // ===== Getter & Setter =====

    public int getPrescriptionID() {
        return prescriptionID;
    }

    public void setPrescriptionID(int prescriptionID) {
        this.prescriptionID = prescriptionID;
    }

    public MedicalRecord getMedicalRecord() { // Đổi tên getter
        return medicalRecord;
    }

    public void setMedicalRecord(MedicalRecord medicalRecord) { // Đổi tên setter
        this.medicalRecord = medicalRecord;
    }

    // << THÊM GETTER/SETTER CHO CUSTOMER >>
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