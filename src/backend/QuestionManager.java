package backend;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import database.DBConnection;
import java.util.Collections;

/**
 * Question Manager class  handles database operations related to quiz questions.
 * This class Load questions for a specific level and round.
 * * @author Pritija Ghising 
 * @version 1.0
 */

public class QuestionManager {

	/**
     * Retrieves a list of questions from the database for a specific level and round.
     * The questions are automatically shuffled to provide a random order for the user.
     * * @param level The difficulty level (Beginner, Intermediate, Advanced).
     * @param round The specific round number (1-5).
     * @return A shuffled List of Question objects matching the criteria.
     */
	
    public static List<Question> getQuestions(String level, int round) {
        List<Question> questions = new ArrayList<>();
        String query = "SELECT * FROM Questions WHERE level=? AND roundNumber=? ORDER BY questionID";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, level);
            stmt.setInt(2, round);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Question q = new Question(
                    rs.getInt("questionID"),
                    rs.getString("level"),
                    rs.getInt("roundNumber"),
                    rs.getString("questionText"),
                    rs.getString("optionA"),
                    rs.getString("optionB"),
                    rs.getString("optionC"),
                    rs.getString("optionD"),
                    rs.getString("correctOption").charAt(0)
                );
                questions.add(q);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        Collections.shuffle(questions);
        return questions;
    }

    
    
}
