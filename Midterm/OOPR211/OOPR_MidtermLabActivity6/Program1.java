import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Program1 {

    static double readAmount(Scanner sc) {
        System.out.print("Amount: ");
        return Double.parseDouble(sc.nextLine().trim());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TransactionLog log = new TransactionLog("transactions.txt");
        BankAccount account = null;

        System.out.println("Welcome!");
        while (account == null) {
            System.out.print("Enter your balance: ");
            try {
                double startingBalance = Double.parseDouble(sc.nextLine().trim());
                account = new BankAccount(startingBalance);
                log.save("Starting balance: " + startingBalance);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter numbers only.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        boolean running = true;
        while (running) {
            System.out.println("------------------------------------------------------");
            System.out.println("Select an option:");
            System.out.println("1. Withdraw Amount");
            System.out.println("2. Deposit Amount");
            System.out.println("3. Exit");
            System.out.println("------------------------------------------------------");
            System.out.print("Choice: ");
            String choice = sc.nextLine().trim();

            if (choice.equals("1")) {
                System.out.println("How much amount you want to withdraw from your account?");
                try {
                    double amount = readAmount(sc);
                    account.withdraw(amount);
                    log.save("Withdrew: " + amount + " | New balance: " + account.getBalance());
                    System.out.println("Your new balance is: " + account.getBalance());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid amount. Please enter numbers only.");
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            } else if (choice.equals("2")) {
                System.out.println("How much amount you want to deposit in your account?");
                try {
                    double amount = readAmount(sc);
                    account.deposit(amount);
                    log.save("Deposited: " + amount + " | New balance: " + account.getBalance());
                    System.out.println("Your new balance is: " + account.getBalance());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid amount. Please enter numbers only.");
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            } else if (choice.equals("3")) {
                running = false;
            } else {
                System.out.println("Invalid option. Please choose 1, 2 or 3.");
            }
        }

        log.save("Final balance: " + account.getBalance());
        System.out.println("Thank you for using the system!");
    }
}

class BankAccount {
    private double balance;

    public BankAccount(double startingBalance) {
        if (startingBalance < 0) {
            throw new IllegalArgumentException("Starting balance cannot be negative.");
        }
        balance = startingBalance;
    }

    public double getBalance() {
        return balance;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance.");
        }
        balance = balance - amount;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
        balance = balance + amount;
    }
}

class TransactionLog {
    private String fileName;

    public TransactionLog(String fileName) {
        this.fileName = fileName;
    }

    public void save(String message) {
        try (FileWriter writer = new FileWriter(fileName, true)) {
            writer.write(message + System.lineSeparator());
        } catch (IOException e) {
            System.out.println("Could not write to the file: " + e.getMessage());
        }
    }
}
