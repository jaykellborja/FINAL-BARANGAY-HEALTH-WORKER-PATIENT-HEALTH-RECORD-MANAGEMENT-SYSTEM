/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
// REPRESENTS BHW WORKERS; FIELDS: WORKER ID, NAME, USERNAME, PASSWORD, APPROVED
/**
 *
 * @author Admin
 */
public class Worker {
   private int workerId; // Encapsulation
    private String name, username, password; // Encapsulation
    private boolean approved;

    // Constructor
    public Worker(int workerId, String name, String username, String password){
        this.workerId = workerId;
        this.name = name;
        this.username = username;
        this.password = password;
        this.approved = false; // New worker default pending approval
    }
    // Getters
    public int getWorkerId(){ return workerId; } // Encapsulation
    public String getName(){ return name; } 
    public String getUsername(){ return username; } 
    public String getPassword(){ return password; } 
    public boolean isApproved(){ return approved; } 

    public void setApproved(boolean approved){ this.approved = approved; } // Encapsulation

    public String getSummary(){
       return "Worker: " + name + " | Username: " + username + " | Status: " + (approved ? "Approved" : "Pending") + " | ID: " + workerId;
    }
}
