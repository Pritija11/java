package backend;

/**
 * Question class
 * Represents a single quiz question within the competition.
 * Stores the question text, multiple-choice options, and the correct answer,
 * along with metadata regarding the round and difficulty level.
 * * @author Pritija Ghising
 * @version 1.0
 */

public class Question {

    private int questionID;
    private String level;        // Beginner, Intermediate, Advanced
    private int roundNumber;     // 1-5
    private String questionText;
    private String optionA;
    private String optionB;
    private String optionC;
    private String optionD;
    private char correctOption;  // 'A', 'B', 'C', 'D'

    /**
     * Constructs a Question object with all necessary details.
     * * @param questionID Unique ID for the question.
     * @param level The difficulty level (Beginner, Intermediate, Advanced).
     * @param roundNumber The round number this question belongs to (1-5).
     * @param questionText The actual question to be asked.
     * @param optionA Text for option A.
     * @param optionB Text for option B.
     * @param optionC Text for option C.
     * @param optionD Text for option D.
     * @param correctOption The character representing the correct answer ('A', 'B', 'C', or 'D').
     */
    
    public Question(int questionID, String level, int roundNumber, String questionText,
                    String optionA, String optionB, String optionC, String optionD, char correctOption) {
        this.questionID = questionID;
        this.level = level;
        this.roundNumber = roundNumber;
        this.questionText = questionText;
        this.optionA = optionA;
        this.optionB = optionB;
        this.optionC = optionC;
        this.optionD = optionD;
        this.correctOption = correctOption;
    }

    // Getters
    public int getQuestionID() { return questionID; }
    public String getLevel() { return level; }
    public int getRoundNumber() { return roundNumber; }
    public String getQuestionText() { return questionText; }
    public String getOptionA() { return optionA; }
    public String getOptionB() { return optionB; }
    public String getOptionC() { return optionC; }
    public String getOptionD() { return optionD; }
    public char getCorrectOption() { return correctOption; }

    /**
     * Returns the full question text along with its multiple-choice options.
     * * @return A formatted multi-line string suitable for display.
     */
    
    public String getFullQuestion() {
        return questionText + "\nA. " + optionA + "\nB. " + optionB +
               "\nC. " + optionC + "\nD. " + optionD;
    }

    /**
     * Compares the user's provided answer with the correct option.
     * This check is case-insensitive.
     * * @param selectedOption The character entered by the user.
     * @return true if the answer is correct, false otherwise.
     */
    public boolean isCorrect(char selectedOption) {
        return Character.toUpperCase(selectedOption) == Character.toUpperCase(correctOption);
    }
}
