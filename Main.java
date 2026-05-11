import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Expense> expensesList = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        System.out.println(" Personal Finance Tracker");

        while (true) {
            System.out.println("\n1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Exit");
            System.out.println("Choose an option");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.print("Enter description: ");
                String desc = scanner.nextLine();
                System.out.print("Enter amount: ");
                double price = scanner.nextDouble();

                Expense newExpense = new Expense(desc, price);
                expensesList.add(newExpense);
                System.out.println("Added successfully!");

            } else if (choice == 2) {
                System.out.println("\n--- Your Expenses List ---");
                double total = 0;

                for (Expense e : expensesList) {
                    System.out.println("_ " + e.getDescription() + ": $" + e.getAmount());
                    total += e.getAmount();
                }

                 System.out.println("___________________");
                System.out.println("Total Expenses: $" + total);
            } else if (choice == 3) {
                System.out.println("Goodbye !");
                break;
            } else {
                System.out.println("Invalid option, try again.");
            }
        }
    }
}