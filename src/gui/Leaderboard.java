package gui;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import backend.Competitor;
import backend.CompetitorList;

/**
 * Provides a graphical leaderboard and statistical report of the competition.
 * This class retrieves all competitor data from the database and populates 
 * JTables with individual scores, overall weighted scores, and a 
 * frequency distribution of all scores recorded.
 * * @author Pritija Ghising
 * @version 1.0
 */

public class Leaderboard extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    /** Table displaying detailed competitor information and scores. */
    private JTable competitorTable;
    /** Table displaying the frequency of scores 0 through 5. */
    private JTable freqTable;
    /** Text area providing a summary of total participants and the winner. */
    private JTextArea summaryArea;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Leaderboard frame = new Leaderboard();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
    
    /**
     * Initializes the Leaderboard window, sets up the table structures, 
     * and calls the data loading method.
     */

    public Leaderboard() {
        setTitle("Leaderboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 766, 581);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        //  Leaderboard Table 
        competitorTable = new JTable();
        JScrollPane scrollPane = new JScrollPane(competitorTable);
        scrollPane.setBounds(10, 47, 732, 185);
        contentPane.add(scrollPane);

        //  Summary Area 
        summaryArea = new JTextArea();
        summaryArea.setEditable(false);
        JScrollPane summaryScroll = new JScrollPane(summaryArea);
        summaryScroll.setBounds(10, 307, 474, 77);
        contentPane.add(summaryScroll);

        //  Frequency Table
        freqTable = new JTable();
        JScrollPane freqScroll = new JScrollPane(freqTable);
        freqScroll.setBounds(10, 455, 474, 40);
        contentPane.add(freqScroll);

        //  Labels
        JLabel leaderboardTitle = new JLabel("Leaderboard");
        leaderboardTitle.setFont(leaderboardTitle.getFont().deriveFont(14f).deriveFont(java.awt.Font.BOLD));
        leaderboardTitle.setBounds(290, 10, 159, 18);
        contentPane.add(leaderboardTitle);

        JLabel summaryTitle = new JLabel("Statistical Summary:");
        summaryTitle.setFont(summaryTitle.getFont().deriveFont(12f).deriveFont(java.awt.Font.BOLD));
        summaryTitle.setBounds(20, 268, 185, 29);
        contentPane.add(summaryTitle);

        JLabel lblNewLabel = new JLabel("Frequency Table:");
        lblNewLabel.setBounds(10, 408, 120, 29);
        contentPane.add(lblNewLabel);

        //  Load Data 
        loadData();
    }
    
    /**
     * Connects to the database via CompetitorList, processes the statistics, 
     * and populates the graphical tables and summary area with live data.
     * Features non-editable table models for data integrity.
     */

    private void loadData() {
        CompetitorList list = new CompetitorList();
        list.loadFromDatabase();

        // Leaderboard Table
        String[] columns = {"ID", "Name", "Level", "Score1", "Score2", "Score3", "Score4", "Score5", "Overall"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        for (Competitor c : list.getCompetitors()) {
            int[] scores = c.getScoreArray();
            model.addRow(new Object[]{
                c.getCompetitorID(),
                c.getName().getFullName(),
                c.getLevel(),
                scores[0], scores[1], scores[2], scores[3], scores[4],
                String.format("%.2f", c.getOverallScore())
            });
        }

        competitorTable.setModel(model);
        competitorTable.getColumnModel().getColumn(1).setPreferredWidth(180);

        
        StringBuilder sb = new StringBuilder();
        sb.append("Total number of competitors: ").append(list.getCompetitors().size()).append("\n");

        Competitor top = list.getTopPerformer();
        if (top != null) {
            sb.append("Top Performer: ").append(top.getName().getFullName())
              .append(" (Overall Score: ").append(String.format("%.2f", top.getOverallScore())).append(")\n");
        }

        summaryArea.setText(sb.toString());

        //  Frequency Table 
        int[] freq = list.getScoreFrequency(); // 0-5
        String[] freqColumns = {"0", "1", "2", "3", "4", "5"};
        DefaultTableModel freqModel = new DefaultTableModel(1, freqColumns.length) {
            public boolean isCellEditable(int row, int col) { return false; }
        };
        freqModel.setColumnIdentifiers(freqColumns);

        
        for (int i = 0; i < freq.length; i++) {
            freqModel.setValueAt(freq[i], 0, i);
        }

        freqTable.setModel(freqModel);
    }
}
