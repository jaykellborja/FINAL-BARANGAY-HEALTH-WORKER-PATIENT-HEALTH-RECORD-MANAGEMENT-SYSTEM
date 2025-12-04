/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.Scanner;
import java.time.LocalDate;
/**
 *
 * @author Admin
 */
public class AdultPatientService {
    private static final Scanner sc = new Scanner(System.in);

    // CREATE NEW ADULT PATIENT
    public AdultPatient createInteractive(String workerName, int nextId){
        AdultPatient a = new AdultPatient();
        a.setId(nextId);
        a.setWorker(workerName);
        try{
            a.setName(readLetters("Full Name")); 
            a.setBirthYear(readInt("Birth Year (YYYY)")); 
            a.setBirthMonth(readInt("Birth Month (1-12)")); 
            a.setBirthDay(readInt("Birth Day (1-31)")); 
            a.setSex(readLetters("Sex")); 
            a.setAddress(readString("Address")); 
            a.setContact(readDigits("Contact Number")); 
            a.setCivilStatus(readLetters("Civil Status")); 
            a.setHeightCm(readInt("Height (cm)")); 
            a.setWeightKg(readInt("Weight (kg)")); 
            a.setBloodPressure(readString("Blood Pressure")); 
            a.setTemperature(readDouble("Temperature")); 
            a.setMaintenanceMedicine(readString("Maintenance Medicine")); 
            a.setHealthCondition(readString("Health Condition")); 
            a.setDiagnosis(readString("Diagnosis")); 
            a.setPrescribedMedicine(readString("Prescribed Medicine")); 
             a.setDosage(readAlphaNumeric("Dosage")); 
             a.setFrequency(readAlphaNumeric("Frequency")); 
             a.setDuration(readAlphaNumeric("Duration")); 
             a.setAllergies(readOptional("Allergies")); 
             a.setAdditionalNotes(readOptional("Additional Notes")); 
             a.setNextCheckup(readOptionalDate("Next Checkup (optional)")); 
             a.setDateOfVisit(readValidDate("Date of Visit")); 
             
             System.out.println("Age: " + a.getAge()); System.out.println("Calculated BMI: " + a.getBmi());
        } catch(Exception e){
            System.out.println("Invalid input detected. Please enter the correct information.");
            return null;
        }
        return a;
    }

    // UPDATE EXISTING ADULT PATIENT
    public void updateInteractive(AdultPatient a){
    try {
        String input;

        input = readUpdate("Full Name", a.getName()); if(!input.isEmpty()) a.setName(input);
        a.setBirthYear(readUpdateInt("Birth Year", a.getBirthYear()));
        a.setBirthMonth(readUpdateInt("Birth Month", a.getBirthMonth()));
        a.setBirthDay(readUpdateInt("Birth Day", a.getBirthDay()));
        input = readUpdateOptionalLetters("Sex", a.getSex()); if(!input.isEmpty()) a.setSex(input);
        input = readUpdate("Address", a.getAddress()); if(!input.isEmpty()) a.setAddress(input);
        input = readUpdateDigits("Contact Number", a.getContact()); if(!input.isEmpty()) a.setContact(input);
        input = readUpdateOptionalLetters("Civil Status", a.getCivilStatus()); if(!input.isEmpty()) a.setCivilStatus(input);
        input = readUpdate("Height (cm)", a.getHeightCm()); if(!input.isEmpty()) a.setHeightCm(Integer.parseInt(input));
        input = readUpdate("Weight (kg)", a.getWeightKg()); if(!input.isEmpty()) a.setWeightKg(Integer.parseInt(input));
        input = readUpdate("Blood Pressure", a.getBloodPressure()); if(!input.isEmpty()) a.setBloodPressure(input);
        input = readUpdateDouble("Temperature", a.getTemperature()); if(!input.isEmpty()) a.setTemperature(Double.parseDouble(input));
        input = readUpdate("Maintenance Medicine", a.getMaintenanceMedicine()); if(!input.isEmpty()) a.setMaintenanceMedicine(input);
        input = readUpdate("Health Condition", a.getHealthCondition()); if(!input.isEmpty()) a.setHealthCondition(input);
        input = readUpdate("Diagnosis", a.getDiagnosis()); if(!input.isEmpty()) a.setDiagnosis(input);
        input = readUpdate("Prescribed Medicine", a.getPrescribedMedicine()); if(!input.isEmpty()) a.setPrescribedMedicine(input);
        input = readUpdateAlphaNumeric("Dosage", a.getDosage()); if(!input.isEmpty()) a.setDosage(input);
        input = readUpdateAlphaNumeric("Frequency", a.getFrequency()); if(!input.isEmpty()) a.setFrequency(input);
        input = readUpdateAlphaNumeric("Duration", a.getDuration()); if(!input.isEmpty()) a.setDuration(input);
        input = readUpdateOptional("Allergies", a.getAllergies()); if(!input.isEmpty()) a.setAllergies(input);
        input = readUpdateOptional("Additional Notes", a.getAdditionalNotes()); if(!input.isEmpty()) a.setAdditionalNotes(input);
        input = readUpdateOptionalDate("Next Checkup", a.getNextCheckup()); if(!input.isEmpty()) a.setNextCheckup(input);

        input = readUpdateDate("Date of Visit", a.getDateOfVisit()); if(!input.isEmpty()) a.setDateOfVisit(input);

        System.out.println("Updated Age: " + a.getAge());
        System.out.println("BMI: " + a.getBmi());
    } catch(Exception e) {
        System.out.println("Error updating adult patient.");
    }
}

// ------------------- HELPERS -------------------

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

// ------------------- ALPHANUMERIC -------------------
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

private String readValidDate(String prompt){
    while(true){
        System.out.print(prompt + " (YYYY-MM-DD): ");
        String input = sc.nextLine().trim();
        if(input.matches("\\d{4}-\\d{2}-\\d{2}")){
            String[] parts = input.split("-");
            int y=Integer.parseInt(parts[0]), m=Integer.parseInt(parts[1]), d=Integer.parseInt(parts[2]);
            try{ LocalDate.of(y,m,d); return input; }
            catch(Exception e){ System.out.println("Invalid date. Please enter a real calendar date."); }
        } else {
            System.out.println("Date must be in YYYY-MM-DD format.");
        }
    }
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

    // If format is wrong, just treat as optional and return empty
    return "";
}

// ------------------- UPDATE HELPERS -------------------
private String readUpdate(String field, Object old){
    System.out.println(field + " [" + old + "]: "); return sc.nextLine().trim();
}

private int readUpdateInt(String field, int old){
    String input = readUpdate(field, old); if(input.isEmpty()) return old;
    try{ return Integer.parseInt(input); } catch(Exception e){ System.out.println("Numbers only! Using old value."); return old; }
}

private String readUpdateDouble(String field, double old){
    String input = readUpdate(field, old); if(input.isEmpty()) return "";
    try{ Double.parseDouble(input); return input; } catch(Exception e){ System.out.println("Numbers only!"); return ""; }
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
    System.out.println(field + " [" + old + "]: "); return sc.nextLine().trim();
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

