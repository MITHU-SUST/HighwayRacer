import java.io.*;

public class HighScore {

    private static final String HIGH_SCORE_FILE = "highscore.txt";
    private int highScore = 0;

    public HighScore() {
        loadHighScore();
    }

    private void loadHighScore() {
        try {
            File file = new File(HIGH_SCORE_FILE);

            if (file.exists()) {
                BufferedReader reader = new BufferedReader(new FileReader(file));
                String line = reader.readLine();
                reader.close();

                if (line != null) {
                    highScore = Integer.parseInt(line.trim());
                }
            }
        } catch (IOException | NumberFormatException e) {
            highScore = 0;
        }
    }

    private void saveHighScore() {
        try {
            FileWriter writer = new FileWriter(HIGH_SCORE_FILE);
            writer.write(String.valueOf(highScore));
            writer.close();
        } catch (IOException e) {
        }
    }

    public boolean updateHighScore(int currentScore) {
        if (currentScore > highScore) {
            highScore = currentScore;
            saveHighScore();
            return true;
        }
        return false;
    }

    public int getHighScore() {
        return highScore;
    }

    public void setHighScore(int score) {
        highScore = score;
        saveHighScore();
    }
}