package BankManagementSystem;

import java.util.*;

public class BankApplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int noOfAccounts = sc.nextInt();
        sc.nextLine();
        Bank[] b = new Bank[noOfAccounts];
        for (int i = 0; i < b.length; i++) {
            // boolean m = true;
            String bankName = sc.nextLine();
            int userId = sc.nextInt();
            sc.nextLine();
            String userName = sc.nextLine();
            long accountNumber = sc.nextLong();
            sc.nextLine();
            String accountType = sc.nextLine();
            double balance = sc.nextDouble();
            sc.nextLine();
            // double MinimumBalance = sc.nextDouble();
            // double amount = sc.nextDouble();
            // double am = sc.nextDouble();
            b[i] = new Bank(bankName, userId, userName, accountNumber, accountType, balance);
        }

        boolean m = true;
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
                    System.out.println("enter the account number:");
                    long searchAccountNumber = sc.nextLong();
                    Bank selectedAccount = null;
                    for (int j = 0; j < b.length; j++) {
                        if (b[j].matchAccountNumber(searchAccountNumber)) {
                            selectedAccount = b[j];
                            break;
                        }
                    }
                    if (selectedAccount == null) {
                        System.out.println("Account not found");
                        break;
                    } else {
                        selectedAccount.displayCompleteDetails();
                        break;
                    }
                case 2:
                    System.out.println("enter the account number:");
                    searchAccountNumber = sc.nextLong();
                    selectedAccount = null;
                    for (int j = 0; j < b.length; j++) {
                        if (b[j].matchAccountNumber(searchAccountNumber)) {
                            selectedAccount = b[j];
                            break;
                        }
                    }
                    if (selectedAccount == null) {
                        System.out.println("Account not found");
                        break;
                    } else {
                        double amount = sc.nextDouble();
                        boolean c = selectedAccount.deposite(amount);
                        if (c) {
                            System.out.println("Amount deposited successfully");
                        } else {
                            System.out.println("Amount not deposited");
                        }
                    }
                    break;
                case 3:
                    System.out.println("enter the account number:");
                    searchAccountNumber = sc.nextLong();
                    selectedAccount = null;
                    for (int j = 0; j < b.length; j++) {
                        if (b[j].matchAccountNumber(searchAccountNumber)) {
                            selectedAccount = b[j];
                            break;
                        }
                    }
                    if (selectedAccount == null) {
                        System.out.println("Account not found");
                        break;
                    } else {
                        double am = sc.nextDouble();
                        boolean d = selectedAccount.withdraw(am);
                        if (d) {
                            System.out.println("Amount withdrawn successfully");
                        } else {
                            System.out.println("Amount not withdrawn");
                        }
                    }
                    break;
                case 4:
                    System.out.println("enter the account number:");
                    searchAccountNumber = sc.nextLong();
                    selectedAccount = null;
                    for (int j = 0; j < b.length; j++) {
                        if (b[j].matchAccountNumber(searchAccountNumber)) {
                            selectedAccount = b[j];
                            break;
                        }
                    }
                    if (selectedAccount == null) {
                        System.out.println("Account not found");
                        break;
                    }
                    System.out.println("Balance is: " + selectedAccount.checkBalance());
                    break;
                case 5:
                    System.out.println("enter the account number:");
                    searchAccountNumber = sc.nextLong();
                    selectedAccount = null;
                    for (int j = 0; j < b.length; j++) {
                        if (b[j].matchAccountNumber(searchAccountNumber)) {
                            selectedAccount = b[j];
                            break;
                        }
                    }
                    if (selectedAccount == null) {
                        System.out.println("Account not found");
                        break;
                    }
                    System.out.println(selectedAccount.accountSummary());
                    break;
                case 6:
                    System.out.println("enter the account number:");
                    searchAccountNumber = sc.nextLong();
                    selectedAccount = null;
                    for (int j = 0; j < b.length; j++) {
                        if (b[j].matchAccountNumber(searchAccountNumber)) {
                            selectedAccount = b[j];
                            break;
                        }
                    }
                    if (selectedAccount == null) {
                        System.out.println("Account not found");
                        break;
                    }
                    double MinimumBalance = sc.nextDouble();
                    boolean a = selectedAccount.hasMinimumBalance(MinimumBalance);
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
