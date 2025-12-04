/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.ArrayList;
// BASE CLASS FOR ALL PATIENTS(CHILD AND ADULT)
/**
 *
 * @author Admin
 */
public abstract class Patient { // Abstraction: cannot instantiate directly
   private int id;
    private String name, sex, address, contact, dateOfVisit, worker;
    private int birthYear, birthMonth, birthDay;

    private ArrayList<PatientHistory> history = new ArrayList<>();

    // ------------------ History Methods ------------------
    public ArrayList<PatientHistory> getHistory() {
        return history;
    }

    public void addHistory(PatientHistory visit) {
        history.add(visit);
    }

    // ------------------ Getters and Setters ------------------
    public int getId() { return id; } 
    public void setId(int id) { this.id = id; }

    public String getName() { return name; } 
    public void setName(String name) { this.name = name; }

    public String getSex() { return sex; } 
    public void setSex(String sex) { this.sex = sex; }

    public String getAddress() { return address; } 
    public void setAddress(String address) { this.address = address; }

    public String getContact() { return contact; } 
    public void setContact(String contact) { this.contact = contact; }

    public String getDateOfVisit() { return dateOfVisit; } 
    public void setDateOfVisit(String dateOfVisit) { this.dateOfVisit = dateOfVisit; }

    public String getWorker() { return worker; } 
    public void setWorker(String worker) { this.worker = worker; }

    public int getBirthYear() { return birthYear; }
    public void setBirthYear(int birthYear) { this.birthYear = birthYear; }

    public int getBirthMonth() { return birthMonth; }
    public void setBirthMonth(int birthMonth) { this.birthMonth = birthMonth; }

    public int getBirthDay() { return birthDay; }
    public void setBirthDay(int birthDay) { this.birthDay = birthDay; }

    // ------------------ Utility Methods ------------------
    public int getAge() {
        java.time.LocalDate today = java.time.LocalDate.now();
        java.time.LocalDate birthday = java.time.LocalDate.of(birthYear, birthMonth, birthDay);
        return java.time.Period.between(birthday, today).getYears();
    }

    // Polymorphism: each subclass must implement its summary
    public abstract String getSummary();

    @Override
    public String toString() { 
        return "ID:" + id + " | Name:" + name + " | Age:" + getAge() + " | Worker:" + worker; 
    }
}