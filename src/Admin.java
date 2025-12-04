/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//REPRESENTS ADMIN USER; FIELDS: USERNAME, PASSWORD
/**
 *
 * @author Admin
 */
public class Admin {
    private String username; // Encapsulation: private, accessed via getter or login
    private String password; // Encapsulation

    public Admin(String username, String password){
        this.username = username;
        this.password = password;
    }

    public String getUsername(){ return username; } // Getter: Encapsulation
    public String getPassword(){ return password; } // Getter: Encapsulation

    // Check login credentials
    public boolean login(String user, String pass){
        return username.equals(user) && password.equals(pass); 
        // Compares input with stored username/password
    }
}
