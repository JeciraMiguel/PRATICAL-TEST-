package org.example;

import java.util.Scanner;

class CricketRunReport {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // BATSMEN NAMES
        String[] batsmen = {"Jacques Kallis", "Hashim Amla", "AB de Villiers"};
        // STADIUM NAMES
        String[] stadiums = {"KINGSMEAD", "ST GEORGES", "WANDERERS"};

        // APPLYING 2D ARRAYS FOR THE NUMBER OF RUNS
        int[][] runs = {
                {5000,3800,4200},
                {3500,3700,3900},
                {6200,5000,5200},
                                };

        System.out.println();

        System.out.println("SA CRICKETER APPLICATION");
        System.out.println("_________________________________________");

        // THE INPUT SECTION
        for (int i = 0; i < batsmen.length; i++) {
            for (int j = 0; j < stadiums.length; j++) {
                System.out.print("Enter the number runs scored by "
                        + batsmen[i] + " at " + stadiums[j] + ": ");
                runs[i][j] = scanner.nextInt();
            }
        }

        System.out.println("\n_____________________________________");
        System.out.println("RUNS SCORED REPORT");
        System.out.println("_______________________________________");

        // USING FOR LOOP FOR THE REPORT SECTION
        for (int i = 0; i < batsmen.length; i++) {
            for (int j = 0; j < stadiums.length; j++) {
                System.out.println(batsmen[i] + " runs scored at " + stadiums[j] + ": " + runs[i][j]);
            }
            System.out.println();
        }

        // THE TOTAL NUMBER OF RUN PER STADIUM
        int[] totalPerStadium = new int[stadiums.length];
        for (int j = 0; j < stadiums.length; j++) {
            for (int i = 0; i < batsmen.length; i++) {
                totalPerStadium[j] += runs[i][j];
            }
        }

        System.out.println("________________________________________");
        System.out.println("TOTAL RUNS AT STADIUMS");
        System.out.println("_________________________________________");
        for (int j = 0; j < stadiums.length; j++) {
            System.out.println(stadiums[j] + ": " + totalPerStadium[j]);
        }

        // STADIUM WITH THE MOST RUNS
        int maxIndex = 0;
        for (int j = 1; j < stadiums.length; j++) {
            if (totalPerStadium[j] > totalPerStadium[maxIndex]) {
                maxIndex = j;
            }
        }

        System.out.println("\nSTADIUM WITH THE MOST RUNS: " + stadiums[maxIndex]);

        scanner.close();
    }
}