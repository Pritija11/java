package gui;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

import backend.Competitor;
import backend.Question;
import backend.QuestionManager;

import java.util.List;

/**
 * The primary game interface where the quiz is conducted.
 * This class manages the lifecycle of the quiz, including loading questions 
 * for each round, tracking the user's score, updating the Competitor object, 
 * and persisting final results to the database.
 * * @author Pritija Ghising
 * @version 1.0
 */

public class QuizFrame extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    
    
    private JLabel lblRoundInfo;
    private JLabel lblQuestion;

    private JRadioButton optA;
    private JRadioButton optB;
    private JRadioButton optC;
    private JRadioButton optD;

    private ButtonGroup optionsGroup;
    private JButton btnNext;
    /** The competitor currently taking the quiz. */
    private Competitor competitor;
    /** The list of questions retrieved for the current round. */
    private List<Question> questions;
    
    /** Tracks the current round number (1 through 5). */
    private int currentRound = 1;
    /** Tracks the index of the current question within the round. */
    private int questionIndex = 0;
    /** Accumulates the score for the current round. */
    private int roundScore = 0;

    /**
     * Launch the application (testing only)
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                QuizFrame frame = new QuizFrame(null);
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    /**
     * Constructs the QuizFrame and initializes the game session for a competitor.
     * * @param competitor The Competitor object containing user details and level.
     */
    public QuizFrame(Competitor competitor) {
        this.competitor = competitor;

        setTitle("Quiz");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 600, 400);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        // Labels
        lblRoundInfo = new JLabel("Round 1 | Question 1");
        lblRoundInfo.setBounds(20, 10, 300, 25);
        contentPane.add(lblRoundInfo);

        lblQuestion = new JLabel("Question text here");
        lblQuestion.setBounds(20, 50, 540, 40);
        contentPane.add(lblQuestion);

        // Radio buttons
        optA = new JRadioButton("Option A");
        optA.setBounds(40, 100, 500, 25);
        contentPane.add(optA);

        optB = new JRadioButton("Option B");
        optB.setBounds(40, 130, 500, 25);
        contentPane.add(optB);

        optC = new JRadioButton("Option C");
        optC.setBounds(40, 160, 500, 25);
        contentPane.add(optC);

        optD = new JRadioButton("Option D");
        optD.setBounds(40, 190, 500, 25);
        contentPane.add(optD);

        // Group buttons
        optionsGroup = new ButtonGroup();
        optionsGroup.add(optA);
        optionsGroup.add(optB);
        optionsGroup.add(optC);
        optionsGroup.add(optD);

        // Next button
        btnNext = new JButton("Next");
        btnNext.setBounds(250, 240, 100, 30);
        contentPane.add(btnNext);
        btnNext.addActionListener(e -> nextQuestion());

        // Load first round
        if (competitor != null) {
            loadRound();
        }
    }

    /**
     * Fetches a new set of questions from the QuestionManager based on 
     * the competitor's level and the current round.
     */
    private void loadRound() {
        questions = QuestionManager.getQuestions(
                competitor.getLevel(),
                currentRound
        );

        questionIndex = 0;
        roundScore = 0;
        loadQuestion();
    }

    /**
     * Updates the UI components with the text and options of the 
     * current question in the list.
     */
    private void loadQuestion() {
        if (questionIndex >= questions.size()) return;

        Question q = questions.get(questionIndex);

        lblRoundInfo.setText("Round " + currentRound + " | Question " + (questionIndex + 1));
        lblQuestion.setText(q.getQuestionText());

        // Use Question getters
        optA.setText("A. " + q.getOptionA());
        optB.setText("B. " + q.getOptionB());
        optC.setText("C. " + q.getOptionC());
        optD.setText("D. " + q.getOptionD());

        optionsGroup.clearSelection();
    }

    /**
     * Processes the user's answer, updates the score, and determines 
     * whether to load the next question, the next round, or finish the quiz.
     */
    private void nextQuestion() {
        if (questionIndex >= questions.size()) return;

        Question q = questions.get(questionIndex);

        // Use Question's isCorrect() function
        char selected = getSelectedOption();
        if (q.isCorrect(selected)) {
            roundScore++;
        }

        questionIndex++;

        if (questionIndex < questions.size()) {
            loadQuestion();
        } else {
            // Store round score in competitor
            competitor.getScoreArray()[currentRound - 1] = roundScore;
            currentRound++;

            if (currentRound <= 5) {
                loadRound();
            } else {
                finishQuiz();
            }
        }
    }

    /**
     * Identifies which JRadioButton is currently selected.
     * * @return The character ('A', 'B', 'C', or 'D') representing the selection.
     */
    private char getSelectedOption() {
        if (optA.isSelected()) return 'A';
        if (optB.isSelected()) return 'B';
        if (optC.isSelected()) return 'C';
        if (optD.isSelected()) return 'D';
        return ' ';
    }

    /**
     * Updates the competitor's final scores in the database and displays 
     * the weighted overall score to the user before closing.
     */
    private void finishQuiz() {
        competitor.saveToDatabase(); // saves scores

        JOptionPane.showMessageDialog(this,
                "Quiz completed!\nOverall Score: " +
                        String.format("%.2f", competitor.getOverallScore())
        );

        dispose();
        
    }
}
