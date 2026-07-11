import javax.swing.*;
import java.awt.*;

/**
 * GuessingGameGUI — the graphical front end for the CloudExify Guessing Game.
 * It creates a Game object (see Game.java) and calls its methods; the GUI
 * itself only handles layout, user input, and displaying results.
 */
public class GuessingGameGUI extends JFrame {

    private final Game game;

    private JLabel bestScoreLabel;
    private JLabel attemptsLabel;
    private JLabel messageLabel;
    private JTextField guessField;
    private JButton guessButton;
    private JButton newGameButton;
    private JComboBox<String> difficultyBox;

    private boolean gameActive = false;

    public GuessingGameGUI() {
        game = new Game();
        buildUI();
    }

    private void buildUI() {
        setTitle("CloudExify Guess Game");
        setSize(420, 380);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Color background = new Color(245, 246, 250);
        getContentPane().setBackground(background);
        setLayout(new BorderLayout(10, 10));

        // ---- Top: title + best score ----
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setBorder(BorderFactory.createEmptyBorder(18, 15, 5, 15));
        topPanel.setBackground(background);

        JLabel titleLabel = new JLabel("CLOUDEXIFY GUESS GAME");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        bestScoreLabel = new JLabel(bestScoreText());
        bestScoreLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        bestScoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        bestScoreLabel.setForeground(new Color(90, 90, 90));

        topPanel.add(titleLabel);
        topPanel.add(Box.createVerticalStrut(6));
        topPanel.add(bestScoreLabel);

        // ---- Center: controls ----
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(background);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 6, 8, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        centerPanel.add(new JLabel("Choose difficulty:"), gbc);

        gbc.gridy = 1;
        difficultyBox = new JComboBox<>(new String[]{"Easy (1-50)", "Hard (1-200)"});
        centerPanel.add(difficultyBox, gbc);

        gbc.gridy = 2;
        newGameButton = new JButton("Start New Game");
        newGameButton.addActionListener(e -> startNewGame());
        centerPanel.add(newGameButton, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 3; gbc.gridx = 0;
        guessField = new JTextField(8);
        guessField.setEnabled(false);
        guessField.addActionListener(e -> handleGuess()); // Enter key submits
        centerPanel.add(guessField, gbc);

        gbc.gridx = 1;
        guessButton = new JButton("Guess");
        guessButton.setEnabled(false);
        guessButton.addActionListener(e -> handleGuess());
        centerPanel.add(guessButton, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        attemptsLabel = new JLabel(" ");
        attemptsLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        attemptsLabel.setHorizontalAlignment(SwingConstants.CENTER);
        centerPanel.add(attemptsLabel, gbc);

        gbc.gridy = 5;
        messageLabel = new JLabel("Pick a difficulty and press Start New Game", SwingConstants.CENTER);
        messageLabel.setFont(new Font("SansSerif", Font.BOLD, 15));
        centerPanel.add(messageLabel, gbc);

        add(topPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
    }

    private String bestScoreText() {
        int best = game.getBestScore();
        return (best == Integer.MAX_VALUE)
                ? "Best Score: no wins yet"
                : "Best Score: " + best + " attempts";
    }

    private void startNewGame() {
        int difficulty = (difficultyBox.getSelectedIndex() == 0) ? 1 : 2;
        game.startNewGame(difficulty);
        gameActive = true;

        guessField.setEnabled(true);
        guessButton.setEnabled(true);
        guessField.setText("");
        guessField.requestFocusInWindow();

        attemptsLabel.setText("Attempts: 0");
        messageLabel.setForeground(Color.BLACK);
        messageLabel.setText("Guess a number between 1 and " + game.getRange());
    }

    private void handleGuess() {
        if (!gameActive) {
            return;
        }

        int guess;
        try {
            guess = Integer.parseInt(guessField.getText().trim());
        } catch (NumberFormatException ex) {
            messageLabel.setForeground(Color.RED);
            messageLabel.setText("Please enter a valid whole number!");
            return;
        }

        if (guess < 1 || guess > game.getRange()) {
            messageLabel.setForeground(Color.RED);
            messageLabel.setText("Enter a number between 1 and " + game.getRange());
            return;
        }

        int result = game.checkGuess(guess);
        attemptsLabel.setText("Attempts: " + game.getAttempts());
        guessField.setText("");
        guessField.requestFocusInWindow();

        if (result < 0) {
            messageLabel.setForeground(new Color(200, 120, 0));
            messageLabel.setText("Too LOW! Try again.");
        } else if (result > 0) {
            messageLabel.setForeground(new Color(200, 120, 0));
            messageLabel.setText("Too HIGH! Try again.");
        } else {
            gameActive = false;
            guessField.setEnabled(false);
            guessButton.setEnabled(false);
            bestScoreLabel.setText(bestScoreText());

            messageLabel.setForeground(new Color(0, 150, 0));
            messageLabel.setText("CORRECT! Won in " + game.getAttempts() + " attempts!");

            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "You guessed it in " + game.getAttempts() + " attempts!\nPlay again?",
                    "You Win!",
                    JOptionPane.YES_NO_OPTION
            );
            if (choice == JOptionPane.YES_OPTION) {
                startNewGame();
            } else {
                messageLabel.setText("Thanks for playing!");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GuessingGameGUI gui = new GuessingGameGUI();
            gui.setVisible(true);
        });
    }
}
