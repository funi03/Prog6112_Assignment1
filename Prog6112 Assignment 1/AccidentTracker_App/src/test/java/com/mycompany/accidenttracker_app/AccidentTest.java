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
public class AccidentTest {
    
    public AccidentTest() {
    }
    
   
    /**
     * Test of getlocation method, of class Accident.
     */
    @Test
    public void testGetlocation() {
        System.out.println("getlocation");
        Accident instance = new Accident(
            "03-09-23",     
            "12:30",          
            "Downtown",       
            "Moderate",     
            2                 
        );
        String result = instance.getlocation();
        String expResult = "Downtown";
        assertEquals(expResult, result);
        
    }

    /**
     * Test of getseverity method, of class Accident.
     */
    @Test
    public void testGetseverity() {
        System.out.println("getseverity");
        Accident instance = new Accident(
            "03-09-23",     
            "12:30",          
            "Downtown",       
            "Moderate",     
            2    );
        String expResult = "Moderate";
        String result = instance.getseverity();
        assertEquals(expResult, result);
       
    }

    /**
     * Test of getpeople method, of class Accident.
     */
    @Test
    public void testGetpeople() {
        System.out.println("getpeople");
        Accident instance = new Accident(
            "03-09-23",     
            "12:30",          
            "Downtown",       
            "Moderate",     
            2    );
        int expResult = 2;
        int result = instance.getpeople();
        assertEquals(expResult, result);
        
    }

    /**
     * Test of displayinfo method, of class Accident.
     */
    @Test
    public void testDisplayinfo() {
        System.out.println("displayinfo");
        Accident instance = new Accident(
             "03-09-23",     
            "12:30",          
            "Downtown",       
            "Moderate",     
            2    );
        
        instance.displayinfo();
       
    }
    
}
