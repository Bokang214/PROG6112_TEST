/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package QUESTION_2;
import java.util.Scanner;
/**
 *Bokang Lenkoane
 * ST10489414
 */
import java.util.Scanner;

/**
 * Interface required by the specification.
 */
interface ICricket {
    String getBatsman();
    String getStadium();
    int getRunsScored();
}

//abstract class conatining variables and and constructor
abstract class Cricket implements ICricket {
    protected String batsman;
    protected String stadium;
    protected int runsScored;

    public Cricket(String batsman, String stadium, int runsScored) {
        this.batsman = batsman;
        this.stadium = stadium;
        this.runsScored = runsScored;
    }

    @Override
    public String getBatsman() {
        return batsman;
    }

    @Override
    public String getStadium() {
        return stadium;
    }

    @Override
    public int getRunsScored() {
        return runsScored;
    }
}

//subclass that extends Cricket
class CricketRunsScored extends Cricket {

    public CricketRunsScored(String batsman, String stadium, int runsScored) {
        super(batsman, stadium, runsScored);
    }

   
    public void printReport() {
        System.out.println();
        System.out.println("BATSMAN RUNS SCORED REPORT");
        System.out.println("***********************");
        System.out.println();
        System.out.println("CRICKET PLAYER: " + getBatsman());
        System.out.println("STADIUM: " + getStadium());
        System.out.println("TOTAL RUNS SCORED: " + getRunsScored());
        System.out.println();
    }
}


public class RunApplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("The cricketer name: ");
        String batsman = sc.nextLine().trim();

        System.out.print("Enter the stadium: ");
        String stadium = sc.nextLine().trim();

        int runs = 0;
        while (true) {
            System.out.print("Enter the total runs scored: ");
            String runsInput = sc.nextLine().trim();
            try {
                runs = Integer.parseInt(runsInput);
                if (runs < 0) {
                    System.out.println("Please enter a non-negative integer.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter a whole number like 5000.");
            }
        }

        CricketRunsScored report = new CricketRunsScored(batsman, stadium, runs);
        report.printReport();

        sc.close();
    }
}
