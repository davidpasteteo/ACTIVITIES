import java.util.Scanner;

public class OOPR_MidtermLabActivity6 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the OOP Banking System");
        double openingBalance = readNonNegativeBalance(scanner);

        SavingsAccount savingsAccount = new SavingsAccount("SAV-1001", openingBalance);
        CheckingAccount checkingAccount = new CheckingAccount("CHK-1001", openingBalance);
        Account selectedAccount = savingsAccount;

        printAccountSummary(selectedAccount);

        boolean running = true;
        while (running) {
            showMenu();
            System.out.print("Choice: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1": {
                    double amount = readPositiveAmount(scanner, "Amount to withdraw: ");
                    if (amount > 0) {
                        selectedAccount.withdraw(amount);
                    }
                    break;
                }
                case "2": {
                    double amount = readPositiveAmount(scanner, "Amount to deposit: ");
                    if (amount > 0) {
                        selectedAccount.deposit(amount);
                    }
                    break;
                }
                case "3":
                    printAccountSummary(selectedAccount);
                    break;
                case "4":
                    if (selectedAccount == savingsAccount) {
                        selectedAccount = checkingAccount;
                    } else {
                        selectedAccount = savingsAccount;
                    }
                    printAccountSummary(selectedAccount);
                    break;
                case "5":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number from 1 to 5.");
                    break;
            }
        }

        System.out.println("Thank you for using the system!");
        scanner.close();
    }

    public static void showMenu() {
        System.out.println();
        System.out.println("1 Withdraw  2 Deposit  3 Show balance  4 Switch account  5 Exit");
    }

    public static double readNonNegativeBalance(Scanner scanner) {
        while (true) {
            System.out.print("Opening balance: ");
            String text = scanner.nextLine().trim().replace(",", "");
            try {
                double value = Double.parseDouble(text);
                if (isValidNumber(value) && value >= 0) {
                    return value;
                }
                System.out.println("The opening balance must be zero or more.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    public static double readPositiveAmount(Scanner scanner, String prompt) {
        System.out.print(prompt);
        String text = scanner.nextLine().trim().replace(",", "");
        try {
            double value = Double.parseDouble(text);
            if (isValidNumber(value) && value > 0) {
                return value;
            }
            System.out.println("The amount must be greater than zero.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
        }
        return -1;
    }

    public static void printAccountSummary(Account account) {
        System.out.println("Current account: " + account.getAccountType()
                + " (" + account.getAccountNumber() + ") | Balance: "
                + Account.formatMoney(account.getBalance()));
    }

    private static boolean isValidNumber(double value) {
        return !Double.isNaN(value) && !Double.isInfinite(value);
    }
}

abstract class Account {
    public static final String PESO = "\u20B1";

    private String accountNumber;
    private double balance;

    public Account(String accountNumber, double openingBalance) {
        if (openingBalance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        }
        this.accountNumber = accountNumber;
        this.balance = openingBalance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit rejected: the amount must be greater than zero.");
            return false;
        }
        balance = balance + amount;
        System.out.println("New " + getAccountType() + " balance: " + formatMoney(balance));
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal rejected: the amount must be greater than zero.");
            return false;
        }

        double fee = calculateWithdrawalFee();
        double totalNeeded = amount + fee;

        if (totalNeeded > balance) {
            System.out.println("Insufficient funds: " + formatMoney(amount) + " + "
                    + formatMoney(fee) + " fee = " + formatMoney(totalNeeded)
                    + ", but your balance is " + formatMoney(balance) + ". No fee was charged.");
            return false;
        }

        balance = balance - totalNeeded;
        System.out.println("Withdrawal fee: " + formatMoney(fee) + " | New "
                + getAccountType() + " balance: " + formatMoney(balance));
        return true;
    }

    public abstract double calculateWithdrawalFee();

    public abstract String getAccountType();

    public static String formatMoney(double amount) {
        return PESO + String.format("%.2f", amount);
    }
}

class SavingsAccount extends Account {

    public SavingsAccount(String accountNumber, double openingBalance) {
        super(accountNumber, openingBalance);
    }

    @Override
    public double calculateWithdrawalFee() {
        return 0;
    }

    @Override
    public String getAccountType() {
        return "Savings";
    }
}

class CheckingAccount extends Account {

    public CheckingAccount(String accountNumber, double openingBalance) {
        super(accountNumber, openingBalance);
    }

    @Override
    public double calculateWithdrawalFee() {
        return 10;
    }

    @Override
    public String getAccountType() {
        return "Checking";
    }
}
