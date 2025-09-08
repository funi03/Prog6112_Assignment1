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
public class VehicleAccidentTest {
    
    public VehicleAccidentTest() {
    }
    
    

    /**
     * Test of displayInfo method, of class VehicleAccident.
     */
    @Test
    public void testDisplayInfo() {
        System.out.println("displayInfo");
        VehicleAccident instance = new VehicleAccident("03-09-23",  "10:45",  "Highway 1",  "Severe",   3,  "Truck",  true );
        instance.displayInfo();
        
    }
    
}
