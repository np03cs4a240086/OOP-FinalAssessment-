package Coursework;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class HighScoreGUI extends JFrame {

    DatabaseHandler db;
    JTable table;
    DefaultTableModel model;

    public HighScoreGUI(DatabaseHandler db) {
        this.db = db;

        setTitle("High Scores");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout());

        model = new DefaultTableModel(
                new String[]{"Rank", "Player Name", "Level", "Score"}, 0
        );

        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        loadScores();

        setVisible(true);
    }

    private void loadScores() {
        model.setRowCount(0);

        List<Player> players = db.getAllPlayers();
        int rank = 1;

        for (Player p : players) {
            model.addRow(new Object[]{
                    rank++,
                    p.getName(),
                    p.getLevel(),
                    p.getOverallScore()
            });
        }
    }
}
