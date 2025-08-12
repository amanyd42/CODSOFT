import java.util.Random;
import java.util.Scanner;

public class NumberGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        boolean playAgain = true;
        int totalScore = 0;

        System.out.println("=== Welcome to the Number Guessing Game ===");

        while (playAgain) {
            int numberToGuess = rand.nextInt(100) + 1; // 1..100
            int attempts = 0;
            int maxAttempts = 5;
            boolean guessed = false;

            System.out.println("\nGuess a number between 1 and 100. You have " + maxAttempts + " attempts.");

            while (attempts < maxAttempts) {
                System.out.print("Enter your guess: ");
                if (!sc.hasNextInt()) {
                    System.out.println("Please enter a valid integer.");
                    sc.next(); // discard invalid token
                    continue;
                }
                int guess = sc.nextInt();
                sc.nextLine(); // consume newline
                attempts++;

                if (guess == numberToGuess) {
                    System.out.println("Correct! You guessed the number in " + attempts + " attempts.");
                    totalScore += (maxAttempts - attempts + 1) * 10; // score reward
                    guessed = true;
                    break;
                } else if (guess < numberToGuess) {
                    System.out.println("Too low!");
                } else {
                    System.out.println("Too high!");
                }
            }

            if (!guessed) {
                System.out.println("Out of attempts! The number was: " + numberToGuess);
            }

            System.out.println("Your current score: " + totalScore);
            System.out.print("Play again? (yes/no): ");
            String reply = sc.nextLine().trim().toLowerCase();
            playAgain = reply.equals("yes") || reply.equals("y");
        }

        System.out.println("Thanks for playing! Final Score: " + totalScore);
        sc.close();
    }
}

