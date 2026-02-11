package Coursework;

public class Question {
    private int questionId;
    private String category;
    private String difficulty;
    private String questionText;
    private String[] options;
    private int correctAnswer;
    
    public Question(int questionId, String category, String difficulty, 
                   String questionText, String[] options, int correctAnswer) {
        this.questionId = questionId;
        this.category = category;
        this.difficulty = difficulty;
        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }
    
    public int getQuestionId() { return questionId; }
    public String getCategory() { return category; }
    public String getDifficulty() { return difficulty; }
    public String getQuestionText() { return questionText; }
    public String[] getOptions() { return options; }
    public int getCorrectAnswer() { return correctAnswer; }
    
    public boolean isCorrect(int answer) {
        return answer == correctAnswer;
    }
    
    public String getCorrectAnswerText() {
        return options[correctAnswer - 1];
    }
}