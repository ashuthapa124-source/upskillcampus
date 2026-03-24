import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

/**
 * Banking Information System
 * Author: Ashutosh Sharma
 * Internship Project - UpSkillCampus (USC) & UCT
 */

// Transaction class to store transaction details
class Transaction {
    private String type;
    private double amount;
    private double balanceAfter;
    private Date date;

    public Transaction(String type, double amount, double balanceAfter) {
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.date = new Date();
    }

    @Override
    public String toString() {
        return String.format("[%s] %s: Rs %.2f | Balance: Rs %.2f", date, type, amount, balanceAfter);
    }
}

// BankAccount class
class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private double balance;
    private String accountType;
    private List<Transaction> transactions;

    public BankAccount(String accountNumber, String accountHolder, double initialDeposit, String accountType) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialDeposit;
        this.accountType = accountType;
        this.transactions = new ArrayList<>();
        transactions.add(new Transaction("ACCOUNT OPENED / INITIAL DEPOSIT", initialDeposit, balance));
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("  [ERROR] Deposit amount must be greater than zero.");
            return false;
        }
        balance += amount;
        transactions.add(new Transaction("DEPOSIT", amount, balance));
        System.out.printf("  [SUCCESS] Rs %.2f deposited. New Balance: Rs %.2f%n", amount, balance);
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("  [ERROR] Withdrawal amount must be greater than zero.");
            return false;
        }
        if (amount > balance) {
            System.out.println("  [ERROR] Insufficient funds.");
            return false;
        }
        balance -= amount;
        transactions.add(new Transaction("WITHDRAWAL", amount, balance));
        System.out.printf("  [SUCCESS] Rs %.2f withdrawn. New Balance: Rs %.2f%n", amount, balance);
        return true;
    }

    public boolean transfer(BankAccount target, double amount) {
        if (this.withdraw(amount)) {
            target.deposit(amount);
            transactions.add(new Transaction("TRANSFER TO " + target.getAccountNumber(), amount, balance));
            System.out.printf("  [SUCCESS] Rs %.2f transferred to Account %s%n", amount, target.getAccountNumber());
            return true;
        }
        return false;
    }

    public void printStatement() {
        System.out.println("\n  ============================================");
        System.out.println("         ACCOUNT STATEMENT");
        System.out.println("  ============================================");
        System.out.println("  Account Number : " + accountNumber);
        System.out.println("  Account Holder : " + accountHolder);
        System.out.println("  Account Type   : " + accountType);
        System.out.printf("  Current Balance: Rs %.2f%n", balance);
        System.out.println("  --------------------------------------------");
        System.out.println("  TRANSACTION HISTORY:");
        System.out.println("  --------------------------------------------");
        for (Transaction t : transactions) {
            System.out.println("  " + t);
        }
        System.out.println("  ============================================\n");
    }

    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolder() { return accountHolder; }
    public double getBalance() { return balance; }
    public String getAccountType() { return accountType; }
}

// Bank class managing multiple accounts
class Bank {
    private String bankName;
    private List<BankAccount> accounts;

    public Bank(String bankName) {
        this.bankName = bankName;
        this.accounts = new ArrayList<>();
    }

    public BankAccount createAccount(String accountHolder, double initialDeposit, String accountType) {
        String accountNumber = "USC" + String.format("%05d", accounts.size() + 1);
        BankAccount account = new BankAccount(accountNumber, accountHolder, initialDeposit, accountType);
        accounts.add(account);
        System.out.println("\n  [ACCOUNT CREATED]");
        System.out.println("  Account Number : " + accountNumber);
        System.out.println("  Account Holder : " + accountHolder);
        System.out.println("  Account Type   : " + accountType);
        System.out.printf("  Initial Deposit: Rs %.2f%n", initialDeposit);
        return account;
    }

    public BankAccount findAccount(String accountNumber) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber().equals(accountNumber)) {
                return acc;
            }
        }
        return null;
    }

    public void listAccounts() {
        System.out.println("\n  ============================================");
        System.out.println("       " + bankName + " - ALL ACCOUNTS");
        System.out.println("  ============================================");
        if (accounts.isEmpty()) {
            System.out.println("  No accounts found.");
        } else {
            for (BankAccount acc : accounts) {
                System.out.printf("  %s | %-20s | %-10s | Rs %.2f%n",
                        acc.getAccountNumber(), acc.getAccountHolder(),
                        acc.getAccountType(), acc.getBalance());
            }
        }
        System.out.println("  ============================================\n");
    }

    public String getBankName() { return bankName; }
}

// Main class
public class BankingInformationSystem {

    static Scanner scanner = new Scanner(System.in);
    static Bank bank = new Bank("UpSkillCampus Bank");

    public static void main(String[] args) {
        System.out.println("=============================================");
        System.out.println("   BANKING INFORMATION SYSTEM");
        System.out.println("   Author : Ashutosh Sharma");
        System.out.println("   USC & UCT Core Java Internship Project");
        System.out.println("=============================================");

        // Demo: Create sample accounts
        BankAccount acc1 = bank.createAccount("Ashutosh Sharma", 50000, "Savings");
        BankAccount acc2 = bank.createAccount("Priya Verma", 30000, "Current");

        // Demo Transactions
        System.out.println("\n--- Demo Transactions ---");
        acc1.deposit(15000);
        acc1.withdraw(5000);
        acc1.transfer(acc2, 10000);
        acc2.deposit(20000);
        acc2.withdraw(8000);

        // Print Statements
        acc1.printStatement();
        acc2.printStatement();

        // List all accounts
        bank.listAccounts();

        // Interactive Menu
        boolean running = true;
        while (running) {
            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("  1. Create New Account");
            System.out.println("  2. Deposit");
            System.out.println("  3. Withdraw");
            System.out.println("  4. Transfer");
            System.out.println("  5. View Account Statement");
            System.out.println("  6. List All Accounts");
            System.out.println("  7. Exit");
            System.out.print("  Enter your choice: ");

            int choice = -1;
            try { choice = Integer.parseInt(scanner.nextLine().trim()); } catch (Exception e) {}

            switch (choice) {
                case 1 -> {
                    System.out.print("  Enter Name: ");
                    String name = scanner.nextLine();
                    System.out.print("  Enter Initial Deposit (Rs): ");
                    double dep = parseDouble();
                    System.out.print("  Account Type (Savings/Current): ");
                    String type = scanner.nextLine();
                    bank.createAccount(name, dep, type);
                }
                case 2 -> {
                    System.out.print("  Enter Account Number: ");
                    BankAccount acc = bank.findAccount(scanner.nextLine().trim().toUpperCase());
                    if (acc == null) { System.out.println("  [ERROR] Account not found."); break; }
                    System.out.print("  Enter Deposit Amount (Rs): ");
                    acc.deposit(parseDouble());
                }
                case 3 -> {
                    System.out.print("  Enter Account Number: ");
                    BankAccount acc = bank.findAccount(scanner.nextLine().trim().toUpperCase());
                    if (acc == null) { System.out.println("  [ERROR] Account not found."); break; }
                    System.out.print("  Enter Withdrawal Amount (Rs): ");
                    acc.withdraw(parseDouble());
                }
                case 4 -> {
                    System.out.print("  Enter Source Account Number: ");
                    BankAccount from = bank.findAccount(scanner.nextLine().trim().toUpperCase());
                    System.out.print("  Enter Target Account Number: ");
                    BankAccount to = bank.findAccount(scanner.nextLine().trim().toUpperCase());
                    if (from == null || to == null) { System.out.println("  [ERROR] Account(s) not found."); break; }
                    System.out.print("  Enter Transfer Amount (Rs): ");
                    from.transfer(to, parseDouble());
                }
                case 5 -> {
                    System.out.print("  Enter Account Number: ");
                    BankAccount acc = bank.findAccount(scanner.nextLine().trim().toUpperCase());
                    if (acc == null) { System.out.println("  [ERROR] Account not found."); break; }
                    acc.printStatement();
                }
                case 6 -> bank.listAccounts();
                case 7 -> {
                    System.out.println("\n  Thank you for using UpSkillCampus Banking System!");
                    System.out.println("  Goodbye, Ashutosh Sharma!");
                    running = false;
                }
                default -> System.out.println("  [ERROR] Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }

    static double parseDouble() {
        try { return Double.parseDouble(scanner.nextLine().trim()); }
        catch (Exception e) { return 0; }
    }
}
