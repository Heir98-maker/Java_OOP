package banking;

import java.util.Scanner;

public class Main1 {
    
    public static void main(String[] args) {
        System.out.println("Welcome to the Banking System");
        BankAccount acc1 = new BankAccount("AC1127864439", "Arnold Kibe", "Current", 12000);
        BankAccount acc2 = new BankAccount("AC2315489893", "John Notdoe", "Savings", 13700);
        BankAccount acc3 = new BankAccount("AC6438576758", "Jane Njeri", "Time deposit", 14500);

        System.out.println("Select an account to perform operations: ");
        System.out.println("1. Account 1");
        System.out.println("2. Account 2");
        System.out.println("3. Account 3");

        BankAccount selectedAccount;
        Scanner scanner = new Scanner(System.in);
        int choice = scanner.nextInt();
        scanner.nextLine();
        int selection;
        switch (choice) {
            case 1:
                System.out.println("You have selected Account 1. Kindly choose an operation: ");
                selectedAccount = acc1;
                break;
            case 2:
                System.out.println("You have selected Account 2. Kindly choose an operation: ");
                selectedAccount = acc2;
                break;
            case 3:
                System.out.println("You have selected Account 3. Kindly choose an operation: ");
                selectedAccount = acc3;
                break;
            default:
                System.out.println("Invalid choice. Please select a valid account.");
                scanner.close();
                return;
        }


        System.out.println("1. Display Account Details");
        System.out.println("2. Deposit");  
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
        selection = scanner.nextInt();
        
        switch (selection){
            case 1:
                selectedAccount.displayAccountDetails();
                return;
            case 2:
                selectedAccount.deposit(scanner);
                return;
            case 3:
                selectedAccount.withdraw(scanner);
                return;
            case 4:
                System.out.println("Exiting...");
                break;
            default:
                System.out.println("Invalid selection. Please choose a valid operation.");
                scanner.close();
                return;
        }
    
         
        
    }
}

