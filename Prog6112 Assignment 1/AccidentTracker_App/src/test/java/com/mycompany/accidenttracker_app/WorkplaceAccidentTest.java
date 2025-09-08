/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.accidenttracker_app;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author RC_Student_lab
 */
public class WorkplaceAccidentTest {
    
    public WorkplaceAccidentTest() {
    }
    
    

    /**
     * Test of displayInfo method, of class WorkplaceAccident.
     */
    @Test
    public void testDisplayInfo() {
        System.out.println("displayInfo");
       
        WorkplaceAccident accident = new WorkplaceAccident(
            "03-09-23",        // date
            "14:30",             // time
            "Factory Floor",     // location
            "High",              // severity
            2,                   // people involved
            "Manufacturing",     // department
            "Laceration"         // injuryType
        );

        
        accident.displayInfo();

    }
    
}
