import java.util.Random;
import java.util.Scanner;

public class Game {

    private int secretNumber;
    private int attempts;

    private Scanner input;
    private Random random;

    
    public Game() {
        input = new Scanner(System.in);
        random = new Random();
    }

    
    public void play() {

        System.out.println("========================");
        System.out.println("   NUMBER GUESS GAME");
        System.out.println("========================");

       
        System.out.println("1. Easy");
        System.out.println("2. Hard");
        System.out.print("Choose Difficulty: ");

        int choice = input.nextInt();

        int range;

        if (choice == 1) {
            range = 50;
        } else {
            range = 200;
        }

        
        secretNumber = random.nextInt(range) + 1;

        attempts = 0;

        boolean guessed = false;

        while (!guessed) {

            System.out.print("Guess Number (1-" + range + "): ");
            int guess = input.nextInt();

            attempts++;

            if (guess < secretNumber) {
                System.out.println("Too LOW!");
            }
            else if (guess > secretNumber) {
                System.out.println("Too HIGH!");
            }
            else {
                System.out.println("Correct!");
                System.out.println("Attempts = " + attempts);
                guessed = true;
            }
        }
    }

    
    public static void main(String[] args) {

        Game game = new Game();

        Scanner input = new Scanner(System.in);

        boolean playMore = true;

        while (playMore) {

            game = new Game();

            game.play();

            System.out.print("Play Again? (y/n): ");
            String answer = input.next();

            if (answer.equalsIgnoreCase("y")) {
                playMore = true;
            } else {
                playMore = false;
            }
        }

        System.out.println("Thank You!");

        input.close();
    }
}