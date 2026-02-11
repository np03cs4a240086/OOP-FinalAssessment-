package Coursework;

import java.util.List;

public class ReportGenerator {
    private DatabaseHandler dbHandler;
    
    public ReportGenerator(DatabaseHandler dbHandler) {
        this.dbHandler = dbHandler;
    }
    
    public String generatePlayerReport(Player player) {
        StringBuilder report = new StringBuilder();
        report.append("=== PLAYER REPORT ===\n\n");
        report.append(player.getFullDetails()).append("\n\n");
        report.append("Short Details: ").append(player.getShortDetails()).append("\n");
        return report.toString();
    }
    
    public String generateStatsReport() {
        List<Player> players = dbHandler.getAllPlayers();
        StringBuilder stats = new StringBuilder();
        
        stats.append("=== STATISTICAL SUMMARY ===\n\n");
        stats.append("Total players: ").append(players.size()).append("\n\n");
        
        if (!players.isEmpty()) {
            Player top = players.get(0);
            for (Player p : players) {
                if (p.getOverallScore() > top.getOverallScore()) {
                    top = p;
                }
            }
            stats.append("Top performer: ").append(top.getName())
                 .append(" (Score: ").append(top.getOverallScore()).append(")\n\n");
            
            int b = 0, i = 0, a = 0;
            for (Player p : players) {
                switch(p.getLevel().toLowerCase()) {
                    case "beginner": b++; break;
                    case "intermediate": i++; break;
                    case "advanced": a++; break;
                }
            }
            
            stats.append("Players by level:\n");
            stats.append("  Beginner: ").append(b).append("\n");
            stats.append("  Intermediate: ").append(i).append("\n");
            stats.append("  Advanced: ").append(a).append("\n");
        }
        
        return stats.toString();
    }
}