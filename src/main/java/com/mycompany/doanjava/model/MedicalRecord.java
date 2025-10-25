/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.doanjava.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "MedicalRecord")
public class MedicalRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int RecordID;

    @ManyToOne
    @JoinColumn(name = "AppointmentID", nullable = false)
    private Appointment appointment;

    private String Diagnosis;
    private String Treatment;

    @Temporal(TemporalType.TIMESTAMP)
    private Date CreatedAt;

    // ===== Getter & Setter =====
    public int getRecordID() { return RecordID; }
    public void setRecordID(int recordID) { RecordID = recordID; }

    public Appointment getAppointment() { return appointment; }
    public void setAppointment(Appointment appointment) { this.appointment = appointment; }

    public String getDiagnosis() { return Diagnosis; }
    public void setDiagnosis(String diagnosis) { Diagnosis = diagnosis; }

    public String getTreatment() { return Treatment; }
    public void setTreatment(String treatment) { Treatment = treatment; }

    public Date getCreatedAt() { return CreatedAt; }
    public void setCreatedAt(Date createdAt) { CreatedAt = createdAt; }
}
