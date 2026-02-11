package Coursework;

public class Player {
    private int playerId;
    private String name;
    private String level;
    private String country;
    private int age;
    private int totalScore;
    
    public Player(int playerId, String name, String level, String country, int age, int totalScore) {
        this.playerId = playerId;
        this.name = name;
        this.level = level;
        this.country = country;
        this.age = age;
        this.totalScore = totalScore;
    }
    
    public Player(String name, String level, String country, int age) {
        this(0, name, level, country, age, 0);
    }
    
    public int getPlayerId() { return playerId; }
    public void setPlayerId(int playerId) { this.playerId = playerId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }
    
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
    
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    
    public double getOverallScore() {
        double baseScore = totalScore;
        switch(level.toLowerCase()) {
            case "beginner": return baseScore * 1.0;
            case "intermediate": return baseScore * 1.2;
            case "advanced": return baseScore * 1.5;
            default: return baseScore;
        }
    }
    
    public int getTotalScore() { return totalScore; }
    public void setTotalScore(int totalScore) { this.totalScore = totalScore; }
    
    public String getFullDetails() {
        return String.format(
            "Player ID: %d, Name: %s, Level: %s, Country: %s, Age: %d\n" +
            "%s is a %s from %s, aged %d and has an overall score of %.1f.",
            playerId, name, level, country, age, name, level, country, age, getOverallScore()
        );
    }
    
    public String getShortDetails() {
        String[] names = name.split(" ");
        StringBuilder initials = new StringBuilder();
        for (String n : names) {
            if (!n.isEmpty()) initials.append(n.charAt(0));
        }
        return String.format("CN %d (%s) has overall score %.1f", 
            playerId, initials.toString().toUpperCase(), getOverallScore());
    }
    
    public void updateScore(int quizScore) {
        this.totalScore += quizScore;
    }
    
    @Override
    public String toString() {
        return getShortDetails();
    }
}