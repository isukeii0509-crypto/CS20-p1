package mastery;

import java.util.Scanner;
import java.text.NumberFormat;

public class Food {
    private double price;
    private double fat;
    private double carbs;
    private double fiber;

    public Food(double p, double f, double c, double fib) {
        price = p;
        fat = f;
        carbs = c;
        fiber = fib;
    }

    public double getPrice() {
        return price;
    }

    public double getFat() {
        return fat;
    }

    public double getCarbs() {
        return carbs;
    }

    public double getFiber() {
        return fiber;
    }

    public String toString() {
        return "Each item has " + fat + "g of fat, " + carbs +
               "g of carbs, and " + fiber + "g of fiber.";
    }

    public static void main(String[] args) {
        Food hamburger = new Food(1.85, 9, 33, 1);
        Food salad = new Food(2.00, 1, 11, 5);
        Food fries = new Food(1.30, 11, 36, 4);
        Food soda = new Food(0.95, 0, 38, 0);

        Scanner input = new Scanner(System.in);
        NumberFormat money = NumberFormat.getCurrencyInstance();
        double total = 0;

        System.out.print("Enter number of hamburgers: ");
        int numBurgers = input.nextInt();
        System.out.println(hamburger);
        total += numBurgers * hamburger.getPrice();

        System.out.print("\nEnter number of salads: ");
        int numSalads = input.nextInt();
        System.out.println(salad);
        total += numSalads * salad.getPrice();

        System.out.print("\nEnter number of french fries: ");
        int numFries = input.nextInt();
        System.out.println(fries);
        total += numFries * fries.getPrice();

        System.out.print("\nEnter number of sodas: ");
        int numSodas = input.nextInt();
        System.out.println(soda);
        total += numSodas * soda.getPrice();
        // Jack Nguyen 

        System.out.println("\nYour order comes to: " + money.format(total));
        input.close();
    }
}