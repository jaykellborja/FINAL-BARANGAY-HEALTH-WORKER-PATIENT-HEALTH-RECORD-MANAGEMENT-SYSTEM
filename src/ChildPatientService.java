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
public class ChildPatientService {
    private static final Scanner sc = new Scanner(System.in);

    // CREATE NEW CHILD PATIENT
    public ChildPatient createInteractive(String workerName, int nextId){
        ChildPatient c = new ChildPatient();
        c.setId(nextId); 
        c.setWorker(workerName);
        try{
             c.setName(readLetters("Full Name"));
        c.setBirthYear(readInt("Birth Year (YYYY)"));
        c.setBirthMonth(readInt("Birth Month (1-12)"));
        c.setBirthDay(readInt("Birth Day (1-31)"));
        c.setSex(readLetters("Sex"));
        c.setAddress(readString("Address"));
        c.setContact(readDigits("Contact Number"));
        c.setGuardianName(readLetters("Guardian Name"));
        c.setHeightCm(readInt("Height (cm)"));
        c.setWeightKg(readInt("Weight (kg)"));
        c.setTemperature(readDouble("Temperature"));
        c.setImmunizationStatus(readString("Immunization Status"));
        c.setHealthCondition(readString("Health Condition"));
        c.setPrescribedMedicine(readString("Prescribed Medicine")); 
        c.setDosage(readAlphaNumeric("Dosage"));
        c.setFrequency(readAlphaNumeric("Frequency"));
        c.setDuration(readAlphaNumeric("Duration"));
        c.setAllergies(readOptional("Allergies"));
        c.setAdditionalNotes(readOptional("Additional Notes"));
        c.setNextCheckup(readOptionalDate("Next Checkup (optional)"));

        c.setDateOfVisit(readValidDate("Date of Visit"));

        System.out.println("Age: " + c.getAge());
        System.out.println("Calculated BMI: " + c.getBmi());
    } catch(Exception e) {
        System.out.println("Invalid input detected. Please enter correct information.");
        return null;
    }
    return c;
}

// ------------------- UPDATE EXISTING CHILD PATIENT -------------------
public void updateInteractive(ChildPatient c){
    try {
        String input;
        input = readUpdate("Full Name", c.getName()); if(!input.isEmpty()) c.setName(input);
        c.setBirthYear(readUpdateInt("Birth Year", c.getBirthYear()));
        c.setBirthMonth(readUpdateInt("Birth Month", c.getBirthMonth()));
        c.setBirthDay(readUpdateInt("Birth Day", c.getBirthDay()));
        input = readUpdateOptionalLetters("Sex", c.getSex()); if(!input.isEmpty()) c.setSex(input);
        input = readUpdate("Address", c.getAddress()); if(!input.isEmpty()) c.setAddress(input);
        input = readUpdateDigits("Contact Number", c.getContact()); if(!input.isEmpty()) c.setContact(input);
        input = readUpdate("Guardian Name", c.getGuardianName()); if(!input.isEmpty()) c.setGuardianName(input);
        input = readUpdate("Height (cm)", c.getHeightCm()); if(!input.isEmpty()) c.setHeightCm(Integer.parseInt(input));
        input = readUpdateDouble("Temperature", c.getTemperature()); if(!input.isEmpty()) c.setTemperature(Double.parseDouble(input));
        input = readUpdate("Weight (kg)", c.getWeightKg()); if(!input.isEmpty()) c.setWeightKg(Integer.parseInt(input));
        input = readUpdate("Immunization Status", c.getImmunizationStatus()); if(!input.isEmpty()) c.setImmunizationStatus(input);
        input = readUpdate("Health Condition", c.getHealthCondition()); if(!input.isEmpty()) c.setHealthCondition(input);
        input = readUpdate("Prescribed Medicine", c.getPrescribedMedicine()); if(!input.isEmpty()) c.setPrescribedMedicine(input);
        input = readUpdateAlphaNumeric("Dosage", c.getDosage()); if(!input.isEmpty()) c.setDosage(input);
        input = readUpdateAlphaNumeric("Frequency", c.getFrequency()); if(!input.isEmpty()) c.setFrequency(input);
        input = readUpdateAlphaNumeric("Duration", c.getDuration()); if(!input.isEmpty()) c.setDuration(input);
        input = readUpdateOptional("Allergies", c.getAllergies()); if(!input.isEmpty()) c.setAllergies(input);
        input = readUpdateOptional("Additional Notes", c.getAdditionalNotes()); if(!input.isEmpty()) c.setAdditionalNotes(input);
        input = readUpdateOptionalDate("Next Checkup", c.getNextCheckup()); if(!input.isEmpty()) c.setNextCheckup(input);

        input = readUpdateDate("Date of Visit", c.getDateOfVisit()); if(!input.isEmpty()) c.setDateOfVisit(input);

        System.out.println("Updated Age: " + c.getAge());
        System.out.println("BMI: " + c.getBmi());
    } catch(Exception e) {
        System.out.println("Error updating child patient.");
    }
}
private String readUpdateDouble(String field, double old){
    String input = readUpdate(field, old); if(input.isEmpty()) return "";
    try{ Double.parseDouble(input); return input; } 
    catch(Exception e){ 
        System.out.println("Numbers only!"); return ""; }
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
        } catch(Exception e){ System.out.println("Numbers only!"); }
    }
}

private double readDouble(String field){
    while(true){
        try{
            System.out.print(field + ": ");
            return Double.parseDouble(sc.nextLine().trim());
        } catch(Exception e){ System.out.println("Numbers only!"); }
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

private String readValidDate(String prompt){
    while(true){
        System.out.print(prompt + " (YYYY-MM-DD): ");
        String input = sc.nextLine().trim();
        if(input.matches("\\d{4}-\\d{2}-\\d{2}")){
            String[] parts = input.split("-");
            int y=Integer.parseInt(parts[0]), m=Integer.parseInt(parts[1]), d=Integer.parseInt(parts[2]);
            try{ LocalDate.of(y,m,d); return input; }
            catch(Exception e){ System.out.println("Invalid date. Please enter a real calendar date."); }
        } else { System.out.println("Date must be in YYYY-MM-DD format."); }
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
private String readUpdate(String field, Object old){ System.out.println(field + " [" + old + "]: "); return sc.nextLine().trim(); }
private int readUpdateInt(String field, int old){ String input = readUpdate(field, old); if(input.isEmpty()) return old; try{ return Integer.parseInt(input); } catch(Exception e){ System.out.println("Numbers only! Using old value."); return old; } }
private String readUpdateAlphaNumeric(String field, String old){ while(true){ String s=readUpdate(field, old); if(s.isEmpty()) return ""; if(s.matches("[a-zA-Z0-9 ]+")) return s; System.out.println("Letters and numbers only!"); } }
private String readUpdateOptional(String field, String old){ System.out.println(field + " [" + old + "]: "); return sc.nextLine().trim(); }
private String readUpdateOptionalLetters(String field, String old){ while(true){ String s=readUpdate(field, old); if(s.isEmpty()) return ""; if(s.matches("[a-zA-Z ]+")) return s; System.out.println("Letters only!"); } }
private String readUpdateDate(String field, String old){ while(true){ String s=readUpdate(field, old); if(s.isEmpty()) return ""; if(s.matches("\\d{4}-\\d{2}-\\d{2}")){ String[] p=s.split("-"); try{ LocalDate.of(Integer.parseInt(p[0]),Integer.parseInt(p[1]),Integer.parseInt(p[2])); return s; } catch(Exception e){ System.out.println("Invalid date."); continue; } } System.out.println("Date must be in YYYY-MM-DD format."); } }
private String readUpdateOptionalDate(String field, String old){ System.out.print(field + " [" + (old.isEmpty() ? "N/A" : old) + "]: "); String input=sc.nextLine().trim(); if(input.isEmpty()) return ""; if(input.matches("\\d{4}-\\d{2}-\\d{2}")){ String[] p=input.split("-"); try{ LocalDate.of(Integer.parseInt(p[0]),Integer.parseInt(p[1]),Integer.parseInt(p[2])); return input; } catch(Exception e){ System.out.println("Invalid date. Skipping."); return ""; } } else { System.out.println("Invalid format. Skipping."); return ""; } }
private String readUpdateDigits(String field, String oldValue){
while(true){
System.out.print(field + " [" + oldValue + "]: ");
String input = sc.nextLine().trim();
if(input.isEmpty()) return ""; // keep old value
if(input.matches("\\d+")) return input; // only digits allowed
System.out.println("Numbers only! Please enter digits only.");
}
}

}