import java.util.Scanner;

public class ATM {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Multiple users data
        int[] userNumbers = {1001, 1002, 1003};
        int[] pins = {1234, 2345, 3456};
        double[] balances = {5000, 7000, 10000};

        // Take login input
        System.out.print("Enter User Number: ");
        int enteredUser = sc.nextInt();

        System.out.print("Enter ATM PIN: ");
        int enteredPin = sc.nextInt();

        int userIndex = -1;

        // Check user number and PIN
        for (int i = 0; i < userNumbers.length; i++) {
            if (userNumbers[i] == enteredUser && pins[i] == enteredPin) {
                userIndex = i;
                break;
            }
        }

        // If login successful
        if (userIndex != -1) {

            int choice;

            do {
                System.out.println("\n----- ATM MENU -----");
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Exit");
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.println("Current Balance: ₹" + balances[userIndex]);
                        break;

                    case 2:
                        System.out.print("Enter amount to deposit: ₹");
                        double deposit = sc.nextDouble();
                        if (deposit > 0) {
                            balances[userIndex] += deposit;
                            System.out.println("Deposit successful!");
                            System.out.println("Updated Balance: ₹" + balances[userIndex]);
                        } else {
                            System.out.println("Invalid amount!");
                        }
                        break;

                    case 3:
                        System.out.print("Enter amount to withdraw: ₹");
                        double withdraw = sc.nextDouble();
                        if (withdraw > 0 && withdraw <= balances[userIndex]) {
                            balances[userIndex] -= withdraw;
                            System.out.println("Please collect your cash.");
                            System.out.println("Remaining Balance: ₹" + balances[userIndex]);
                        } else {
                            System.out.println("Insufficient balance!");
                        }
                        break;

                    case 4:
                        System.out.println("Logout successful. Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } while (choice != 4);

        } else {
            System.out.println("Invalid User Number or PIN!");
        }

        sc.close();
    }
}
