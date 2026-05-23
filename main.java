import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    static ArrayList<Expense> expenses = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    static String fileName = "expenses.txt";

    public static void main(String[] args) {
        loadExpensesFromFile();

        int choice = 0;

        System.out.println("Welcome to the Expense Tracker!");

        while (choice != 5) {
            showMenu();

            try {
                choice = scanner.nextInt();
                scanner.nextLine();

                if (choice == 1) {
                    addExpense();
                } else if (choice == 2) {
                    viewExpenses();
                } else if (choice == 3) {
                    viewTotal();
                } else if (choice == 4) {
                    viewByCategory();
                } else if (choice == 5) {
                    saveExpensesToFile();
                    System.out.println("Expenses saved. Goodbye!");
                } else {
                    System.out.println("Invalid choice. Please choose a number from 1 to 5.");
                }

            } catch (Exception e) {
                System.out.println("Please enter a valid number.");
                scanner.nextLine();
            }
        }
    }

    public static void showMenu() {
        System.out.println();
        System.out.println("Please choose an option:");
        System.out.println("1. Add Expense");
        System.out.println("2. View All Expenses");
        System.out.println("3. View Total Spending");
        System.out.println("4. View Expenses by Category");
        System.out.println("5. Save and Exit");
        System.out.print("Enter your choice: ");
    }

    public static void addExpense() {
        try {
            System.out.print("Enter the expense amount: ");
            double amount = scanner.nextDouble();
            scanner.nextLine();

            System.out.print("Enter the category: ");
            String category = scanner.nextLine();

            System.out.print("Enter a short description: ");
            String description = scanner.nextLine();

            Expense newExpense = new Expense(amount, category, description);
            expenses.add(newExpense);

            System.out.println("Expense added successfully.");

        } catch (Exception e) {
            System.out.println("Invalid amount. Please try again.");
            scanner.nextLine();
        }
    }

    public static void viewExpenses() {
        if (expenses.size() == 0) {
            System.out.println("No expenses have been added yet.");
        } else {
            System.out.println();
            System.out.println("All Expenses:");

            for (Expense expense : expenses) {
                System.out.println(expense);
            }
        }
    }

    public static void viewTotal() {
        double total = 0;

        for (Expense expense : expenses) {
            total += expense.getAmount();
        }

        System.out.println("Total spent: $" + total);
    }

    public static void viewByCategory() {
        if (expenses.size() == 0) {
            System.out.println("No expenses have been added yet.");
            return;
        }

        System.out.print("Enter the category you want to search for: ");
        String searchCategory = scanner.nextLine();

        boolean found = false;

        System.out.println();
        System.out.println("Expenses in category: " + searchCategory);

        for (Expense expense : expenses) {
            if (expense.getCategory().equalsIgnoreCase(searchCategory)) {
                System.out.println(expense);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No expenses found in this category.");
        }
    }

    public static void saveExpensesToFile() {
        try {
            FileWriter writer = new FileWriter(fileName);

            for (Expense expense : expenses) {
                writer.write(expense.toFileString() + "\n");
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("There was an error saving the expenses.");
        }
    }

    public static void loadExpensesFromFile() {
        try {
            File file = new File(fileName);
            Scanner fileScanner = new Scanner(file);

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] parts = line.split("\\|");

                if (parts.length == 3) {
                    double amount = Double.parseDouble(parts[0]);
                    String category = parts[1];
                    String description = parts[2];

                    Expense expense = new Expense(amount, category, description);
                    expenses.add(expense);
                }
            }

            fileScanner.close();

        } catch (Exception e) {
            // If the file does not exist yet, the program will still work.
        }
    }
}