/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.test1;

/**
 *
 * @author lab_services_student
 */
public abstract class CricketRunsScored implements iCricket {

    // Variables to store the ingredients, time to make and the difficulty level. 
    private String Batsman;
    private int Stadium;
    private int Totalruns;

    /**
     * Constructor that accepts the ingredients, time to make and difficulty level
     * as parameters. 
     */
    public CricketRunsScored(String Batsman, int Stadium, int Totalruns) {
        this.Batsman = Batsman;
        this.Stadium = Stadium;
        this.Totalruns = Totalruns;
    }

    // Get methods for the variables. 

    @Override
    public String getBatsman() {
        return Batsman;
    }

    

    @Override
    public int getRunsScored() {
        return Totalruns;
    }
}
