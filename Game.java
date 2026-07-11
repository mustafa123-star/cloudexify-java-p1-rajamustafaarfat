import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

/**
 * Game is the blueprint for a single guessing-game session.
 * It has no knowledge of the GUI at all — it just tracks the
 * secret number, the attempt count, and the persisted best score.
 * The GUI class creates a Game object and calls its methods.
 */
public class Game {

    private static final String SCORE_FILE = "bestscore.txt";

    private int secretNumber;
    private int attempts;
    private int bestScore;
    private int range;
    private final Random random;

    public Game() {
        random = new Random();
        bestScore = loadBestScore();
    }

    /**
     * Starts a fresh round.
     * @param difficulty 1 = Easy (1-50), anything else = Hard (1-200)
     */
    public void startNewGame(int difficulty) {
        range = (difficulty == 1) ? 50 : 200;
        secretNumber = random.nextInt(range) + 1;
        attempts = 0;
    }

    /**
     * Checks a guess against the secret number.
     * @return -1 if the guess is too low, 1 if too high, 0 if correct
     */
    public int checkGuess(int guess) {
        attempts++;

        if (guess < secretNumber) {
            return -1;
        }
        if (guess > secretNumber) {
            return 1;
        }

        // Correct guess
        if (attempts < bestScore) {
            bestScore = attempts;
            saveBestScore();
        }
        return 0;
    }

    public int getRange() {
        return range;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getBestScore() {
        return bestScore;
    }

    private int loadBestScore() {
        try (BufferedReader reader = new BufferedReader(new FileReader(SCORE_FILE))) {
            String line = reader.readLine();
            if (line != null && !line.trim().isEmpty()) {
                return Integer.parseInt(line.trim());
            }
        } catch (IOException | NumberFormatException e) {
            // File doesn't exist yet, or is empty/corrupt — treat as "no score yet"
        }
        return Integer.MAX_VALUE;
    }

    private void saveBestScore() {
        try (FileWriter writer = new FileWriter(SCORE_FILE)) {
            writer.write(String.valueOf(attempts));
        } catch (IOException e) {
            System.out.println("Error saving score: " + e.getMessage());
        }
    }
}
