/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package QUESTION_1;

/**
 *Bokang Lenkoane
 * ST10489414
 */
import java.util.Scanner;

public class BatsmenRunsReport {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Stadium names (single-dimensional array)
        String[] stadiums = {"KINGSMEAD", "ST GEORGES", "WANDERERS"};
        
        // Batsmen names (single-dimensional array)
        String[] batsmen = {"Jacques Kallis", "Hashim Amla", "AB de Villiers"};
        
        // Runs scored data (two-dimensional array)
        // Rows represent stadiums, columns represent batsmen
        int[][] runs = new int[3][3];
        
        // Prompt user to enter runs for each batsman at each stadium
        System.out.println("Enter the number of runs scored by the three batsmen at the three stadiums:");
        System.out.println("=============================================================================\n");
        
        for (int i = 0; i < stadiums.length; i++) {
            System.out.println("Runs at " + stadiums[i] + ":");
            for (int j = 0; j < batsmen.length; j++) {
                System.out.print("  " + batsmen[j] + ": ");
                runs[i][j] = input.nextInt();
            }
            System.out.println();
        }
        
        // Print header
        System.out.println("\n" + "=".repeat(50));
        System.out.println("HIGHEST RUNS SCORED PER STADIUM REPORT");
        System.out.println("=".repeat(50) + "\n");
        
        // Calculate and display runs per stadium and batsman
        System.out.println("RUNS SCORED AT STADIUMS");
        System.out.println("====================================");
        
        int[] stadiumTotals = new int[3];  // Single-dimensional array for stadium totals
        int[] batsmanTotals = new int[3];  // Single-dimensional array for batsman totals
        
        // Process each stadium
        for (int i = 0; i < stadiums.length; i++) {
            System.out.println("\n" + stadiums[i]);
            int stadiumTotal = 0;
            
            // Process each batsman at this stadium
            for (int j = 0; j < batsmen.length; j++) {
                System.out.println(batsmen[j] + " runs scored at " + stadiums[i] + ": " + runs[i][j]);
                stadiumTotal += runs[i][j];
                batsmanTotals[j] += runs[i][j];
            }
            
            stadiumTotals[i] = stadiumTotal;
        }
        
        // Display total runs per batsman
        System.out.println("\n\nTOTAL RUNS AT STADIUMS");
        System.out.println("===========================================");
        for (int j = 0; j < batsmen.length; j++) {
            System.out.println(batsmen[j] + " runs scored at KINGSMEAD: " + runs[0][j]);
            System.out.println(batsmen[j] + " runs scored at ST GEORGES: " + runs[1][j]);
            System.out.println(batsmen[j] + " runs scored at WANDERERS: " + runs[2][j]);
            System.out.println();
        }
        
        // Display batsman career totals
        System.out.println("TOTAL RUNS");
        System.out.println("======================================");
        for (int j = 0; j < batsmen.length; j++) {
            System.out.println(batsmen[j] + " total runs: " + batsmanTotals[j]);
        }
        
        // Find stadium with most runs
        int maxRuns = stadiumTotals[0];
        int maxIndex = 0;
        
        for (int i = 1; i < stadiumTotals.length; i++) {
            if (stadiumTotals[i] > maxRuns) {
                maxRuns = stadiumTotals[i];
                maxIndex = i;
            }
        }
        
        System.out.println("\n================================================");
        System.out.println("STADIUM WITH THE MOST RUNS: " + stadiums[maxIndex]);
        System.out.println("====================================================");
        
        input.close();
    }
}