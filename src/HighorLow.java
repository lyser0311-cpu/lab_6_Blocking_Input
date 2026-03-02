import java.util.Random;
import java.util.Scanner;

public class HighorLow {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random gen = new Random();

        int secret = gen.nextInt(10) + 1; // 1..10 inclusive
        int guess = 0;
        String trash;
        boolean done = false;

        do {
            System.out.print("Guess the number (1 to 10): ");
            if (in.hasNextInt()) {
                guess = in.nextInt();
                in.nextLine();
                if (guess >= 1 && guess <= 10) {
                    done = true;
                } else {
                    System.out.println("Your guess must be between 1 and 10.\n");
                }
            } else {
                trash = in.nextLine();
                System.out.println("\nYou entered: " + trash);
                System.out.println("Please enter an integer between 1 and 10.\n");
            }
        } while (!done);

        System.out.println("The number was: " + secret);
        if (guess < secret) {
            System.out.println("Your guess was LOW.");
        } else if (guess > secret) {
            System.out.println("Your guess was HIGH.");
        } else {
            System.out.println("On the money!");
        }

        in.close();
    }
}