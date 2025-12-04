/*]'\
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
// HANDLES ADMIN FUNCTIONALITIES: LOGIN/VIEW/APPROVE/DELETE WORKERS

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class AdminService {
     private static final Scanner sc = new Scanner(System.in);
    private ArrayList<Worker> workers;
    private Admin admin;

    public AdminService(Admin admin, ArrayList<Worker> workers) {
        this.admin = admin;
        this.workers = workers;
    }
    public void loginAndRun() {
        System.out.println("\n============================ ADMIN LOGIN =============================");

        System.out.print("Admin Username: ");
        String u = sc.nextLine().trim();

        String p = PasswordMask.getPassword("Enter Admin Password:");
        if (p == null) {
        System.out.println("Password entry cancelled.");
        return;
}

        if (!admin.login(u, p)) {
        System.out.println(" Invalid admin credentials.");
        return;
}
        System.out.println(" Admin logged in.");
        adminMenu();
    } 

    private void adminMenu() {
    while(true) {
        System.out.println("\n============================= ADMIN MENU ============================");
        System.out.println("""
        [1] View Pending Workers
        [2] View All Workers
        [3] Approve Worker
        [4] Delete Worker
        [0] Logout
        """);
        System.out.print("Enter choice (P/A/R/D/L or 0-4): ");

        int choice = getAdminMenuChoice();

        switch(choice) {
            case 1: viewWorkers(false); break;
            case 2: viewWorkers(true); break;
            case 3: approveWorker(); break;
            case 4: deleteWorker(); break;
            case 0: System.out.println("Logging out..."); return;
        }
    }
}

private int getAdminMenuChoice() {
    while(true) {
        String input = sc.nextLine().trim().toLowerCase();

        // --- If input is a number 0–4 ---
        try {
            int num = Integer.parseInt(input);
            if(num >= 0 && num <= 4) return num;

            System.out.println("Please enter 0-4 only.");
            System.out.print("Enter choice (P/A/R/D/L or 0-4): ");
            continue;

        } catch(Exception e) {
            
            // ignore, input is not a number
        }

        // --- Shortcut keys ---
        switch(input) {
            case "p": return 1;   // Pending
            case "a": return 2;   // All
            case "r": return 3;   // Approve
            case "d": return 4;   // Delete
            case "l": return 0;   // Logout

            default:
                System.out.println("Invalid input. Use shortcut keys only.");
                System.out.print("Enter choice (P/A/R/D/L or 0-4): ");
        }
    }
}


    private void viewWorkers(boolean showAll) {
        System.out.println("\n========================== " + (showAll ? "ALL WORKERS" : "PENDING WORKERS") + " =========================");
        boolean found = false;
        for(Worker w: workers) {
            if(!showAll && w.isApproved()) continue;
            System.out.println("ID: " + w.getWorkerId() + " | Name: " + w.getName() +
                               " | Username: " + w.getUsername() +
                               " | Status: " + (w.isApproved() ? "Approved" : "Pending"));
            found = true;
        }
        if(!found) System.out.println("⚠ No workers found.");
    }

    private void approveWorker() {
        viewWorkers(false);
        int id = readChoiceId("Enter Worker ID to approve: ");
        Worker target = null;
        for(Worker w: workers) if(w.getWorkerId() == id) target = w;

        if(target == null){ System.out.println(" No such worker."); return; }
        if(target.isApproved()){ System.out.println(" Worker already approved."); return; }

        System.out.print("[A]Approve, [D]Delete, [C]Cancel? [A/D/C]: ");
        String choice = sc.nextLine().trim().toUpperCase();
        switch(choice){
            case "A": target.setApproved(true); System.out.println(" "+target.getName()+" approved (Worker ID "+target.getWorkerId()+")."); break;
            case "D": workers.remove(target); System.out.println(" Worker deleted."); break;
            default: System.out.println("Cancelled.");
        }
    }

    private void deleteWorker() {
        viewWorkers(true);
        int id = readChoiceId("Enter Worker ID to delete: ");
        Worker target = null;
        for(Worker w: workers) if(w.getWorkerId() == id) target = w;

        if(target == null){ System.out.println(" Worker not found."); return; }

        System.out.print("Are you sure you want to delete worker "+target.getName()+"? [Y/N]: ");
        String confirm = sc.nextLine().trim();
        if(confirm.equalsIgnoreCase("Y")) { 
            workers.remove(target); 
            System.out.println(" Worker deleted successfully."); 
        } else System.out.println("Deletion cancelled.");
    }

    private int readChoiceId(String prompt){
        while(true){
            try{ 
                System.out.print(prompt); 
                return Integer.parseInt(sc.nextLine().trim()); 
            }
            catch(Exception e){ 
                System.out.println("Invalid input, numbers only"); 
            }
        }
    }
}