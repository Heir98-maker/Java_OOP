package banking;
import java.util.Scanner;

public class BankAccount {
    String accountNumber;
    String accountHolder;
    String accountType;
    int balance;

    BankAccount(String accountNumber, String accountHolder, String accountType, int balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.accountType = accountType;
        this.balance = balance;
    }


    int deposit (Scanner scanner) {
        System.out.println("Enter the amount you wish to deposit: ");
        int amount = scanner.nextInt();
        scanner.nextLine();
        if (amount <= 0) {
            System.out.println("Kindly enter a valid amount to deposit.");
            return balance;
        } else {
            balance += amount;
            System.out.println("Your new balance is: " + balance);
            return balance; 
        }  
        
    }

    int withdraw (Scanner scanner) {
        System.out.println("Enter amount to withdraw: ");
        int amount = scanner.nextInt();
        scanner.nextLine();
        scanner.nextLine();
        if (amount > balance ) {
            System.out.println("Insufficient balance. Kindly input a lower amount or deposit first.");
            return balance;
        } else if(amount <=0){
            System.out.println("Kindly enter a valid amount to withdraw.");
            return balance;
        }
            else {
            balance -= amount;
            System.out.println("Your new balance is: " + balance);
            return balance;
        }
        
    }

    void displayAccountDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: " + balance);
    }


    
}
