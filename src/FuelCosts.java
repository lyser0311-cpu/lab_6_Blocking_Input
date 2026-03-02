import java.util.Scanner;

public class FuelCosts {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        double gallons = 0.0;
        double mpg = 0.0;
        double pricePerGallon = 0.0;
        String trash;
        boolean done;

        // gallons
        done = false;
        do {
            System.out.print("Enter gallons of gas in the tank: ");
            if (in.hasNextDouble()) {
                gallons = in.nextDouble();
                in.nextLine();
                if (gallons >= 0) done = true;
                else System.out.println("Gallons cannot be negative.\n");
            } else {
                trash = in.nextLine();
                System.out.println("\nYou entered: " + trash);
                System.out.println("Please enter a valid number for gallons.\n");
            }
        } while (!done);

        // mpg
        done = false;
        do {
            System.out.print("Enter fuel efficiency (miles per gallon): ");
            if (in.hasNextDouble()) {
                mpg = in.nextDouble();
                in.nextLine();
                if (mpg > 0) done = true;
                else System.out.println("MPG must be greater than zero.\n");
            } else {
                trash = in.nextLine();
                System.out.println("\nYou entered: " + trash);
                System.out.println("Please enter a valid number for MPG.\n");
            }
        } while (!done);

        // price per gallon
        done = false;
        do {
            System.out.print("Enter price of gas per gallon: ");
            if (in.hasNextDouble()) {
                pricePerGallon = in.nextDouble();
                in.nextLine();
                if (pricePerGallon >= 0) done = true;
                else System.out.println("Price cannot be negative.\n");
            } else {
                trash = in.nextLine();
                System.out.println("\nYou entered: " + trash);
                System.out.println("Please enter a valid price.\n");
            }
        } while (!done);

        double costFor100 = (100.0 / mpg) * pricePerGallon;
        double range = gallons * mpg;

        System.out.printf("Cost to drive 100 miles: $%.2f%n", costFor100);
        System.out.printf("Range with a full tank: %.2f miles%n", range);

        in.close();
    }
}