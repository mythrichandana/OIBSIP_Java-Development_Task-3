import java.util.Scanner;

public class ATMInterface {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String user = "admin";
        int pin = 1234;

        double balance = 10000;
        int choice;

        System.out.println("===== ATM INTERFACE =====");

        System.out.print("Enter User ID: ");
        String u = sc.nextLine();

        System.out.print("Enter PIN: ");
        int p = sc.nextInt();

        if (u.equals(user) && p == pin) {

            do {

                System.out.println("\n1. Check Balance");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Transfer");
                System.out.println("5. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();

                if (choice == 1) {

                    System.out.println("Balance: " + balance);
                }

                else if (choice == 2) {

                    System.out.print("Enter Amount to Deposit: ");
                    double deposit = sc.nextDouble();

                    balance = balance + deposit;

                    System.out.println("Amount Deposited Successfully");
                }

                else if (choice == 3) {

                    System.out.print("Enter Amount to Withdraw: ");
                    double withdraw = sc.nextDouble();

                    if (withdraw <= balance) {

                        balance = balance - withdraw;

                        System.out.println("Please Collect Cash");
                    }

                    else {
                        System.out.println("Insufficient Balance");
                    }
                }

                else if (choice == 4) {

                    System.out.print("Enter Amount to Transfer: ");
                    double transfer = sc.nextDouble();

                    if (transfer <= balance) {

                        balance = balance - transfer;

                        System.out.println("Amount Transferred Successfully");
                    }

                    else {
                        System.out.println("Insufficient Balance");
                    }
                }

                else if (choice == 5) {

                    System.out.println("Thank You");
                }

                else {

                    System.out.println("Invalid Choice");
                }

            } while (choice != 5);

        }

        else {

            System.out.println("Invalid User ID or PIN");
        }

        sc.close();
    }
}