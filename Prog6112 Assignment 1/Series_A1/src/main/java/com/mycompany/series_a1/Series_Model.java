/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.series_a1;

/**
 *
 * @author RC_Student_lab
 */
public class Series_Model {
    public String SeriesName;
    public String SeriesAgeRestriction;
    public String SeriesEpisodes;
    public String SeriesID;

    public Series_Model(String name, String ageRestriction, String episodes, String id) {
        this.SeriesName = name;
        this.SeriesAgeRestriction = ageRestriction;
        this.SeriesEpisodes = episodes;
        this.SeriesID = id;
    }
    
}
