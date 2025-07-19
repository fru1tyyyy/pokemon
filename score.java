import java.io.*;
import java.util.*;

public class score{
    private static final String FILE_NAME = "scores.txt";
    private List<ScoreEntry> topScores = new ArrayList<>();

    public score(){
        loadScores();
    }

    public void addScore(String name, int score){
        topScores.add(new ScoreEntry(name, score));
        topScores.sort((a, b) -> b.score - a.score); 

        if (topScores.size() > 5){
            topScores = topScores.subList(0, 5); 
        }

        saveScores();
    }

    public void displayTopScores(){
        System.out.println("\nScores:");
        for (int i = 0; i < topScores.size(); i++){
            ScoreEntry entry = topScores.get(i);
            System.out.println((i + 1) + ". " + entry.name + " - " + entry.score);
        }
    }

    private void loadScores(){
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))){
            String line;
            while ((line = br.readLine()) != null){
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    String name = parts[0];
                    int score = Integer.parseInt(parts[1]);
                    topScores.add(new ScoreEntry(name, score));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading scores.");
        }
    }

    private void saveScores(){
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (ScoreEntry entry : topScores) {
                pw.println(entry.name + " = " + entry.score);
            }
        } catch (IOException e) {
            System.out.println("Error saving scores.");
        }
    }

    private static class ScoreEntry{
        String name;
        int score;

        ScoreEntry(String name, int score){
            this.name = name;
            this.score = score;
        }
    }
}
