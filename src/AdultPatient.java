/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
// ADULT PATIENT ENTITY;FIELDS; HEIGHT, WEIGHT, BMI, BP AND ETC.
/**
 *
 * @author Admin
 */
public class AdultPatient extends Patient { // Inheritance: AdultPatient inherits from Patient
 private int heightCm, weightKg;
private double bmi, temperature;
private String bloodPressure, maintenanceMedicine, healthCondition, diagnosis, prescribedMedicine, civilStatus;

// NEW FIELDS
private String dosage, frequency, duration, allergies, additionalNotes, nextCheckup;

// ------------------- GETTERS & SETTERS -------------------
public int getHeightCm() { return heightCm; }
public void setHeightCm(int h) { heightCm = h; updateBmi(); }

public int getWeightKg() { return weightKg; }
public void setWeightKg(int w) { weightKg = w; updateBmi(); }

public double getBmi() { return bmi; }

public String getBloodPressure() { return bloodPressure; }
public void setBloodPressure(String bp) { bloodPressure = bp; }

public double getTemperature() { return temperature; }
public void setTemperature(double temp) { temperature = temp; }

public String getMaintenanceMedicine() { return maintenanceMedicine; }
public void setMaintenanceMedicine(String s) { maintenanceMedicine = s; }

public String getHealthCondition() { return healthCondition; }
public void setHealthCondition(String s) { healthCondition = s; }

public String getDiagnosis() { return diagnosis; }
public void setDiagnosis(String s) { diagnosis = s; }

public String getPrescribedMedicine() { return prescribedMedicine; }
public void setPrescribedMedicine(String s) { prescribedMedicine = s; }

public String getCivilStatus() { return civilStatus; }
public void setCivilStatus(String s) { civilStatus = s; }

public String getDosage() { return dosage; }
public void setDosage(String s) { dosage = s; }

public String getFrequency() { return frequency; }
public void setFrequency(String s) { frequency = s; }

public String getDuration() { return duration; }
public void setDuration(String s) { duration = s; }

public String getAllergies() { return allergies; }
public void setAllergies(String s) { allergies = s; }

public String getAdditionalNotes() { return additionalNotes; }
public void setAdditionalNotes(String s) { additionalNotes = s; }

public String getNextCheckup() { return nextCheckup; }
public void setNextCheckup(String s) { nextCheckup = s; }

// ------------------- BMI CALCULATION -------------------
private void updateBmi() {
    if(heightCm > 0 && weightKg > 0) {
        double h = heightCm / 100.0;
        bmi = Math.round((weightKg / (h*h)) * 100.0) / 100.0;
    }
}

@Override
public String getSummary() {
    return "[Adult] ID:" + getId() + " | " + getName() + " | Age:" + getAge() +
           " | Civil Status:" + civilStatus + " | BMI:" + bmi + " | BP:" + bloodPressure +
           " | Temp:" + temperature + " | Dosage:" + dosage + " | Frequency:" + frequency +
           " | Duration:" + duration + " | Allergies:" + allergies + 
           " | Next Checkup:" + (nextCheckup != null ? nextCheckup : "N/A");
}


}
