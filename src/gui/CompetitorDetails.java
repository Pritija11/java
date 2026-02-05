package gui;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

import backend.Competitor;
import backend.CompetitorList;

/**
 * Provides a search interface to retrieve specific competitor information.
 * This class allows users to input a Competitor ID and choose between viewing 
 * the full report or a summarized version (short details) of the competitor's data.
 * * @author Pritija Ghising
 * @version 1.0
 */

public class CompetitorDetails extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    /** Input field for the user to enter the Competitor ID. */
    private JTextField textField;
    /** Display area where the retrieved competitor details are shown. */
    private JTextArea textArea;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                CompetitorDetails frame = new CompetitorDetails();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    /**
     * Initializes the frame components and defines the action listeners 
     * for the "Full Details" and "Short Details" search buttons.
     */
    public CompetitorDetails() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 593, 376);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblNewLabel = new JLabel("Competitor Id:");
        lblNewLabel.setBounds(131, 37, 112, 27);
        contentPane.add(lblNewLabel);

        textField = new JTextField();
        textField.setBounds(265, 32, 103, 27);
        contentPane.add(textField);
        textField.setColumns(10);

        JButton btnFullDetails = new JButton("Full Details");
        btnFullDetails.setBounds(131, 126, 122, 27);
        contentPane.add(btnFullDetails);

        JButton btnShortDetails = new JButton("Short Details");
        btnShortDetails.setBounds(313, 126, 122, 27);
        contentPane.add(btnShortDetails);

        textArea = new JTextArea();
        textArea.setBounds(29, 230, 540, 99);
        textArea.setEditable(false);
        contentPane.add(textArea);

        
        // Full Details button
        btnFullDetails.addActionListener(e -> {
            String idText = textField.getText().trim();
            if (idText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a Competitor ID!");
                return;
            }

            try {
                int competitorID = Integer.parseInt(idText);

                CompetitorList compList = new CompetitorList();
                compList.loadFromDatabase();
                Competitor c = compList.findByID(competitorID);

                if (c != null) {
                    textArea.setText(c.getFullDetails());
                } else {
                    textArea.setText("Competitor with ID " + competitorID + " not found!");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid ID! Please enter a number.");
            }
        });

        // Short Details button
        btnShortDetails.addActionListener(e -> {
            String idText = textField.getText().trim();
            if (idText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a Competitor ID!");
                return;
            }

            try {
                int competitorID = Integer.parseInt(idText);

                CompetitorList compList = new CompetitorList();
                compList.loadFromDatabase();
                Competitor c = compList.findByID(competitorID);

                if (c != null) {
                    textArea.setText(c.getShortDetails());
                } else {
                    textArea.setText("Competitor with ID " + competitorID + " not found!");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid ID! Please enter a number.");
            }
        });
    }
}
