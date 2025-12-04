/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

// HANDLES MAIN MENU AND WORKER MENU NAVIGATION; ROUTES TO SERVICES
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author Admin
 */
public class MenuApp { // main menu
  private Scanner sc = new Scanner(System.in);
private ArrayList<Worker> workers = new ArrayList<>();
private ArrayList<Patient> patients = new ArrayList<>();
private WorkerService workerService;
private PatientService patientService;
private AdminService adminService;
private Admin admin;

public MenuApp() {
    admin = new Admin("admin","admin123"); // Hardcoded admin
    workerService = new WorkerService(workers);
    patientService = new PatientService(patients);
    adminService = new AdminService(admin, workers);
}

public void run() {
    while(true) {
        System.out.println("""
            ======================================================================
               BARANGAY HEALTH WORKER PATIENT DATA AND RECORD MANAGEMENT SYSTEM
            ======================================================================
            """);

        System.out.println("""
            ============================= MAIN MENU ==============================
            [1] Admin Login
            [2] Worker Registration
            [3] Worker Login
            [0] Exit """);

        System.out.print("Enter choice (A/R/W/E or 0-3): ");
        int choice = getMainChoice();

        switch(choice) {
            case 1: adminService.loginAndRun(); break;
            case 2: workerService.registerInteractive(); break;
            case 3:
                Worker w = workerService.loginInteractive();
                if(w != null) workerMenu(w);
                break;
            case 0: System.out.println("Exiting..."); return;
        }
    }
}

private void workerMenu(Worker w) { // worker menu
while(true) {
System.out.println("\n=========== WORKER MENU (Logged in: " + w.getName() + ") ============");
System.out.println("""
[1] Add Child Patient
[2] Add Adult Patient
[3] View All Patients
[4] Search Patient History
[5] Update Patient
[6] Delete Patient
[7] Add Patient Check-ups
[8] View Infant Patient (0 to 1)
[9] View Toddler Patient (2 to 4)
[10] View Child Patient (5 to 12)
[11] View Teenager Patient (13 to 17)
[12] View Adult Patient (18 to 59)
[13] View Senior Patient (60+)
[0] Logout
""");
System.out.print("Enter choice (C/A/V/S/U/D/H/I/T/Ch/Te/Ad/Se or 0-13): ");
int choice = getWorkerMenuChoice();

    switch(choice) {  
        case 1: patientService.addChild(w.getName()); break;  
        case 2: patientService.addAdult(w.getName()); break;  
       case 3:   patientService.viewAllPatients();break;
        case 4: patientService.searchPatientById(); break;  
        case 5: patientService.updatePatient(); break;  
        case 6: patientService.deletePatient(); break;  
        case 7: patientService.addPatientHistory(w.getName()); break;  
        case 8: patientService.viewInfants(); break;  
        case 9: patientService.viewToddlers(); break;  
        case 10: patientService.viewChildren(); break;  
        case 11: patientService.viewTeenagers(); break;  
        case 12: patientService.viewAdults(); break;  
        case 13: patientService.viewSenior(); break;  
        case 0: System.out.println("Logging out..."); return;  
        default: System.out.println("Invalid choice, please try again."); break;  
    }  
}  

}

private int getMainChoice() {
    while(true) {
        String input = sc.nextLine().trim().toLowerCase();

        // Try number first
        try {
            int num = Integer.parseInt(input);
            if(num >= 0 && num <= 3) return num;

            System.out.println("Please enter 0-3 only.");
            System.out.print("Enter choice (A/R/W/E or 0-3): ");
            continue;
        } catch(Exception e){}

        // Shortcut keys
        switch(input) {
            case "a": return 1; // Admin Login
            case "r": return 2; // Worker Registration
            case "w": return 3; // Worker Login
            case "e": return 0; // Exit

            default:
                System.out.println("Invalid input. Use shortcut keys only.");
                System.out.print("Enter choice (A/R/W/E or 0-3): ");
        }
    }
}

private int getWorkerMenuChoice() {
while(true) {
String input = sc.nextLine().trim().toLowerCase();

    // Try number  
    try {  
        int num = Integer.parseInt(input);  
        if(num >= 0 && num <= 13) return num; // ✅ updated 0–13  
        System.out.println("Please enter 0-13 only.");  
        System.out.print("Enter choice: ");  
        continue;  
    } catch(Exception e){}  

    // Shortcut keys  
    switch(input) {  
        case "c": return 1;  
        case "a": return 2;  
        case "v": return 3;  
        case "s": return 4;  
        case "u": return 5;  
        case "d": return 6;  
        case "h": return 7;  
        case "i": return 8;  // Infant  
        case "t": return 9;  // Toddler  
        case "ch": return 10; // Child  
        case "te": return 11; // Teenager  
        case "ad": return 12; // Adult  
        case "se": return 13; // Senior  
        case "l": return 0;  
        default:  
            System.out.println("Invalid input. Use shortcut keys only.");  
            System.out.print("Enter choice: ");  
    }  
}  

}
}

