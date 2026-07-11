# CloudExify Guess Game (GUI Edition)

A Java Swing version of the Month 1 Number Guessing Game project.
Instead of a console app using `Scanner`, this version uses a `JFrame`-based
graphical interface with text fields, buttons, and dialogs.

## Files
- `Game.java` — the `Game` class: holds all game logic (secret number,
  attempts, best-score persistence). Has no knowledge of the GUI.
- `GuessingGameGUI.java` — the `GuessingGameGUI` class: a `JFrame` that
  creates a `Game` object and drives it based on button clicks / text input.
- `bestscore.txt` — sample best-score file (created/updated automatically
  after your first win).

## How to Compile & Run

```
javac Game.java GuessingGameGUI.java
java GuessingGameGUI
```

A window will open. Steps:
1. Pick **Easy (1-50)** or **Hard (1-200)** from the dropdown.
2. Click **Start New Game**.
3. Type a guess into the text field and press **Enter** or click **Guess**.
4. The label below tells you **Too LOW / Too HIGH / CORRECT**.
5. On a correct guess, a dialog pops up with your attempt count and asks if
   you want to play again.
6. Your best (lowest) attempt count is saved to `bestscore.txt` and shown at
   the top of the window every time you beat it.

## Key Java Concepts Used
| Concept | Where |
|---|---|
| Classes & objects | `Game` is the blueprint; `GuessingGameGUI` creates a `Game` object |
| Encapsulation (`private` fields) | `Game`'s fields are private, accessed via getter methods |
| File I/O (`BufferedReader`/`FileWriter`) | `loadBestScore()` / `saveBestScore()` in `Game.java` |
| `Random` | Generating the secret number |
| Swing GUI (`JFrame`, `JButton`, `JTextField`, `JComboBox`, `JOptionPane`) | `GuessingGameGUI.java` |
| Event-driven programming (`ActionListener` / lambdas) | Button clicks and Enter-key submission |

## Notes
- Input validation is built in: non-numeric input or a number outside the
  chosen range shows a red error message instead of crashing.
- `bestscore.txt` is created automatically the first time you win; the one
  included here is just a sample.
