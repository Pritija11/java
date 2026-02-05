package backend;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import database.DBConnection;


/**
 * Competitor class
 * This class handles the logic for displaying details of competitors, calculating overall score and database logic.
 * * @author Pritija Ghising 
 * @version 1.0
 */

public class Competitor {

    private int competitorID;
    private Name name;
    private String level;   // Beginner / Intermediate / Advanced
    private int age;
    private int[] scores;   

    /**
     * Constructs a new Competitor with full details.
     * * @param competitorID Unique identifier for the competitor.
     * @param name Name object containing first and last names.
     * @param level Competition level (Beginner, Intermediate, Advanced).
     * @param age Competitor's age.
     * @param scores Array of integer scores for 5 rounds.
     */
    // Constructor
    public Competitor(int competitorID, Name name, String level, int age, int[] scores) {
        this.competitorID = competitorID;
        this.name = name;
        this.level = level; 
        this.age = age;
        this.scores = scores;
    }

    public int getCompetitorID() { return competitorID; }
    public Name getName() { return name; }
    public String getLevel() { return level; }
    public int getAge() { return age; }
    public int[] getScoreArray() { return scores; }

    /**
     * Calculates the overall score by calculating the average of  the round scores and applying
     * a weight based on the competition level.
     * Weights: Beginner (0.5), Intermediate (0.7), Advanced (0.9).
     * * @return The weighted average score.
     */
    public double getOverallScore() {
        int total = 0;
        for (int score : scores) {
            total += score;
        }

        double average = total / (double) scores.length;

        double weight;
        switch (level.toLowerCase()) {
            case "beginner" -> weight = 0.5;
            case "intermediate" -> weight = 0.7;
            case "advanced" -> weight = 0.9;
            default -> weight = 0.5;
        }

        return average * weight;
    }

    /**
     * Generates a full textual report of the competitor's details.
     * * @return A formatted string with ID, Name, Age, Level, and Overall Score.
     */
    public String getFullDetails() {
        return "Competitor number " + competitorID +
               ", name " + name.getFullName() +
               ", aged " + age + ".\n" +
               name.getFirstName() + " is a " + level +
               " and has an overall score of " +
               String.format("%.2f", getOverallScore()) + ".";
    }
    
    /**
     * Generates a brief summary including ID, initials, and overall score.
     * Follows the format: CN 100 (KJT) has overall score 5.00.
     * * @return A short summary string.
     */
    
    public String getShortDetails() {
        return "CN " + competitorID +
               " (" + name.getInitials() + ") has overall score " +
               String.format("%.2f", getOverallScore()) + ".";
    }

    /**
     * Saves the current state of the competitor to the 'Competitors' table.
     * If the competitor already exists (based on ID), the record is updated;
     * otherwise, a new record is inserted.
     */ 
    public void saveToDatabase() {
        try (Connection con = DBConnection.getConnection()) {

            String checkSql = "SELECT competitorID FROM Competitors WHERE competitorID=?";
            PreparedStatement checkStmt = con.prepareStatement(checkSql);
            checkStmt.setInt(1, competitorID);

            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                
                String updateSql =
                        "UPDATE Competitors SET firstName=?, lastName=?, level=?, age=?, " +
                        "score1=?, score2=?, score3=?, score4=?, score5=? WHERE competitorID=?";

                PreparedStatement ps = con.prepareStatement(updateSql);
                ps.setString(1, name.getFirstName());
                ps.setString(2, name.getLastName());
                ps.setString(3, level);    
                ps.setInt(4, age);

                for (int i = 0; i < scores.length; i++) {
                    ps.setInt(5 + i, scores[i]);
                }

                ps.setInt(10, competitorID);
                ps.executeUpdate();

            } else {
                
                String insertSql =
                        "INSERT INTO Competitors VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

                PreparedStatement ps = con.prepareStatement(insertSql);
                ps.setInt(1, competitorID);
                ps.setString(2, name.getFirstName());
                ps.setString(3, name.getLastName());
                ps.setString(4, level);     
                ps.setInt(5, age);

                for (int i = 0; i < scores.length; i++) {
                    ps.setInt(6 + i, scores[i]);
                }

                ps.executeUpdate();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Retrieves a competitor's data from the database based on their ID.
     * * @param competitorID The ID of the competitor to search for.
     * @return A Competitor object if found, or null if no record exists or an error occurs.
     */
    public static Competitor loadFromDatabase(int competitorID) {
        String sql = "SELECT * FROM Competitors WHERE competitorID=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, competitorID);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Name name = new Name(
                        rs.getString("firstName"),
                        rs.getString("lastName")
                );

                String level = rs.getString("level"); 

                int[] scores = {
                        rs.getInt("score1"),
                        rs.getInt("score2"),
                        rs.getInt("score3"),
                        rs.getInt("score4"),
                        rs.getInt("score5")
                };

                return new Competitor(
                        rs.getInt("competitorID"),
                        name,
                        level,
                        rs.getInt("age"),
                        scores
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
