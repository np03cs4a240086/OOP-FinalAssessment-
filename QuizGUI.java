package Coursework;

import javax.swing.*;
import java.awt.*;
import java.util.Collections;
import java.util.List;

public class QuizGUI extends JFrame {
    private Player player;
    private DatabaseHandler dbHandler;
    private List<Question> questions;
    private int currentQuestion = 0, score = 0, totalQuestions;

    private JLabel questionLabel, scoreLabel;
    private JRadioButton[] optionButtons;
    private JProgressBar progressBar;
    private JButton nextButton;

    public QuizGUI(Player player, DatabaseHandler dbHandler) {
        this.player = player;
        this.dbHandler = dbHandler;
        loadQuestions();
        if (!questions.isEmpty()) setupGUI();
    }

    private void loadQuestions() {
        questions = dbHandler.getQuestionsByDifficulty(player.getLevel());
        Collections.shuffle(questions);
        if (questions.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No questions found!");
            new HomePageGUI(player, dbHandler);
            return;
        }
        totalQuestions = Math.min(questions.size(), 5);
    }

    private void setupGUI() {
        setTitle("Quiz Mode");
        setSize(600, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);

        JPanel content = new JPanel(new BorderLayout(10, 20));
        content.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Header: Progress & Score
        JPanel header = new JPanel(new BorderLayout());
        progressBar = new JProgressBar(0, totalQuestions);
        progressBar.setPreferredSize(new Dimension(300, 20));
        scoreLabel = new JLabel("Correct: 0", JLabel.RIGHT);
        header.add(new JLabel("Progress: "), BorderLayout.WEST);
        header.add(progressBar, BorderLayout.CENTER);
        header.add(scoreLabel, BorderLayout.EAST);
        content.add(header, BorderLayout.NORTH);

        // Center: Question and Options
        JPanel center = new JPanel(new GridLayout(2, 1, 10, 10));
        questionLabel = new JLabel("", JLabel.CENTER);
        questionLabel.setFont(new Font("Serif", Font.ITALIC, 18));
        
        JPanel opts = new JPanel(new GridLayout(2, 2, 10, 10));
        optionButtons = new JRadioButton[4];
        ButtonGroup bg = new ButtonGroup();
        for (int i = 0; i < 4; i++) {
            optionButtons[i] = new JRadioButton();
            bg.add(optionButtons[i]);
            opts.add(optionButtons[i]);
        }
        center.add(questionLabel);
        center.add(opts);
        content.add(center, BorderLayout.CENTER);

        // Footer: Actions
        nextButton = new JButton("Next Question");
        nextButton.addActionListener(e -> handleNext());
        content.add(nextButton, BorderLayout.SOUTH);

        add(content);
        showQuestion();
        setVisible(true);
    }

    private void showQuestion() {
        Question q = questions.get(currentQuestion);
        questionLabel.setText("<html><center>" + q.getQuestionText() + "</center></html>");
        String[] opts = q.getOptions();
        for (int i = 0; i < 4; i++) optionButtons[i].setText(opts[i]);
        progressBar.setValue(currentQuestion);
    }

    private void handleNext() {
        checkAnswer();
        currentQuestion++;
        if (currentQuestion < totalQuestions) showQuestion();
        else endQuiz();
    }

    private void checkAnswer() {
        for (int i = 0; i < 4; i++) {
            if (optionButtons[i].isSelected() && questions.get(currentQuestion).isCorrect(i + 1)) {
                score++;
            }
        }
        scoreLabel.setText("Correct: " + score);
    }

    private void endQuiz() {
        dbHandler.updatePlayerScore(player.getPlayerId(), player.getTotalScore() + (score * 10));
        JOptionPane.showMessageDialog(this, "Quiz Over! Score: " + score);
        new HomePageGUI(player, dbHandler);
        dispose();
    }
}