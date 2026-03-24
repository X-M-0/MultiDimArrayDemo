import java.util.Scanner;

public class ATMSimulator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double balance = 1000.0;
        int choice;

        do {
            System.out.println("\n===== ATM Simulator =====");
            System.out.println("1. Check balance");
            System.out.println("2. Withdraw money");
            System.out.println("3. Deposit money");
            System.out.println("0. Exit");
            System.out.print("Choose action: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.printf("Current balance: %.1f\n", balance);
                    break;

                case 2:
                    System.out.print("Enter amount: ");
                    double withdrawAmount = scanner.nextDouble();

                    if (withdrawAmount <= 0) {
                        System.out.println("Error: amount must be positive.");
                    } else if (withdrawAmount % 100 != 0) {
                        System.out.println("Error: amount must be multiple of 100.");
                    } else if (withdrawAmount > balance) {
                        System.out.printf("Error: insufficient funds. Available: %.1f\n", balance);
                    } else {
                        balance -= withdrawAmount;
                        System.out.println("Withdraw successful!");
                        System.out.printf("New balance: %.1f\n", balance);
                    }
                    break;

                case 3:
                    System.out.print("Enter amount: ");
                    double depositAmount = scanner.nextDouble();

                    if (depositAmount <= 0) {
                        System.out.println("Error: amount must be positive.");
                    } else if (depositAmount % 100 != 0) {
                        System.out.println("Error: amount must be multiple of 100.");
                    } else {
                        balance += depositAmount;
                        System.out.println("Deposit successful!");
                        System.out.printf("New balance: %.1f\n", balance);
                    }
                    break;

                case 0:
                    System.out.println("Thank you for using ATM. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 0);
        scanner.close();
    }
}
