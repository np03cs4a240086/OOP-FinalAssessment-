package Coursework;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginGUI extends JFrame {
    private JTextField nameField, countryField;
    private JComboBox<String> levelCombo;
    private JSpinner ageSpinner;
    private DatabaseHandler dbHandler;

    public LoginGUI() {
        dbHandler = new DatabaseHandler();
        setupGUI();
    }

    private void setupGUI() {
        setTitle("Quiz System - Portal");
        setSize(450, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(245, 245, 250));
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Header
        JLabel header = new JLabel("Welcome to QuizMaster", JLabel.CENTER);
        header.setFont(new Font("SansSerif", Font.BOLD, 22));
        header.setForeground(new Color(40, 50, 80));
        gbc.gridwidth = 2; gbc.gridy = 0;
        mainPanel.add(header, gbc);

        // Input Fields
        gbc.gridwidth = 1;
        addField(mainPanel, "Name:", nameField = new JTextField(15), 1, gbc);
        
        levelCombo = new JComboBox<>(new String[]{"Beginner", "Intermediate", "Advanced"});
        addField(mainPanel, "Level:", levelCombo, 2, gbc);
        
        addField(mainPanel, "Country:", countryField = new JTextField(15), 3, gbc);
        
        ageSpinner = new JSpinner(new SpinnerNumberModel(18, 10, 100, 1));
        addField(mainPanel, "Age:", ageSpinner, 4, gbc);

        // Buttons
        JPanel btnPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        btnPanel.setOpaque(false);
        JButton regBtn = new JButton("Register");
        JButton logBtn = new JButton("Login");
        btnPanel.add(regBtn);
        btnPanel.add(logBtn);
        
        gbc.gridy = 5; gbc.gridx = 0; gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 8, 5, 8);
        mainPanel.add(btnPanel, gbc);

        JButton adminBtn = new JButton("Admin Access");
        adminBtn.setBackground(new Color(220, 220, 225));
        gbc.gridy = 6;
        mainPanel.add(adminBtn, gbc);

        regBtn.addActionListener(e -> registerPlayer());
        logBtn.addActionListener(e -> loginPlayer());
        adminBtn.addActionListener(e -> openAdminLogin());

        add(mainPanel);
        setVisible(true);
    }

    private void addField(JPanel p, String label, JComponent comp, int y, GridBagConstraints gbc) {
        gbc.gridy = y; gbc.gridx = 0; p.add(new JLabel(label), gbc);
        gbc.gridx = 1; p.add(comp, gbc);
    }

    private void registerPlayer() {
        String name = nameField.getText().trim();
        String level = (String) levelCombo.getSelectedItem();
        String country = countryField.getText().trim();
        int age = (int) ageSpinner.getValue();
        if (name.isEmpty() || country.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Fields cannot be empty!");
            return;
        }
        Player existing = dbHandler.getPlayerByName(name);
        if (existing != null) {
            JOptionPane.showMessageDialog(this, "Name exists! Login instead.");
            return;
        }
        Player newPlayer = new Player(name, level, country, age);
        if (dbHandler.addPlayer(newPlayer)) {
            openHomePage(newPlayer);
        }
    }

    private void loginPlayer() {
        String name = nameField.getText().trim();
        Player p = dbHandler.getPlayerByName(name);
        if (p != null) openHomePage(p);
        else JOptionPane.showMessageDialog(this, "Player not found!");
    }

    private void openHomePage(Player p) {
        new HomePageGUI(p, dbHandler);
        dispose();
    }

    private void openAdminLogin() {
        String pw = JOptionPane.showInputDialog(this, "Admin Password:");
        if ("admin123".equals(pw)) { new AdminGUI(dbHandler); dispose(); }
    }
}