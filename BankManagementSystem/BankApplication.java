package BankManagementSystem;

import java.util.*;

public class BankApplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String bankName = sc.nextLine();
        int userId = sc.nextInt();
        sc.nextLine();
        String userName = sc.nextLine();
        long accountNumber = sc.nextLong();
        sc.nextLine();
        String accountType = sc.nextLine();
        double balance = sc.nextDouble();
        double MinimumBalance = sc.nextDouble();
        Bank b = new Bank(bankName, userId, userName, accountNumber, accountType, balance);
        b.displayBankDetails();
        b.displayUserDetails();
        b.displayAccountDetails();
        System.out.println(b.accountSummary());
        boolean a = b.hasMinimumBalance(MinimumBalance);
        if (a) {
            System.out.println("Minimum balance is maintained");
        } else {
            System.out.println("Minimum balance is not maintained");
        }
        sc.close();
    }
}
