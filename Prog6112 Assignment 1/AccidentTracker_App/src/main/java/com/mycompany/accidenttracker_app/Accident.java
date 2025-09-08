/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.accidenttracker_app;

/**
 *
 * @author RC_Student_lab
 */
public class Accident {
    private String date;
    private String time ;
    private String location;
    private String severity;
    private int peopleInvolved;
    
    
    // constructor method
    public Accident(String  date,String time,String location,String severity,int peopleInvolved ){
        this.date = date;
        this.time = time ;
        this.location = location;
        this.severity =severity;
        this.peopleInvolved =peopleInvolved;
    }
     
   //getter method for location 
    public String getlocation(){
        return location ;
        
    }
    //getter method for severity
    public String getseverity(){
        return severity;
    }
    
    public int getpeople(){
        return peopleInvolved;
    }
            
    
    
    //display details for the accident 
    public void displayinfo(){
        System.out.println("Date: " + date );
        System.out.println("Time: " + time );
        System.out.println("Location: " + location);
        System.out.println("Severity: " + severity);
        System.out.println("People Involved: " + peopleInvolved);
        
        System.out.println("---------------------------------------------------------------");
    }
}
// Vehicle accident subclass
class VehicleAccident extends Accident {
    private final String vehicleType;
    private final boolean isFatal;

    public VehicleAccident(String date, String time, String location, String severity, int peopleInvolved,String vehicleType, boolean isFatal) {
        super(date, time, location, severity, peopleInvolved);
        this.vehicleType = vehicleType;
        this.isFatal = isFatal;
    }

   
    public void displayInfo() {
        super.displayinfo();
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Fatal Accident: " + (isFatal ? "Yes" : "No"));
        System.out.println("-------------------------------------------------------------------------");
    }
}

// Workplace accident subclass
class WorkplaceAccident extends Accident {
    private final String department;
    private final String injuryType;

    public WorkplaceAccident(String date, String time, String location, String severity, int peopleInvolved,String department, String injuryType) {
        super(date, time, location, severity, peopleInvolved);
        this.department = department;
        this.injuryType = injuryType;
    }

    
    public void displayInfo() {
        super.displayinfo();
        System.out.println("Department: " + department);
        System.out.println("Injury Type: " + injuryType);
        System.out.println("-----------------------------------------------------------------------");
    }
}
