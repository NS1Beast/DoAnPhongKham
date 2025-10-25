/*
 * Click nbfs:
 * Click nbfs:
 */
package com.mycompany.doanjava.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "Appointment")
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int AppointmentID;

    @ManyToOne
    @JoinColumn(name = "PatientID", nullable = false)
    private Customer patient;

    private String DoctorName;
    private String Specialty;

    @Temporal(TemporalType.TIMESTAMP)
    private Date AppointmentDate;

    private String Status; 
    private String Note;

    @Temporal(TemporalType.TIMESTAMP)
    private Date CreatedAt;

    
    public int getAppointmentID() { return AppointmentID; }
    public void setAppointmentID(int appointmentID) { AppointmentID = appointmentID; }

    public Customer getPatient() { return patient; }
    public void setPatient(Customer patient) { this.patient = patient; }

    public String getDoctorName() { return DoctorName; }
    public void setDoctorName(String doctorName) { DoctorName = doctorName; }

    public String getSpecialty() { return Specialty; }
    public void setSpecialty(String specialty) { Specialty = specialty; }

    public Date getAppointmentDate() { return AppointmentDate; }
    public void setAppointmentDate(Date appointmentDate) { AppointmentDate = appointmentDate; }

    public String getStatus() { return Status; }
    public void setStatus(String status) { Status = status; }

    public String getNote() { return Note; }
    public void setNote(String note) { Note = note; }

    public Date getCreatedAt() { return CreatedAt; }
    public void setCreatedAt(Date createdAt) { CreatedAt = createdAt; }
}
