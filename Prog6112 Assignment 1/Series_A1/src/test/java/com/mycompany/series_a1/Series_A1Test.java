/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.series_a1;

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
public class Series_A1Test {

    @BeforeAll
    public static void setUpClass() throws Exception {
    }

    @AfterAll
    public static void tearDownClass() throws Exception {
    }

    @BeforeEach
    public void setUp() throws Exception {
    }

    @AfterEach
    public void tearDown() throws Exception {
    }
    
    
    /**
     * Test of start method, of class Series_A1.
     */
    @Test
    public void testStart() {
        System.out.println("start");
        Series_A1 instance = new Series_A1();
        instance.start();
       
    }

    /**
     * Test of captureSeries method, of class Series_A1.
     */
    @Test
    public void testCaptureSeries() {
        System.out.println("captureSeries");
        Series_A1 instance = new Series_A1();
        instance.captureSeries();
        
    }

    /**
     * Test of searchSeries method, of class Series_A1.
     */
    @Test
    public void testSearchSeries() {
        System.out.println("searchSeries");
        Series_A1 instance = new Series_A1();
        instance.searchSeries();
       
    }

    /**
     * Test of updateSeries method, of class Series_A1.
     */
    @Test
    public void testUpdateSeries() {
        System.out.println("updateSeries");
        Series_A1 instance = new Series_A1();
        instance.updateSeries();
       
    }

    /**
     * Test of deleteSeries method, of class Series_A1.
     */
    @Test
    public void testDeleteSeries() {
        System.out.println("deleteSeries");
        Series_A1 instance = new Series_A1();
        instance.deleteSeries();
       
    }

    /**
     * Test of seriesReport method, of class Series_A1.
     */
    @Test
    public void testSeriesReport() {
        System.out.println("seriesReport");
        Series_A1 instance = new Series_A1();
        instance.seriesReport();
      
    }

    /**
     * Test of exitSeriesApplication method, of class Series_A1.
     */
    @Test
    public void testExitSeriesApplication() {
        System.out.println("exitSeriesApplication");
        Series_A1 instance = new Series_A1();
        instance.exitSeriesApplication();
        
    }

    /**
     * Test of main method, of class Series_A1.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        Series_A1.main(args);
       
    }
    
}
