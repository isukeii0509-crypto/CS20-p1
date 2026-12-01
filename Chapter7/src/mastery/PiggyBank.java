package mastery;

import java.util.Scanner;
import java.text.NumberFormat;

public class PiggyBank {
	private int pennies;
	private int nickels;
	private int dimes;
	private int quarters;

	public PiggyBank() {
		pennies = 0;
		nickels = 0;
		dimes = 0;
		quarters = 0;
	}

	public void addPennies(int num) {
		pennies += num;
	}

	public void addNickels(int num) {
		nickels += num;
	}

	public void addDimes(int num) {
		dimes += num;
	}

	public void addQuarters(int num) {
		quarters += num;
	}

	public void removeCoins() {
		pennies = 0;
		nickels = 0;
		dimes = 0;
		quarters = 0;
	}

	public double getTotal() {
		return (pennies * 0.01) + (nickels * 0.05) + (dimes * 0.10) + (quarters * 0.25);
	}

	public String toString() {
		return "Pennies: " + pennies + ", Nickels: " + nickels + ", Dimes: " + dimes + ", Quarters: " + quarters;
	}

	public static void main(String[] args) {
		PiggyBank bank = new PiggyBank();
		Scanner input = new Scanner(System.in);
		NumberFormat money = NumberFormat.getCurrencyInstance();
		int choice;

		System.out.println("=== PIGGY BANK MENU ===");
		System.out.println("1. Show total in bank");
		System.out.println("2. Add a penny");
		System.out.println("3. Add a nickel");
		System.out.println("4. Add a dime");
		System.out.println("5. Add a quarter");
		System.out.println("6. Take money out of bank");
		System.out.println("7. Show menu again");
		System.out.println("0. Quit");

		do {
			System.out.print("\nEnter choice (7 for menu, 0 to quit): ");
			choice = input.nextInt();

			if (choice == 1) {
				System.out.println("-> Total in bank: " + money.format(bank.getTotal()));
			} else if (choice == 2) {
				bank.addPennies(1);
				System.out.println("-> Added a penny.");
			} else if (choice == 3) {
				bank.addNickels(1);
				System.out.println("-> Added a nickel.");
			} else if (choice == 4) {
				bank.addDimes(1);
				System.out.println("-> Added a dime.");
			} else if (choice == 5) {
				bank.addQuarters(1);
				System.out.println("-> Added a quarter.");
			} else if (choice == 6) {
				bank.removeCoins();
				System.out.println("-> All coins removed.");
			} else if (choice == 7) {
				System.out.println("\n1. Show total  2. Penny  3. Nickel  4. Dime  5. Quarter  6. Empty  0. Quit");
			} else if (choice != 0) {
				System.out.println("-> Invalid choice. Try again.");
			}
		} while (choice != 0);
// Jack Nguyen
		System.out.println("Goodbye!");
		input.close();
	}
}