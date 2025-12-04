/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
// HANDLES WORKER REGISTRATION AND LOGIN

import java.util.ArrayList;
import java.util.Scanner;


/**
 *
 * @author Admin
 */
public class WorkerService {
private static final Scanner sc = new Scanner(System.in);
    private ArrayList<Worker> workers;
    private int nextId = 2500; // Auto-increment worker ID

    public WorkerService(ArrayList<Worker> workers){
        this.workers = workers;
    }

    // Register new worker
    public void registerInteractive(){
        System.out.println("\n======================= WORKER REGISTRATION ==========================");
        System.out.print("Full Name: "); String name = sc.nextLine().trim();
        System.out.print("Username: "); String username = sc.nextLine().trim();
        System.out.print("Password: "); String password = sc.nextLine().trim();

        if(name.isEmpty() || username.isEmpty() || password.isEmpty()){
            System.out.println("All fields required."); return;
        }

        // Check for duplicate username
        for(Worker w : workers){
            if(w.getUsername().equals(username)){
                System.out.println("Username taken."); return;
            }
        }

        Worker newWorker = new Worker(nextId++, name, username, password);
        workers.add(newWorker);
        System.out.println("Registration submitted. Awaiting admin approval. Worker ID: " + newWorker.getWorkerId());
    }

    // Worker login
    public Worker loginInteractive() {
    System.out.println("\n============================ WORKER LOGIN ============================");
    
    System.out.print("Worker ID: ");
    int id;
    try {
        id = Integer.parseInt(sc.nextLine().trim()); // Input validation
    } catch(Exception e) { 
        System.out.println("Invalid input."); 
        return null; 
    }

    System.out.print("Username: "); 
    String username = sc.nextLine().trim();

    // Masked password input using GUI dialog
    String password = PasswordMask.getPassword("Enter Worker Password:");
    if(password == null || password.isEmpty()){
        System.out.println("Password entry cancelled.");
        return null;
    }

    Worker foundWorker = null;
    for(Worker w: workers){
        if(w.getWorkerId() == id){ 
            foundWorker = w; 
            break; 
        }
    }

    // Check credentials
    if(foundWorker == null){ 
        System.out.println("Worker ID not found."); 
        return null; 
    }
    if(!foundWorker.getUsername().equals(username) || !foundWorker.getPassword().equals(password)){ 
        System.out.println("Invalid credentials."); 
        return null; 
    }
    if(!foundWorker.isApproved()){ 
        System.out.println("Account pending admin approval."); 
        return null; 
    }

    System.out.println("Login successful. Welcome, " + foundWorker.getName() + "!");
    return foundWorker;
}

}
