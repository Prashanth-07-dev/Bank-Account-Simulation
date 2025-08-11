import java.util.ArrayList; 
import java.util.Scanner;  

class BankAccount {
    private String accountHolderName;
    private String accountNumber;
    private double balance;

    private ArrayList<String> transactionHistory;

    public BankAccount(String name, String number, double openingBalance) {
        accountHolderName = name;
        accountNumber = number;
        balance = openingBalance;
        transactionHistory = new ArrayList<>();
        transactionHistory.add("Account opened with balance: " + openingBalance);
    }

    public void deposit(double amount) {
        if (amount > 0) { 
            balance += amount;
            transactionHistory.add("Deposited: " + amount + " | New Balance: " + balance);
            System.out.println("✅ Deposit successful!");
        } else {
            System.out.println("❌ Deposit amount must be greater than 0.");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Withdrawal amount must be greater than 0.");
        } else if (amount > balance) {
            System.out.println("❌ Not enough balance.");
        } else {
            balance -= amount;
            transactionHistory.add("Withdrew: " + amount + " | New Balance: " + balance);
            System.out.println("✅ Withdrawal successful!");
        }
    }

    public void checkBalance() {
        System.out.println("💰 Current Balance: " + balance);
    }

    public void showTransactionHistory() {
        System.out.println("\n📜 Transaction History:");
        for (String transaction : transactionHistory) {
            System.out.println(transaction);
        }
    }
}

public class BankSimulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 

        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Account Number: ");
        String accNum = sc.nextLine();

        System.out.print("Enter Opening Balance: ");
        double openingBalance = sc.nextDouble();

        BankAccount account = new BankAccount(name, accNum, openingBalance);

        int choice;
        do {
            System.out.println("\n=== Bank Menu ===");
            System.out.println("1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Check Balance");
            System.out.println("4. View Transaction History");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double depositAmt = sc.nextDouble();
                    account.deposit(depositAmt);
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmt = sc.nextDouble();
                    account.withdraw(withdrawAmt);
                    break;
                case 3:
                    account.checkBalance();
                    break;
                case 4:
                    account.showTransactionHistory();
                    break;
                case 5:
                    System.out.println("👋 Thank you for using our bank system!");
                    break;
                default:
                    System.out.println("❌ Invalid choice. Please try again.");
            }
        } while (choice != 5); // Repeat until user chooses Exit

        sc.close(); 
    }
}
