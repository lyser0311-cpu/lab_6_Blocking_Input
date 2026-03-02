
import java.util.Scanner;

public class CtoFConverter {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        double celsius = 0.0;
        String trash;
        boolean done = false;

        do {
            System.out.print("Enter temperature in Celsius: ");
            if (in.hasNextDouble()) {
                celsius = in.nextDouble();
                in.nextLine(); // clear newline
                done = true;
            } else {
                trash = in.nextLine(); // consume bad input
                System.out.println("\nYou entered: " + trash);
                System.out.println("Please enter a numeric value for Celsius.\n");
            }
        } while (!done);

        double fahrenheit = celsius * 9.0 / 5.0 + 32.0;
        System.out.printf("%.2f °C = %.2f °F%n", celsius, fahrenheit);

        in.close();
    }
}
