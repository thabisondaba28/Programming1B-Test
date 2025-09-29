/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.test1;

/**
 *
 * @author lab_services_student
 */
public class Test1 {
    public static void main(String[] args) {
        // Batsmen names
        String[] batsmen = {"Jacques Kallis", "Hashim Amla", "AB de Villiers"};
        
        // Stadium names
        String[] stadiums = {"Kingsmead", "St Georges", "Wanderers"};

        /* 
         * Runs scored [batsman][stadium]
         * Example: runs[0][1] = Runs by Jacques Kallis at St Georges
         */
        int[][] runs = {
            {5000, 3500, 6200},   // Jacques Kallis
            {3800, 3700, 5000},   // Hashim Amla
            {4200, 3900, 5200}    // AB de Villiers
        };

        // Display header
        System.out.printf("%-20s %-12s %-12s %-12s %-12s%n", "Batsman", "Kingsmead", "St Georges", "Wanderers", "Total");

        // Store total runs for each batsman
        int[] batsmanTotals = new int[batsmen.length];

        // Print runs row by row
        for (int i = 0; i < batsmen.length; i++) {
            int total = 0;
            System.out.printf("%-20s", batsmen[i]);
            for (int j = 0; j < stadiums.length; j++) {
                System.out.printf("%-12d", runs[i][j]);
                total += runs[i][j];
            }
            batsmanTotals[i] = total;
            System.out.printf("%-12d%n", total);
        }

        // Highest runs per stadium
        System.out.println("\nHighest Runs per Stadium:");
        for (int j = 0; j < stadiums.length; j++) {
            int maxRuns = runs[0][j];
            String topBatsman = batsmen[0];
            for (int i = 1; i < batsmen.length; i++) {
                if (runs[i][j] > maxRuns) {
                    maxRuns = runs[i][j];
                    topBatsman = batsmen[i];
                }
            }
            System.out.println(stadiums[j] + ": " + topBatsman + " (" + maxRuns + ")");
        }

        // Total runs per stadium
        int[] stadiumTotals = new int[stadiums.length];
        for (int j = 0; j < stadiums.length; j++) {
            for (int i = 0; i < batsmen.length; i++) {
                stadiumTotals[j] += runs[i][j];
            }
        }

        // Find stadium with most runs
        int maxStadiumRuns = stadiumTotals[0];
        String topStadium = stadiums[0];
        for (int j = 1; j < stadiums.length; j++) {
            if (stadiumTotals[j] > maxStadiumRuns) {
                maxStadiumRuns = stadiumTotals[j];
                topStadium = stadiums[j];
            }
        }

        System.out.println("\nStadium with Most Runs: " + topStadium + " (" + maxStadiumRuns + ")");
    }
}

