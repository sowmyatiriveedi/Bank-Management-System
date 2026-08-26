package BankManagementSystem;

public class Bank {
    String bankName;
    int userId;
    String userName;
    long accountNumber;
    String accountType;
    double balance;

    public Bank(String bankName, int userId, String userName, long accountNumber, String accountType, double balance) {
        this.bankName = bankName;
        this.userId = userId;
        this.userName = userName;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
    }

    void displayBankDetails() {
        System.out.println("Bank Name: " + bankName);
    }

    void displayUserDetails() {
        System.out.println("User Id: " + userId);
        System.out.println("User Name: " + userName);
    }

    void displayAccountDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: " + balance);
    }

    String accountSummary() {
        String accountSummary = "Bank Name: " + bankName + "\nUser Name: " + userName + "\nAccount Number: "
                + accountNumber + "\nAccount Type: " + accountType + "\nBalance: " + balance;
        return accountSummary;
    }

    boolean hasMinimumBalance(double MinimumBalance) {
        boolean r = balance >= MinimumBalance;
        return r;
    }

    boolean deposite(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            return true;
        } else {
            return false;
        }
    }

    boolean withdraw(double am) {
        if (am > 0 && balance > am) {
            balance = balance - am;
            return true;
        } else {
            return false;
        }
    }

    double checkBalance() {
        return balance;
    }

    boolean matchAccountNumber(long searchAccountNumber) {
        if (this.accountNumber == searchAccountNumber) {
            return true;
        } else {
            return false;
        }
    }

    void displayCompleteDetails() {
        displayBankDetails();
        displayUserDetails();
        displayAccountDetails();
    }

}
