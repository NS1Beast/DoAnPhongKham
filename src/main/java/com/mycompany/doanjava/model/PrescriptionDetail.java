/*
 * Click nbfs:
 * Click nbfs:
 */
package com.mycompany.doanjava.model;

import jakarta.persistence.*;

@Entity
@Table(name = "PrescriptionDetail")
@IdClass(PrescriptionDetailId.class)
public class PrescriptionDetail {

    @Id
    private int PrescriptionID;

    @Id
    private int MedicineID;

    private int Quantity;
    private String UsageNote;

    
    public int getPrescriptionID() { return PrescriptionID; }
    public void setPrescriptionID(int prescriptionID) { PrescriptionID = prescriptionID; }

    public int getMedicineID() { return MedicineID; }
    public void setMedicineID(int medicineID) { MedicineID = medicineID; }

    public int getQuantity() { return Quantity; }
    public void setQuantity(int quantity) { Quantity = quantity; }

    public String getUsageNote() { return UsageNote; }
    public void setUsageNote(String usageNote) { UsageNote = usageNote; }
}
