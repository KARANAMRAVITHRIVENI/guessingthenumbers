import java.util.Random;
import java.util.Scanner;

class  Guessingnumbers{
    public static void main(String[] args) {

        try (Scanner reader = new Scanner(System.in)) {

            String play = "yes";

            while (play.equalsIgnoreCase("yes")) {

                Random rand = new Random();
                int randNum = rand.nextInt(100) + 1;
                int guess = -1;
                int tries = 0;

                while (guess != randNum) {

                    System.out.print("Guess a number between 1 and 100: ");
                    guess = reader.nextInt();
                    tries++;

                    if (guess < randNum) {
                        System.out.println("Your guess is too low, try again.");
                    }
                    else if (guess > randNum) {
                        System.out.println("Your guess is too high, try again.");
                    }
                    else {
                        System.out.println(" Correct! You guessed the number.");
                        System.out.println("Total tries: " + tries);
                    }
                }

                System.out.print("Do you want to play again? (yes/no): ");
                play = reader.next();
            }

            System.out.println("Thanks for playing!");
        }
    }
}