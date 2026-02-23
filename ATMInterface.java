
import java.util.Scanner;

public class ATMInterface {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double balance = 0;
        int choice;

        do {
            System.out.println("\n--- ATM MENU ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter amount to deposit: ");
                double amount = sc.nextDouble();
                balance += amount;
                System.out.println("Deposit Successful");
            }
            else if (choice == 2) {
                System.out.print("Enter amount to withdraw: ");
                double amount = sc.nextDouble();
                if (amount <= balance) {
                    balance -= amount;
                    System.out.println("Withdraw Successful");
                } else {
                    System.out.println("Insufficient Balance");
                }
            }
            else if (choice == 3) {
                System.out.println("Current Balance: " + balance);
            }

        } while (choice != 4);

        System.out.println("Thank you for using ATM");
    }
}
