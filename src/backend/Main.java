package backend;

/**
 * This class initializes the data from the database, triggers the 
 * reporting system, and facilitates user interaction.
 * * @author Your Name
 * @version 1.0
 */

public class Main {
    public static void main(String[] args) {

        CompetitorList compList = new CompetitorList();
        compList.loadFromDatabase();  // loads all competitors from DB

        Manager manager = new Manager(compList);

        // Display full report
        manager.displayFullReport();

        // Allow user to query competitors
        manager.queryCompetitorByID();
    }
}
