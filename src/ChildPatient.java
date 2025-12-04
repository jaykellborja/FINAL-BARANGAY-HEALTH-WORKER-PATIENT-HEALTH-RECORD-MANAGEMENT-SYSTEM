/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
// CHILD PATIENT ENTITY;FIELDS; GUARDIAN, HEIGHT, WEIGHT, BMI, BP AND ETC.
/**
 *
 * @author Admin
 */
public class ChildPatient extends Patient {// Inheritance
    private int heightCm, weightKg;
    private double bmi;
    private String guardianName, immunizationStatus, healthCondition;
    private double temperature;
    // ------------------- NEW FIELDS -------------------
    private String prescribedMedicine;
    private String dosage, frequency, duration, allergies, additionalNotes, nextCheckup;

    // Getters/Setters with BMI update
    public int getHeightCm(){ return heightCm; }
    public void setHeightCm(int h){ heightCm=h; updateBmi(); }
    public int getWeightKg(){ return weightKg; }
    public void setWeightKg(int w){ weightKg=w; updateBmi(); }
    public double getBmi(){ return bmi; }

    public String getGuardianName(){ return guardianName; }
    public void setGuardianName(String s){ guardianName=s; }

    public String getImmunizationStatus(){ return immunizationStatus; }
    public void setImmunizationStatus(String s){ immunizationStatus=s; }

    public String getHealthCondition(){ return healthCondition; }
    public void setHealthCondition(String s){ healthCondition=s; }

    // ------------------- NEW FIELD GETTERS/SETTERS -------------------
    public String getPrescribedMedicine(){ return prescribedMedicine; }
    public void setPrescribedMedicine(String s){ prescribedMedicine=s; }

    public String getDosage(){ return dosage; }
    public void setDosage(String s){ dosage=s; }
    public String getFrequency(){ return frequency; }
    public void setFrequency(String s){ frequency=s; }
    public String getDuration(){ return duration; }
    public void setDuration(String s){ duration=s; }
    public String getAllergies(){ return allergies; }
    public void setAllergies(String s){ allergies=s; }
    public String getAdditionalNotes(){ return additionalNotes; }
    public void setAdditionalNotes(String s){ additionalNotes=s; }
    public String getNextCheckup(){ return nextCheckup; }
    public void setNextCheckup(String s){ nextCheckup=s; }
    
    public double getTemperature(){ return temperature; } 
    public void setTemperature(double temp){ temperature=temp; }

    private void updateBmi(){
        if(heightCm>0 && weightKg>0){
            double h = heightCm/100.0;
            bmi = Math.round((weightKg/(h*h))*100.0)/100.0;
        }
    }

    @Override
    public String getSummary(){ // Polymorphism
       return "[Child] ID:" + getId() + " | " + getName() + " | Age:" + getAge() +
       " | BMI:" + bmi +
       " | Temp:" + temperature + " | Dosage:" + dosage + " | Frequency:" + frequency +
       " | Duration:" + duration + " | Allergies:" + allergies + 
       " | Next Checkup:" + (nextCheckup != null ? nextCheckup : "N/A");

    }
}

