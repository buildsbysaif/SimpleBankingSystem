import java.util.Scanner;

public class BankingSystem {

    // This variable holds the current balance in the bank account
    private static double balance = 0.0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        System.out.println("Welcome to Simple Banking System");

        // This loop is to show menu and take user input 
        while (!exit) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Transfer");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    deposit(scanner);
                    break;
                case 2:
                    withdraw(scanner);
                    break;
                case 3:
                    transfer(scanner);
                    break;
                case 4:
                    checkBalance();
                    break;
                case 5:
                    exit = true;
                    System.out.println("Thank you for banking with us. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

        scanner.close();
    }

    // Add money to balance
    public static void deposit(Scanner scanner) {
        System.out.print("Enter amount to deposit: ");
        double amount = scanner.nextDouble();

        if (amount > 0) {
            balance += amount;
            System.out.println("You successfully deposited: " + amount);
        } else {
            System.out.println("Invalid amount. Please enter a positive number.");
        }
    }

    //withdraw money from the account
    public static void withdraw(Scanner scanner) {
        System.out.print("Enter amount to withdraw: ");
        double amount = scanner.nextDouble();

        if (amount > 0) {
            if (amount <= balance) {
                balance -= amount;
                System.out.println("You successfully withdrew: " + amount);
            } else {
                System.out.println("Insufficient funds. Your balance is: " + balance);
            }
        } else {
            System.out.println("Invalid amount. Please enter a positive number.");
        }
    }

    // transfer money to another account (simulation)
    public static void transfer(Scanner scanner) {
        System.out.print("Enter amount to transfer: ");
        double amount = scanner.nextDouble();

        if (amount > 0) {
            if (amount <= balance) {
                System.out.print("Enter recipient account number: ");
                scanner.nextLine();  // consume leftover newline
                String recipient = scanner.nextLine();

                balance -= amount;
                System.out.println("Successfully transferred " + amount + " to account " + recipient);
            } else {
                System.out.println("Insufficient funds. Your balance is: " + balance);
            }
        } else {
            System.out.println("Invalid amount. Please enter a positive number.");
        }
    }

    // display the current balance
    public static void checkBalance() {
        System.out.println("Your current balance is: " + balance);
    }
}
