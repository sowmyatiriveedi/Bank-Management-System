package BankManagementSystem;

import java.util.*;

public class BankApplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean m = true;
        String bankName = sc.nextLine();
        int userId = sc.nextInt();
        sc.nextLine();
        String userName = sc.nextLine();
        long accountNumber = sc.nextLong();
        sc.nextLine();
        String accountType = sc.nextLine();
        double balance = sc.nextDouble();
        double MinimumBalance = sc.nextDouble();
        double amount = sc.nextDouble();
        double am = sc.nextDouble();
        Bank b = new Bank(bankName, userId, userName, accountNumber, accountType, balance, amount, am);
        do {
            System.out.println("1.Diaplay Complete Details");
            System.out.println("2.Deposit Amount");
            System.out.println("3.Withdraw Amount");
            System.out.println("4.Check Balance");
            System.out.println("5.Display Account Summary");
            System.out.println("6.Check Minimum Balance");
            System.out.println("0.Exit");
            System.out.println("Enter your choice:");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    b.displayBankDetails();
                    b.displayUserDetails();
                    b.displayAccountDetails();
                    break;
                case 2:
                    boolean c = b.deposite(amount);
                    if (c) {
                        System.out.println("Amount deposited successfully");
                    } else {
                        System.out.println("Amount not deposited");
                    }
                    break;
                case 3:
                    boolean d = b.withdraw(am);
                    if (d) {
                        System.out.println("Amount withdrawn successfully");
                    } else {
                        System.out.println("Amount not withdrawn");
                    }
                    break;
                case 4:
                    System.out.println("Balance is: " + b.checkBalance());
                    break;
                case 5:
                    System.out.println(b.accountSummary());
                    break;
                case 6:
                    boolean a = b.hasMinimumBalance(MinimumBalance);
                    if (a) {
                        System.out.println("Minimum balance is maintained");
                    } else {
                        System.out.println("Minimum balance is not maintained");
                    }
                    break;
                case 0:
                    System.out.println("Thank you for using our bank services");
                    m = false;
                    break;
                default:
                    System.out.println("Invalid choice");
                    break;
            }
        } while (m);
        sc.close();
    }
}
