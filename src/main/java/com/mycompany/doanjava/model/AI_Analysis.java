/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.doanjava.model;

import jakarta.persistence.*;
import java.util.Date;
import java.math.BigDecimal;

@Entity
@Table(name = "AI_Analysis")
public class AI_Analysis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int AI_ID;

    @ManyToOne
    @JoinColumn(name = "RecordID", nullable = false)
    private MedicalRecord record;

    private String ImagePath;
    private String Result;
  @Column(name = "Confidence", precision = 10, scale = 2)
    private java.math.BigDecimal Confidence;

    @Temporal(TemporalType.TIMESTAMP)
    private Date AnalyzedAt;

    // ===== Getter & Setter =====
    public int getAI_ID() { return AI_ID; }
    public void setAI_ID(int aI_ID) { AI_ID = aI_ID; }

    public MedicalRecord getRecord() { return record; }
    public void setRecord(MedicalRecord record) { this.record = record; }

    public String getImagePath() { return ImagePath; }
    public void setImagePath(String imagePath) { ImagePath = imagePath; }

    public String getResult() { return Result; }
    public void setResult(String result) { Result = result; }

    public BigDecimal getConfidence() {
    return Confidence;
    }
    public void setConfidence(BigDecimal confidence) {
    Confidence = confidence;
    }

    public Date getAnalyzedAt() { return AnalyzedAt; }
    public void setAnalyzedAt(Date analyzedAt) { AnalyzedAt = analyzedAt; }
}
