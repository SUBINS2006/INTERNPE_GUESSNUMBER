import java.util.Random;
import java.util.Scanner;

public class GuessNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();

        int lower = 1;
        int upper = 100;
        int secret = rnd.nextInt(upper - lower + 1) + lower;
        int attempts = 0;
        System.out.println("Welcome to \"Guess the Number\"!");
        System.out.println("I'm thinking of a number between " + lower + " and " + upper + ".");
        System.out.println("Try to guess it. Type 'exit' to quit.");

        while (true) {
            System.out.print("Enter your guess: ");
            String line = sc.nextLine().trim();
            if (line.equalsIgnoreCase("exit")) {
                System.out.println("Goodbye! The number was " + secret + ".");
                break;
            }

            int guess;
            try {
                guess = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer or 'exit'.");
                continue;
            }

            attempts++;
            if (guess < secret) {
                System.out.println("Too low. Try again.");
            } else if (guess > secret) {
                System.out.println("Too high. Try again.");
            } else {
                System.out.println("🎉 Correct! You guessed the number " + secret + " in " + attempts + " attempts.");
                System.out.print("Play again? (y/n): ");
                String again = sc.nextLine().trim();
                if (again.equalsIgnoreCase("y") || again.equalsIgnoreCase("yes")) {
                    secret = rnd.nextInt(upper - lower + 1) + lower;
                    attempts = 0;
                    System.out.println("New number generated between " + lower + " and " + upper + ".");
                } else {
                    System.out.println("Thanks for playing — bye!");
                    break;
                }
            }
        }

        sc.close();
    }
}
