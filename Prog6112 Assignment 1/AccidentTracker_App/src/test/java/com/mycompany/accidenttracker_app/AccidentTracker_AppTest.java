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
public class AccidentTracker_AppTest {
    
    public AccidentTracker_AppTest() {
    }
    
    
    /**
     * Test of main method, of class AccidentTracker_App.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        AccidentTracker_App.main(args);
        
    }

    /**
     * Test of showStatistics method, of class AccidentTracker_App.
     */
    @Test
    public void testShowStatistics() {
        System.out.println("showStatistics");
        AccidentTracker_App.showStatistics();
       
    }
    
}
