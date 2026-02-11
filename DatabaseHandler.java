package Coursework;

	import java.sql.*;
	import java.util.ArrayList;
	import java.util.List;

	public class DatabaseHandler {
	    private Connection connection;
	    
	    public DatabaseHandler() {
	        connection = DBConnection.getConnection();
	    }
	    
	    // Player CRUD
	    public boolean addPlayer(Player player) {
	        String sql = "INSERT INTO Players (name, level, country, age, total_score) VALUES (?, ?, ?, ?, ?)";
	        try (PreparedStatement pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
	            pstmt.setString(1, player.getName());
	            pstmt.setString(2, player.getLevel());
	            pstmt.setString(3, player.getCountry());
	            pstmt.setInt(4, player.getAge());
	            pstmt.setInt(5, player.getTotalScore());
	            
	            int rows = pstmt.executeUpdate();
	            if (rows > 0) {
	                ResultSet rs = pstmt.getGeneratedKeys();
	                if (rs.next()) {
	                    player.setPlayerId(rs.getInt(1));
	                }
	                return true;
	            }
	        } catch (SQLException e) {
	            System.err.println("Error adding player: " + e.getMessage());
	        }
	        return false;
	    }
	    
	    public Player getPlayerByName(String name) {
	        String sql = "SELECT * FROM Players WHERE name = ?";
	        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
	            pstmt.setString(1, name);
	            ResultSet rs = pstmt.executeQuery();
	            
	            if (rs.next()) {
	                return new Player(
	                    rs.getInt("player_id"),
	                    rs.getString("name"),
	                    rs.getString("level"),
	                    rs.getString("country"),
	                    rs.getInt("age"),
	                    rs.getInt("total_score")
	                );
	            }
	        } catch (SQLException e) {
	            System.err.println("Error getting player: " + e.getMessage());
	        }
	        return null;
	    }
	    
	    public List<Player> getAllPlayers() {
	        List<Player> players = new ArrayList<>();
	        String sql = "SELECT * FROM Players ORDER BY total_score DESC";
	        
	        try (Statement stmt = connection.createStatement();
	             ResultSet rs = stmt.executeQuery(sql)) {
	            
	            while (rs.next()) {
	                Player player = new Player(
	                    rs.getInt("player_id"),
	                    rs.getString("name"),
	                    rs.getString("level"),
	                    rs.getString("country"),
	                    rs.getInt("age"),
	                    rs.getInt("total_score")
	                );
	                players.add(player);
	            }
	        } catch (SQLException e) {
	            System.err.println("Error getting all players: " + e.getMessage());
	        }
	        return players;
	    }
	    
	    public void updatePlayerScore(int playerId, int newScore) {
	        String sql = "UPDATE Players SET total_score = ? WHERE player_id = ?";
	        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
	            pstmt.setInt(1, newScore);
	            pstmt.setInt(2, playerId);
	            pstmt.executeUpdate();
	        } catch (SQLException e) {
	            System.err.println("Error updating score: " + e.getMessage());
	        }
	    }
	    
	    public void addQuizResult(int playerId, int score, String difficulty) {
	        String sql = "INSERT INTO QuizResults (player_id, score, difficulty) VALUES (?, ?, ?)";
	        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
	            pstmt.setInt(1, playerId);
	            pstmt.setInt(2, score);
	            pstmt.setString(3, difficulty);
	            pstmt.executeUpdate();
	        } catch (SQLException e) {
	            System.err.println("Error adding quiz result: " + e.getMessage());
	        }
	    }
	    
	    // Question CRUD - FIXED to ensure only one correct answer
	    public List<Question> getQuestionsByDifficulty(String difficulty) {
	        List<Question> questions = new ArrayList<>();
	        String sql = "SELECT * FROM Questions WHERE difficulty = ?";
	        
	        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
	            pstmt.setString(1, difficulty);
	            ResultSet rs = pstmt.executeQuery();
	            
	            while (rs.next()) {
	                String[] options = {
	                    rs.getString("option1"),
	                    rs.getString("option2"),
	                    rs.getString("option3"),
	                    rs.getString("option4")
	                };
	                
	                Question question = new Question(
	                    rs.getInt("question_id"),
	                    rs.getString("category"),
	                    rs.getString("difficulty"),
	                    rs.getString("question_text"),
	                    options,
	                    rs.getInt("correct_answer")
	                );
	                questions.add(question);
	            }
	        } catch (SQLException e) {
	            System.err.println("Error getting questions: " + e.getMessage());
	        }
	        return questions;
	    }
	    
	    public List<Question> getAllQuestions() {
	        List<Question> questions = new ArrayList<>();
	        String sql = "SELECT * FROM Questions ORDER BY difficulty, question_id";
	        
	        try (Statement stmt = connection.createStatement();
	             ResultSet rs = stmt.executeQuery(sql)) {
	            
	            while (rs.next()) {
	                String[] options = {
	                    rs.getString("option1"),
	                    rs.getString("option2"),
	                    rs.getString("option3"),
	                    rs.getString("option4")
	                };
	                
	                Question question = new Question(
	                    rs.getInt("question_id"),
	                    rs.getString("category"),
	                    rs.getString("difficulty"),
	                    rs.getString("question_text"),
	                    options,
	                    rs.getInt("correct_answer")
	                );
	                questions.add(question);
	            }
	        } catch (SQLException e) {
	            System.err.println("Error getting all questions: " + e.getMessage());
	        }
	        return questions;
	    }
	    
	    public Question getQuestionById(int id) {
	        String sql = "SELECT * FROM Questions WHERE question_id = ?";
	        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
	            pstmt.setInt(1, id);
	            ResultSet rs = pstmt.executeQuery();
	            
	            if (rs.next()) {
	                String[] options = {
	                    rs.getString("option1"),
	                    rs.getString("option2"),
	                    rs.getString("option3"),
	                    rs.getString("option4")
	                };
	                
	                return new Question(
	                    rs.getInt("question_id"),
	                    rs.getString("category"),
	                    rs.getString("difficulty"),
	                    rs.getString("question_text"),
	                    options,
	                    rs.getInt("correct_answer")
	                );
	            }
	        } catch (SQLException e) {
	            System.err.println("Error getting question by ID: " + e.getMessage());
	        }
	        return null;
	    }
	    
	    public void addQuestion(Question question) {
	        // Validate correct answer is between 1-4
	        if (question.getCorrectAnswer() < 1 || question.getCorrectAnswer() > 4) {
	            System.err.println("Error: Correct answer must be between 1-4");
	            return;
	        }
	        
	        String sql = "INSERT INTO Questions (category, difficulty, question_text, option1, option2, option3, option4, correct_answer) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
	        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
	            pstmt.setString(1, question.getCategory());
	            pstmt.setString(2, question.getDifficulty());
	            pstmt.setString(3, question.getQuestionText());
	            String[] options = question.getOptions();
	            for (int i = 0; i < 4; i++) {
	                pstmt.setString(i + 4, options[i]);
	            }
	            pstmt.setInt(8, question.getCorrectAnswer());
	            pstmt.executeUpdate();
	        } catch (SQLException e) {
	            System.err.println("Error adding question: " + e.getMessage());
	        }
	    }
	    
	    public void updateQuestion(Question question) {
	        // Validate correct answer is between 1-4
	        if (question.getCorrectAnswer() < 1 || question.getCorrectAnswer() > 4) {
	            System.err.println("Error: Correct answer must be between 1-4");
	            return;
	        }
	        
	        String sql = "UPDATE Questions SET category = ?, difficulty = ?, question_text = ?, option1 = ?, option2 = ?, option3 = ?, option4 = ?, correct_answer = ? WHERE question_id = ?";
	        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
	            pstmt.setString(1, question.getCategory());
	            pstmt.setString(2, question.getDifficulty());
	            pstmt.setString(3, question.getQuestionText());
	            String[] options = question.getOptions();
	            for (int i = 0; i < 4; i++) {
	                pstmt.setString(i + 4, options[i]);
	            }
	            pstmt.setInt(8, question.getCorrectAnswer());
	            pstmt.setInt(9, question.getQuestionId());
	            pstmt.executeUpdate();
	        } catch (SQLException e) {
	            System.err.println("Error updating question: " + e.getMessage());
	        }
	    }
	    
	    public void deleteQuestion(int questionId) {
	        String sql = "DELETE FROM Questions WHERE question_id = ?";
	        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
	            pstmt.setInt(1, questionId);
	            pstmt.executeUpdate();
	        } catch (SQLException e) {
	            System.err.println("Error deleting question: " + e.getMessage());
	        }
	    }
	    
	    public List<Object[]> getTopScores(String difficulty) {
	        List<Object[]> topScores = new ArrayList<>();
	        String sql = "SELECT p.name, MAX(qr.score) as high_score FROM Players p " +
	                    "JOIN QuizResults qr ON p.player_id = qr.player_id " +
	                    "WHERE qr.difficulty = ? GROUP BY p.player_id ORDER BY high_score DESC LIMIT 10";
	        
	        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
	            pstmt.setString(1, difficulty);
	            ResultSet rs = pstmt.executeQuery();
	            
	            while (rs.next()) {
	                Object[] row = {rs.getString("name"), rs.getInt("high_score")};
	                topScores.add(row);
	            }
	        } catch (SQLException e) {
	            System.err.println("Error getting top scores: " + e.getMessage());
	        }
	        return topScores;
	    }
	    
	    // NEW: Get question count by difficulty
	    public int getQuestionCountByDifficulty(String difficulty) {
	        String sql = "SELECT COUNT(*) FROM Questions WHERE difficulty = ?";
	        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
	            pstmt.setString(1, difficulty);
	            ResultSet rs = pstmt.executeQuery();
	            if (rs.next()) {
	                return rs.getInt(1);
	            }
	        } catch (SQLException e) {
	            System.err.println("Error getting question count: " + e.getMessage());
	        }
	        return 0;
	    }
	}