/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.doanjava.model;

import java.io.Serializable;
import java.util.Objects;

public class PrescriptionDetailId implements Serializable {
    private int PrescriptionID;
    private int MedicineID;

    public PrescriptionDetailId() {}

    public PrescriptionDetailId(int prescriptionID, int medicineID) {
        this.PrescriptionID = prescriptionID;
        this.MedicineID = medicineID;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PrescriptionDetailId)) return false;
        PrescriptionDetailId that = (PrescriptionDetailId) o;
        return PrescriptionID == that.PrescriptionID && MedicineID == that.MedicineID;
    }

    @Override
    public int hashCode() {
        return Objects.hash(PrescriptionID, MedicineID);
    }
}
