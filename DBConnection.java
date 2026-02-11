package Coursework;

import java.sql.*;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/";
    private static final String DB_NAME = "quizDB";
    private static final String USER = "root";
    private static final String PASSWORD = "";
    
    private static Connection connection = null;
    
    public static Connection getConnection() {
        if (connection == null) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                
                Connection tempConn = DriverManager.getConnection(URL, USER, PASSWORD);
                createDatabase(tempConn);
                tempConn.close();
                
                connection = DriverManager.getConnection(URL + DB_NAME, USER, PASSWORD);
                createTables(connection);
                System.out.println("Database connected successfully!");
            } catch (Exception e) {
                System.err.println("Database error: " + e.getMessage());
            }
        }
        return connection;
    }
    
    private static void createDatabase(Connection conn) throws SQLException {
        var stmt = conn.createStatement();
        String sql = "CREATE DATABASE IF NOT EXISTS " + DB_NAME;
        stmt.executeUpdate(sql);
        stmt.close();
    }
    
    private static void createTables(Connection conn) throws SQLException {
        var stmt = conn.createStatement();
        
        // Players table
        String playersTable = """
            CREATE TABLE IF NOT EXISTS Players (
                player_id INT PRIMARY KEY AUTO_INCREMENT,
                name VARCHAR(100) NOT NULL,
                level ENUM('Beginner', 'Intermediate', 'Advanced') NOT NULL,
                country VARCHAR(50),
                age INT,
                total_score DOUBLE DEFAULT 0
            )
        """;
        
        // Questions table
        String questionsTable = """
            CREATE TABLE IF NOT EXISTS Questions (
                question_id INT PRIMARY KEY AUTO_INCREMENT,
                category VARCHAR(50),
                difficulty ENUM('Beginner', 'Intermediate', 'Advanced') NOT NULL,
                question_text TEXT NOT NULL,
                option1 VARCHAR(200) NOT NULL,
                option2 VARCHAR(200) NOT NULL,
                option3 VARCHAR(200) NOT NULL,
                option4 VARCHAR(200) NOT NULL,
                correct_answer INT NOT NULL CHECK (correct_answer BETWEEN 1 AND 4)
            )
        """;
        
        // Results table
        String resultsTable = """
            CREATE TABLE IF NOT EXISTS QuizResults (
                result_id INT PRIMARY KEY AUTO_INCREMENT,
                player_id INT,
                quiz_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                score INT,
                difficulty VARCHAR(20),
                FOREIGN KEY (player_id) REFERENCES Players(player_id)
            )
        """;
        
        stmt.executeUpdate(playersTable);
        stmt.executeUpdate(questionsTable);
        stmt.executeUpdate(resultsTable);
        
        stmt.close();
    }
    
    public static void closeConnection() {
        try {
            if (connection != null) connection.close();
        } catch (SQLException e) {
            System.err.println("Error closing connection: " + e.getMessage());
        }
    }
}