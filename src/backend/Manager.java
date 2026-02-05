package backend;

import java.util.Scanner;

/**
 * The Manager class acts as the controller for the competition system.
 * It provides methods to display various reports, handle user queries,
 * and summarize competition statistics.
 * * @author Your Name
 * @version 1.0
 */

public class Manager {

    private CompetitorList compList;
    
    /**
     * Constructs a Manager with a specific CompetitorList.
     * * @param compList The list of competitors to be managed.
     */

    public Manager(CompetitorList compList) {
        this.compList = compList;
    }

    /**
     * Iterates through the competitor list and prints the full details 
     * of every competitor to the console.
     */
    
    public void displayAllCompetitors() {
        System.out.println("All Competitors:");
        for (Competitor c : compList.getCompetitors()) {
            System.out.println(c.getFullDetails());
            System.out.println("-----------------------------");
        }
    }
    
    /**
     * Identifies and displays the full details of the competitor 
     * with the highest overall score.
     */
    
    public void displayTopPerformer() {
        Competitor top = compList.getTopPerformer();
        if (top != null) {
            System.out.println("Top Performer:o");
            System.out.println(top.getFullDetails());
            System.out.println("-----------------------------");
        } else {
            System.out.println("No competitors found.");
        }
    }

    /**
     * Prints a frequency table showing how many times each score (0-5) 
     * was achieved across all competitors and rounds.
     */
    
    public void displayScoreFrequency() {
        int[] freq = compList.getScoreFrequency(); // index = score (0-5)
        System.out.println("=== Score Frequency ===");
        System.out.println("Score:      0 1 2 3 4 5");
        System.out.print("Frequency: ");
        for (int i = 0; i < freq.length; i++) {
            System.out.print(freq[i] + " ");
        }
        System.out.println("\n-----------------------------");
    }

    /**
     * Query a competitor by ID and display short details
     */
    public void queryCompetitorByID() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Competitor ID: ");
        try {
            int id = sc.nextInt();
            Competitor c = compList.findByID(id);
            if (c != null) {
                System.out.println(c.getShortDetails());
            } else {
                System.out.println("Invalid Competitor ID.");
            }
        } catch (Exception e) {
            System.out.println("Error: Invalid input. Please enter a numeric ID.");
            sc.nextLine(); // clear scanner buffer
            
        }
        System.out.println("-----------------------------");
    }

    /**
     * Display a full report: all competitors, top performer, score frequency
     */
    public void displayFullReport() {
        displayAllCompetitors();
        displayTopPerformer();
        displayScoreFrequency();
    }
}
