package gui;

import java.awt.EventQueue;
import javax.swing.*;


import backend.Competitor;

import backend.Name;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Provides the login interface for the Quiz application.
 * This class captures competitor details via a form, validates the input,
 * creates a Competitor object, and persists the data to the database 
 * before launching the quiz.
 * * @author Pritija Ghising
 * @version 1.0
 */

public class LoginFrame extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    /** Field for entering the unique competitor integer ID. */
    private JTextField competitorIDField;
    /** Field for entering the competitor's first name. */
    private JTextField firstNameField;
    /** Field for entering the competitor's last name. */
    private JTextField lastNameField;
    /** Field for entering the competitor's age. */
    private JTextField ageField;
    /** Dropdown menu for selecting difficulty level (Beginner, Intermediate, Advanced). */
    private JComboBox<String> levelDropdown;
    
    private JButton submitButton;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    LoginFrame frame = new LoginFrame();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Initializes the LoginFrame, sets up the layout, and adds 
     * all input components and action listeners.
     */
    public LoginFrame() {
        setTitle("Quiz Login");
        setSize(350, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); 

        JPanel panel = new JPanel();
        panel.setLayout(null);

        // Competitor ID
        JLabel labelID = new JLabel("Competitor ID:");
        labelID.setBounds(0, 0, 150, 30);
        panel.add(labelID);
        competitorIDField = new JTextField();
        competitorIDField.setBounds(120, 1, 163, 30);
        panel.add(competitorIDField);

        // First Name
        JLabel label = new JLabel("First Name:");
        label.setBounds(0, 40, 150, 30);
        panel.add(label);
        firstNameField = new JTextField();
        firstNameField.setBounds(120, 40, 163, 30);
        panel.add(firstNameField);

        // Last Name
        JLabel label_1 = new JLabel("Last Name:");
        label_1.setBounds(0, 80, 150, 30);
        panel.add(label_1);
        lastNameField = new JTextField();
        lastNameField.setBounds(120, 80, 163, 30);
        panel.add(lastNameField);

        // Age
        JLabel label_2 = new JLabel("Age:");
        label_2.setBounds(0, 120, 150, 30);
        panel.add(label_2);
        ageField = new JTextField();
        ageField.setBounds(120, 120, 163, 30);
        panel.add(ageField);

        // Level
        JLabel label_3 = new JLabel("Level:");
        label_3.setBounds(0, 160, 150, 30);
        panel.add(label_3);
        levelDropdown = new JComboBox<>(new String[] {
        	    "Beginner",
        	    "Intermediate",
        	    "Advanced"
        	});

        levelDropdown.setBounds(120, 160, 163, 30);
        panel.add(levelDropdown);

        // Submit Button
        submitButton = new JButton("Submit");
        submitButton.setBounds(120, 200, 163, 30);
        panel.add(submitButton);

        getContentPane().add(panel);

        // Button action
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                submitForm();
            }
        });
    }
    
    /**
     * Collects data from the form fields, performs validation, 
     * creates a Competitor instance, saves it to the database, 
     * and transitions the user to the QuizFrame.
     */

    private void submitForm() {
        // Validate Competitor ID
        String idText = competitorIDField.getText().trim();
        int competitorID;
        try {
            competitorID = Integer.parseInt(idText);
            if (competitorID <= 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Competitor ID must be a positive number!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Validate other fields
        String firstName = firstNameField.getText().trim();
        String lastName = lastNameField.getText().trim();
        String ageText = ageField.getText().trim();
        String level = (String) levelDropdown.getSelectedItem();


        if (firstName.isEmpty() || lastName.isEmpty() || ageText.isEmpty() || level == null) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int age;
        try {
            age = Integer.parseInt(ageText);
            if (age <= 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Age must be a positive number!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Create competitor object (scores initially 0)
        int[] scores = {0, 0, 0, 0, 0};
        Competitor competitor = new Competitor(competitorID, new Name(firstName, lastName), level, age, scores);

        // Save to DB
        competitor.saveToDatabase();

        // Show success message
        JOptionPane.showMessageDialog(this, "Welcome " + firstName + "! Starting quiz...");

        // Open QuizFrame
        QuizFrame quizFrame = new QuizFrame(competitor);
        quizFrame.setVisible(true);

        // Close login frame
        this.dispose();
    }
}
