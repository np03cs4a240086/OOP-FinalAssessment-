package Coursework;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AdminGUI extends JFrame {
    DatabaseHandler db;
    JTable table;
    DefaultTableModel model;
    JTextField category, optA, optB, optC, optD;
    JTextArea question;
    JComboBox<String> difficulty, correct;

    public AdminGUI(DatabaseHandler db) {
        this.db = db;
        setTitle("Question Management");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout(10, 10));
        add(createInputPanel(), BorderLayout.NORTH);
        
        model = new DefaultTableModel(new String[]{"ID", "Category", "Question", "Answer"}, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel btns = new JPanel();
        JButton addBtn = new JButton("Add Question");
        JButton delBtn = new JButton("Delete Selected");
        JButton logBtn = new JButton("Logout");
        
        btns.add(addBtn); btns.add(delBtn); btns.add(logBtn);
        add(btns, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> addQuestion());
        delBtn.addActionListener(e -> deleteQuestion());
        logBtn.addActionListener(e -> { new LoginGUI(); dispose(); });

        loadQuestions();
        setVisible(true);
    }

    private JPanel createInputPanel() {
        JPanel main = new JPanel(new BorderLayout());
        main.setBorder(BorderFactory.createTitledBorder("Add New Question"));
        
        JPanel fields = new JPanel(new GridLayout(3, 4, 5, 5));
        category = new JTextField();
        difficulty = new JComboBox<>(new String[]{"Beginner", "Intermediate", "Advanced"});
        correct = new JComboBox<>(new String[]{"A", "B", "C", "D"});
        
        fields.add(new JLabel("Category:")); fields.add(category);
        fields.add(new JLabel("Difficulty:")); fields.add(difficulty);
        fields.add(new JLabel("Option A:")); fields.add(optA = new JTextField());
        fields.add(new JLabel("Option B:")); fields.add(optB = new JTextField());
        fields.add(new JLabel("Option C:")); fields.add(optC = new JTextField());
        fields.add(new JLabel("Option D:")); fields.add(optD = new JTextField());
        fields.add(new JLabel("Correct:")); fields.add(correct);

        question = new JTextArea(3, 20);
        main.add(fields, BorderLayout.CENTER);
        main.add(new JScrollPane(question), BorderLayout.SOUTH);
        return main;
    }

    private void addQuestion() {
        String[] opts = {optA.getText(), optB.getText(), optC.getText(), optD.getText()};
        Question q = new Question(0, category.getText(), (String)difficulty.getSelectedItem(), 
                                 question.getText(), opts, correct.getSelectedIndex()+1);
        db.addQuestion(q);
        loadQuestions();
    }

    private void loadQuestions() {
        model.setRowCount(0);
        for (Question q : db.getAllQuestions()) {
            model.addRow(new Object[]{q.getQuestionId(), q.getCategory(), q.getQuestionText(), q.getCorrectAnswer()});
        }
    }

    private void deleteQuestion() {
        int r = table.getSelectedRow();
        if(r >= 0) { db.deleteQuestion((int)model.getValueAt(r,0)); loadQuestions(); }
    }
}