package backend;


import database.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

/**
 * CompetitorList class
 * Manages a collection of Competitor objects.
 * This class provides functionality to load data from the database, 
 * search for specific competitors, and generate statistical summaries.
 * * @author Pritija Ghising
 * @version 1.0
 */

public class CompetitorList {

    private ArrayList<Competitor> competitors;

    public CompetitorList() {
        competitors = new ArrayList<>();
    }

    /**
     * Adds a Competitor object to the internal list.
     * @param c The Competitor object to be added.
     */
    public void addCompetitor(Competitor c) {
        competitors.add(c);
    }

    /**
     * Returns the complete list of competitors.
     * @return An ArrayList containing all Competitor objects.
     */
    public ArrayList<Competitor> getCompetitors() {
        return competitors;
    }

    /**
     * Load all competitors from the database
     */
    public void loadFromDatabase() {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT * FROM Competitors";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Name name = new Name(rs.getString("firstName"), rs.getString("lastName"));
                String level = rs.getString("level");
                int[] scores = {
                        rs.getInt("score1"),
                        rs.getInt("score2"),
                        rs.getInt("score3"),
                        rs.getInt("score4"),
                        rs.getInt("score5")
                };

                Competitor c = new Competitor(
                        rs.getInt("competitorID"),
                        name,
                        level,
                        rs.getInt("age"),
                        scores
                );

                addCompetitor(c);
            }

        } catch (Exception e) {
            System.out.println("Error loading competitors from database: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Searches for a competitor by their unique ID.
     * @param id The ID to search for.
     * @return The Competitor object if found; null otherwise.
     */
    public Competitor findByID(int id) {
        for (Competitor c : competitors) {
            if (c.getCompetitorID() == id) {
                return c;
            }
        }
        return null; 
    }

    /**
     * Identifies the competitor with the highest overall score.
     * @return The Competitor with the maximum score, or null if the list is empty.
     */
    public Competitor getTopPerformer() {
        if (competitors.isEmpty()) return null;

        Competitor top = competitors.get(0);
        for (Competitor c : competitors) {
            if (c.getOverallScore() > top.getOverallScore()) {
                top = c;
            }
        }
        return top;
    }

    /**
     * Calculates how many times each individual score (from 0 to 5) 
     * has been achieved across all rounds and all competitors.
     * @return An integer array where index represents the score and value represents frequency.
     */
    public int[] getScoreFrequency() {
        int[] freq = new int[6]; // scores 0-5
        for (Competitor c : competitors) {
            for (int score : c.getScoreArray()) {
                if (score >= 0 && score <= 5) { 
                    freq[score]++;
                }
            }
        }
        return freq;
    }
}

