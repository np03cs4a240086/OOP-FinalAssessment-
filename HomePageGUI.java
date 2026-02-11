package Coursework;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class HomePageGUI extends JFrame {
    private Player currentPlayer;
    private DatabaseHandler dbHandler;

    public HomePageGUI(Player player, DatabaseHandler dbHandler) {
        this.currentPlayer = player;
        this.dbHandler = dbHandler;
        setupGUI();
    }

    private void setupGUI() {
        setTitle("Dashboard");
        setSize(550, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(Color.WHITE);

        // User Profile Card
        JPanel profileCard = new JPanel(new GridLayout(2, 1));
        profileCard.setBackground(new Color(70, 130, 180));
        JLabel welcome = new JLabel("Hello, " + currentPlayer.getName(), JLabel.CENTER);
        welcome.setFont(new Font("SansSerif", Font.BOLD, 20));
        welcome.setForeground(Color.WHITE);
        JLabel stats = new JLabel("Level: " + currentPlayer.getLevel() + " | Score: " + currentPlayer.getOverallScore(), JLabel.CENTER);
        stats.setForeground(Color.WHITE);
        profileCard.add(welcome);
        profileCard.add(stats);
        mainPanel.add(profileCard, BorderLayout.NORTH);

        // Button Grid
        JPanel grid = new JPanel(new GridLayout(2, 2, 15, 15));
        grid.setOpaque(false);
        
        JButton playBtn = createStyledButton("Start Quiz", new Color(46, 204, 113));
        JButton detailBtn = createStyledButton("My Details", Color.LIGHT_GRAY);
        JButton scoreBtn = createStyledButton("Leaderboard", Color.LIGHT_GRAY);
        JButton outBtn = createStyledButton("Logout", new Color(231, 76, 60));

        grid.add(playBtn);
        grid.add(detailBtn);
        grid.add(scoreBtn);
        grid.add(outBtn);
        mainPanel.add(grid, BorderLayout.CENTER);

        playBtn.addActionListener(e -> { new QuizGUI(currentPlayer, dbHandler); dispose(); });
        detailBtn.addActionListener(e -> JOptionPane.showMessageDialog(this, currentPlayer.getFullDetails()));
        scoreBtn.addActionListener(e -> new HighScoreGUI(dbHandler));
        outBtn.addActionListener(e -> { new LoginGUI(); dispose(); });

        add(mainPanel);
        setVisible(true);
    }

    private JButton createStyledButton(String text, Color bg) {
        JButton b = new JButton(text);
        b.setFont(new Font("SansSerif", Font.BOLD, 14));
        b.setBackground(bg);
        b.setFocusPainted(false);
        if(bg != Color.LIGHT_GRAY) b.setForeground(Color.WHITE);
        return b;
    }
}