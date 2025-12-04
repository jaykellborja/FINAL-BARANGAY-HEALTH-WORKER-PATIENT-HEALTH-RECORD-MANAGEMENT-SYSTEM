/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

// CENTRAL CRUD FOR ALL PATIENTS: ADD, VIEW, SEARCH, UPDATE, DELETE

import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;

/**
 *
 * @author Admin
 */
public class PatientService {
  private Scanner sc = new Scanner(System.in);
    private ArrayList<Patient> patients;

    private int nextAdultId = 2000, nextChildId = 1000;

    public PatientService(ArrayList<Patient> patients) {
        if (patients == null) this.patients = new ArrayList<Patient>();
        else this.patients = patients;
    }

    // ------------------ ADD PATIENTS ------------------
    public void addAdult(String workerName) {
        System.out.println("\n======================== ADD NEW ADULT PATIENT =======================");
        AdultPatient a = new AdultPatientService().createInteractive(workerName, nextAdultId++);
        if (a == null) return;
        System.out.print("Save this adult patient? [Y/N]: ");
        if (sc.nextLine().trim().equalsIgnoreCase("Y")) {
            patients.add(a);
            System.out.println("Adult patient saved with ID: " + a.getId());
        } else System.out.println("Cancelled.");
    }

    public void addChild(String workerName) {
        System.out.println("\n======================== ADD NEW CHILD PATIENT ======================");
        ChildPatient c = new ChildPatientService().createInteractive(workerName, nextChildId++);
        if (c == null) return;
        System.out.print("Save this child patient? [Y/N]: ");
        if (sc.nextLine().trim().equalsIgnoreCase("Y")) {
            patients.add(c);
            System.out.println("Child patient saved with ID: " + c.getId());
        } else System.out.println("Cancelled.");
    }

    // ------------------ VIEW PATIENTS ------------------
    public void viewAllPatients() {
if (patients.isEmpty()) {
System.out.println(" No patients found.");
return;
}

/// Print headers
System.out.println("=================================================================");
System.out.println("ADULT PATIENTS:");
System.out.printf("%-4s | %-20s | %-3s | %-20s | %-12s | %-3s | %-12s | %-6s | %-6s | %-6s | %-7s | %-5s | %-20s | %-15s | %-20s | %-20s | %-6s | %-10s | %-10s | %-10s | %-10s | %-20s | %-12s\n",
"ID","Name","Sex","Address","Contact","Age","Civil Status","Height","Weight","BMI","BP","Temp",
"Maintenance Med","Health Cond","Diagnosis","Prescribed Med","Dosage","Frequency","Duration","Allergies","Notes","Next Checkup","Visit Date");
System.out.println("-----------------------------------------------------------------");

// Print patients
for (Patient p : patients) {
if (p instanceof AdultPatient) {
AdultPatient a = (AdultPatient) p;
System.out.printf("%-4d | %-20s | %-3s | %-20s | %-12s | %-3d | %-12s | %-6d | %-6d | %-6.2f | %-7s | %-5.1f | %-20s | %-15s | %-20s | %-20s | %-6s | %-10s | %-10s | %-10s | %-10s | %-20s | %-12s\n",
a.getId(), a.getName(), a.getSex(), a.getAddress(), a.getContact(), a.getAge(),
a.getCivilStatus(), a.getHeightCm(), a.getWeightKg(), a.getBmi(), a.getBloodPressure(),
a.getTemperature(), a.getMaintenanceMedicine(), a.getHealthCondition(), a.getDiagnosis(),
a.getPrescribedMedicine(), a.getDosage(), a.getFrequency(), a.getDuration(), a.getAllergies(),
a.getAdditionalNotes(), a.getNextCheckup(), a.getDateOfVisit());
}
}

// Print Child patients separately
boolean childHeaderPrinted = false;
for (Patient p : patients) {
if (p instanceof ChildPatient) {
if (!childHeaderPrinted) {
System.out.println("\nCHILD PATIENTS:");
System.out.printf("%-4s | %-20s | %-3s | %-20s | %-12s | %-3s | %-15s | %-20s | %-6s | %-6s | %-6s | %-10s | %-15s | %-12s | %-5s | %-6s | %-6s | %-6s | %-15s | %-12s | %-12s\n",
"ID","Name","Sex","Address","Contact","Age","Guardian","Prescribed Med","Dosage","Frequency","Duration",
"Allergies","Notes","Next Checkup","Temp","Height","Weight","BMI","Immunization","Health Cond","Visit Date");
childHeaderPrinted = true;
}
ChildPatient c = (ChildPatient) p;
System.out.printf("%-4d | %-20s | %-3s | %-20s | %-12s | %-3d | %-15s | %-20s | %-6s | %-6s | %-6s | %-10s | %-15s | %-12s | %-5.1f | %-6d | %-6d | %-6.2f | %-15s | %-12s | %-12s\n",
c.getId(), c.getName(), c.getSex(), c.getAddress(), c.getContact(), c.getAge(), c.getGuardianName(),
c.getPrescribedMedicine(), c.getDosage(), c.getFrequency(), c.getDuration(), c.getAllergies(),
c.getAdditionalNotes(), c.getNextCheckup(), c.getTemperature(), c.getHeightCm(), c.getWeightKg(),
c.getBmi(), c.getImmunizationStatus(), c.getHealthCondition(), c.getDateOfVisit());
}
}

System.out.println("=================================================================");


}
// ------------------ SEARCH PATIENT BY ID (SHOW FULL HISTORY) ------------------
   public void searchPatientById() { 
    System.out.print("Enter Patient ID: "); 
    int id; 
    try { 
        id = Integer.parseInt(sc.nextLine().trim()); 
    } catch (Exception e) { 
        System.out.println("Invalid ID."); 
        return; 
    } 

    Patient target = null; 
    for (Patient p : patients) { 
        if (p.getId() == id) { 
            target = p; 
            break; 
        } 
    } 

    if (target == null) { 
        System.out.println("No patient found with ID " + id); 
        return; 
    } 

    System.out.println("\n================ PATIENT INFORMATION ================");
    System.out.println("ID: " + target.getId()); 
    System.out.println("Name: " + target.getName()); 
    System.out.println("Sex: " + target.getSex()); 
    System.out.println("Address: " + target.getAddress()); 
    System.out.println("Contact: " + target.getContact()); 
    System.out.println(); 

    System.out.println("================== VISIT HISTORY =================="); 
    if (target.getHistory().isEmpty()) { 
        System.out.println("No visit history found."); 
        return; 
    } 

    for (PatientHistory v : target.getHistory()) { 
        System.out.println("\n--------------------------------------"); 
        System.out.println("Date of Visit: " + v.getDateOfVisit()); 
        System.out.println("Visited By: " + v.getWorker()); 
        System.out.println("Diagnosis: " + v.getDiagnosis()); 
        System.out.println("Health Condition: " + v.getHealthCondition()); 

        System.out.println("\n--- Vital Signs ---"); 
        System.out.println("Temperature: " + v.getTemperature()); 
        System.out.println("Blood Pressure: " + v.getBloodPressure()); 
        System.out.println("Weight: " + v.getWeight()); 
        System.out.println("Height: " + v.getHeight()); 

        System.out.println("\n--- Medications ---"); 
        System.out.println("Medicine: " + v.getPrescribedMedicine()); 
        System.out.println("Dosage: " + v.getDosage()); 
        System.out.println("Frequency: " + v.getFrequency()); 
        System.out.println("Duration: " + v.getDuration()); 

        System.out.println("Allergies: " + v.getAllergies()); 
        System.out.println("Additional Notes: " + v.getAdditionalNotes()); 
        System.out.println("Next Checkup: " + v.getNextCheckup()); 
        System.out.println("--------------------------------------"); 
    } 
}

    // ------------------ UPDATE PATIENT ------------------
    public void updatePatient() {
        try {
            System.out.print("Enter Patient ID to update: ");
            int id = Integer.parseInt(sc.nextLine().trim());

            for (Patient p : patients) {
                if (p.getId() == id) {
                    if (p instanceof AdultPatient) {
                        new AdultPatientService().updateInteractive((AdultPatient) p);
                    } else if (p instanceof ChildPatient) {
                        new ChildPatientService().updateInteractive((ChildPatient) p);
                    }
                    System.out.println("Patient updated successfully.");
                    return;
                }
            }
            System.out.println("Patient with ID " + id + " not found.");
        } catch (Exception e) {
            System.out.println("Invalid input.");
        }
    }

    // ------------------ DELETE PATIENT ------------------
    public void deletePatient() {
        try {
            System.out.print("Enter Patient ID to delete: ");
            int id = Integer.parseInt(sc.nextLine().trim());
            Patient toRemove = null;
            for (Patient p: patients) {
                if (p.getId() == id) {
                    toRemove = p;
                    break;
                }
            }
            if (toRemove != null) {
                System.out.print("Are you sure you want to delete patient " + toRemove.getName() + "? [Y/N]: ");
                if (sc.nextLine().trim().equalsIgnoreCase("Y")) {
                    patients.remove(toRemove);
                    System.out.println("Patient deleted successfully.");
                } else System.out.println("Deletion cancelled.");
            } else System.out.println("Patient with ID " + id + " not found.");
        } catch (Exception e) {
            System.out.println("Invalid input.");
        }
    }
public void addPatientHistory(String loggedInWorker) {
    try {
        int id = readInt("Enter Patient ID to add history");
        Patient patient = null;

        // Find patient by ID
        for (Patient p : patients) {
            if (p.getId() == id) {
                patient = p;
                break;
            }
        }

        if (patient == null) {
            System.out.println("Patient with ID " + id + " not found.");
            return;
        }

        System.out.println("Adding history for: " + patient.getName());

        boolean addMore = true;
        while (addMore) {

           PatientHistory visit = new PatientHistory();


            // Fill Visit fields
            
        visit.setWorker(loggedInWorker);
        visit.setDateOfVisit(readValidDate("Date of Visit"));
        visit.setDiagnosis(readString("Diagnosis"));
        visit.setHealthCondition(readString("Health Condition"));
        visit.setTemperature(readDouble("Temperature"));
        visit.setBloodPressure(readAlphaNumeric("Blood Pressure"));
        visit.setWeight(readDouble("Weight"));
        visit.setHeight(readDouble("Height"));
        visit.setPrescribedMedicine(readAlphaNumeric("Prescribed Medicine"));
        visit.setDosage(readAlphaNumeric("Dosage"));
        visit.setFrequency(readAlphaNumeric("Frequency"));
        visit.setDuration(readAlphaNumeric("Duration"));
        visit.setAllergies(readOptional("Allergies"));
        visit.setAdditionalNotes(readOptional("Additional Notes"));
        visit.setNextCheckup(readOptionalDate("Next Checkup"));

            // Add visit to patient's history
            patient.addHistory(visit);

            addMore = readYesNo("Add another history record? [Y/N]:");
        }

        System.out.println("History records added successfully for patient: " + patient.getName());

    } catch (Exception e) {
        System.out.println("Invalid input. Operation cancelled.");
    }
}
// ------------------ VIEW PATIENTS BY AGE GROUP ------------------
public void viewInfants() { viewByAgeRange(0, 1, "Infants (0 to 1)"); }
public void viewToddlers() { viewByAgeRange(2, 4, "Toddlers (2 to 4)"); }
public void viewChildren() { viewByAgeRange(5, 12, "Children (5 to 12)"); }
public void viewTeenagers() { viewByAgeRange(13, 17, "Teenagers (13 to 17)"); }
public void viewAdults() { viewByAgeRange(18, 59, "Adults (18 to 59)"); }
public void viewSenior() { viewByAgeRange(60, 150, "Seniors (60+)"); }

private void viewByAgeRange(int minAge, int maxAge, String title) {
ArrayList<Patient> filtered = new ArrayList<>();
for (Patient p : patients) {
int age = (p instanceof AdultPatient) ? ((AdultPatient)p).getAge() :
(p instanceof ChildPatient) ? ((ChildPatient)p).getAge() : -1;
if (age >= minAge && age <= maxAge) filtered.add(p);
}


if (filtered.isEmpty()) {
    System.out.println("⚠ No " + title + " found.");
    return;
}

System.out.println("\n================ " + title + " =================");
System.out.printf("%-6s %-20s %-4s %-6s %-6s %-6s %-5s %-5s %-10s %-15s %-20s\n",
        "ID", "Name", "Age", "Sex", "Wt", "Ht", "BMI", "Temp", "BP", "Worker", "Medicine", "Next Checkup");
System.out.println("=========================================================================================================================");

for (Patient p : filtered) {
    int age = (p instanceof AdultPatient) ? ((AdultPatient)p).getAge() : ((ChildPatient)p).getAge();
    double weight = (p instanceof AdultPatient) ? ((AdultPatient)p).getWeightKg() : ((ChildPatient)p).getWeightKg();
    double height = (p instanceof AdultPatient) ? ((AdultPatient)p).getHeightCm() : ((ChildPatient)p).getHeightCm();
    double bmi = (p instanceof AdultPatient) ? ((AdultPatient)p).getBmi() : ((ChildPatient)p).getBmi();
    double temp = (p instanceof AdultPatient) ? ((AdultPatient)p).getTemperature() : ((ChildPatient)p).getTemperature();
    String bp = (p instanceof AdultPatient) ? ((AdultPatient)p).getBloodPressure() : "N/A";
    String worker = p.getHistory().isEmpty() ? "N/A" : p.getHistory().get(p.getHistory().size()-1).getWorker();
    String med = (p instanceof AdultPatient) ? ((AdultPatient)p).getPrescribedMedicine() : ((ChildPatient)p).getPrescribedMedicine();
    String nextCheckup = (p instanceof AdultPatient) ? ((AdultPatient)p).getNextCheckup() : ((ChildPatient)p).getNextCheckup();

    System.out.printf("%-6d %-20s %-4d %-6s %-6.1f %-6.1f %-5.1f %-5.1f %-10s %-15s %-20s\n",
            p.getId(), p.getName(), age, p.getSex(), weight, height, bmi, temp, bp, worker, med, nextCheckup);
}
System.out.println("========================================================================================================================");

}
    private String readValidDate(String prompt) {
        while (true) {
            System.out.print(prompt + " (YYYY-MM-DD): ");
            String input = sc.nextLine().trim();
            if (input.matches("\\d{4}-\\d{2}-\\d{2}")) {
                String[] parts = input.split("-");
                int y = Integer.parseInt(parts[0]), m = Integer.parseInt(parts[1]), d = Integer.parseInt(parts[2]);
                try {
                    LocalDate.of(y, m, d);
                    return input;
                } catch(Exception e) {
                    System.out.println("Invalid date. Please enter a real calendar date.");
                }
            } else {
                System.out.println("Date must be in YYYY-MM-DD format.");
            }
        }
    }
    private boolean readYesNo(String prompt) {
        while (true) {
            System.out.print(prompt + " ");
            String input = sc.nextLine().trim();
            if (input.equalsIgnoreCase("Y")) return true;
            else if (input.equalsIgnoreCase("N")) return false;
            else System.out.println("Please enter Y or N.");
        }
    }
    private String readLetters(String field) {
        while(true){
            System.out.print(field + ": ");
            String s = sc.nextLine().trim();
            if(s.matches("[a-zA-Z ]+")) return s;
            System.out.println("Letters only!");
        }
    }
    private String readString(String field){
        System.out.print(field + ": ");
        return sc.nextLine().trim();
    }
    private String readDigits(String field){
        while(true){
            System.out.print(field + ": ");
            String s = sc.nextLine().trim();
            if(s.matches("\\d+")) return s;
            System.out.println("Numbers only!");
        }
    }
    private int readInt(String field){
        while(true){
            try{
                System.out.print(field + ": ");
                return Integer.parseInt(sc.nextLine().trim());
            } catch(Exception e){
                System.out.println("Numbers only!");
            }
        }
    }
    private double readDouble(String field){
        while(true){
            try{
                System.out.print(field + ": ");
                return Double.parseDouble(sc.nextLine().trim());
            } catch(Exception e){
                System.out.println("Numbers only!");
            }
        }
    }
    private String readAlphaNumeric(String field){
        while(true){
            System.out.print(field + ": ");
            String s = sc.nextLine().trim();
            if(s.matches("[a-zA-Z0-9 ]+")) return s;
            System.out.println("Letters and numbers only!");
        }
    }
    private String readOptional(String field){
        System.out.print(field + " (optional): ");
        return sc.nextLine().trim();
    }
    private String readOptionalDate(String prompt){
    System.out.print(prompt + " (optional, YYYY-MM-DD or type 'none'): ");
    String input = sc.nextLine().trim();

    // Treat empty or "none" as no input
    if(input.isEmpty() || input.equalsIgnoreCase("none")) return "";

    // Validate date format
    if(input.matches("\\d{4}-\\d{2}-\\d{2}")){
        String[] parts = input.split("-");
        int y = Integer.parseInt(parts[0]);
        int m = Integer.parseInt(parts[1]);
        int d = Integer.parseInt(parts[2]);
        try {
            LocalDate.of(y, m, d);
            return input;
        } catch(Exception e){
            // Invalid date, but since optional, just return empty silently
            return "";
        }
    }
    return "";
}
    private String readUpdate(String field, Object old){
        System.out.print(field + " [" + old + "]: ");
        return sc.nextLine().trim();
    }

    private int readUpdateInt(String field, int old){
        String input = readUpdate(field, old);
        if(input.isEmpty()) return old;
        try{ return Integer.parseInt(input); }
        catch(Exception e){ System.out.println("Numbers only! Using old value."); return old; }
    }

    private String readUpdateDouble(String field, double old){
        String input = readUpdate(field, old);
        if(input.isEmpty()) return "";
        try{ Double.parseDouble(input); return input; }
        catch(Exception e){ System.out.println("Numbers only!"); return ""; }
    }

    private String readUpdateOptionalLetters(String field, String old){
        while(true){
            String s = readUpdate(field, old);
            if(s.isEmpty()) return "";
            if(s.matches("[a-zA-Z ]+")) return s;
            System.out.println("Letters only!");
        }
    }

    private String readUpdateDigits(String field, String old){
        while(true){
            String s = readUpdate(field, old);
            if(s.isEmpty()) return "";
            if(s.matches("\\d+")) return s;
            System.out.println("Numbers only!");
        }
    }

    private String readUpdateAlphaNumeric(String field, String old){
        while(true){
            String s = readUpdate(field, old);
            if(s.isEmpty()) return "";
            if(s.matches("[a-zA-Z0-9 ]+")) return s;
            System.out.println("Letters and numbers only!");
        }
    }

    private String readUpdateOptional(String field, String old){
        System.out.print(field + " [" + old + "]: ");
        return sc.nextLine().trim();
    }

    private String readUpdateDate(String field, String old){
        while(true){
            String s = readUpdate(field, old);
            if(s.isEmpty()) return "";
            if(s.matches("\\d{4}-\\d{2}-\\d{2}")){
                String[] parts = s.split("-");
                int y=Integer.parseInt(parts[0]), m=Integer.parseInt(parts[1]), d=Integer.parseInt(parts[2]);
                try{ LocalDate.of(y,m,d); return s; }
                catch(Exception e){ System.out.println("Invalid date."); continue; }
            }
            System.out.println("Date must be in YYYY-MM-DD format.");
        }
    }

    private String readUpdateOptionalDate(String field, String old){
        while(true){
            System.out.print(field + " [" + (old.isEmpty() ? "N/A" : old) + "]: ");
            String input = sc.nextLine().trim();
            if(input.isEmpty() || input.equalsIgnoreCase("none")) return ""; // accept empty or "none"
            if(input.matches("\\d{4}-\\d{2}-\\d{2}")){
                String[] parts = input.split("-");
                int y=Integer.parseInt(parts[0]), m=Integer.parseInt(parts[1]), d=Integer.parseInt(parts[2]);
                try{ LocalDate.of(y,m,d); return input; }
                catch(Exception e){ System.out.println("Invalid date. Skipping."); return ""; }
            } else { System.out.println("Invalid format. Skipping."); }
        }
    }
}

