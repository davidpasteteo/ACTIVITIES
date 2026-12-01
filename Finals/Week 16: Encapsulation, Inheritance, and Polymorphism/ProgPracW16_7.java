abstract class BankAccount {
    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        }
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit must be a positive amount.");
        }
        balance += amount;
    }

    protected void debit(double amount) {
        if (amount <= 0 || amount > balance) {
            throw new IllegalArgumentException("Invalid amount to deduct.");
        }
        balance -= amount;
    }

    public abstract boolean withdraw(double amount);
}

class SavingsAccount extends BankAccount {
    private double minimumBalance = 500;

    public SavingsAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0 || getBalance() - amount < minimumBalance) {
            return false;
        }
        debit(amount);
        return true;
    }
}

class CheckingAccount extends BankAccount {
    private double withdrawalFee = 20;

    public CheckingAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public boolean withdraw(double amount) {
        double totalCharge = amount + withdrawalFee;
        if (amount <= 0 || getBalance() < totalCharge) {
            return false;
        }
        debit(totalCharge);
        return true;
    }
}

public class BankDemo {
    static String money(double amount) {
        return String.format("%,.2f", amount);
    }

    public static void main(String[] args) {
        try {
            BankAccount[] accounts = {
                new SavingsAccount("SAV-1001", 1000),
                new CheckingAccount("CHK-1001", 1000)
            };

            for (int i = 0; i < accounts.length; i++) {
                boolean firstAccepted = accounts[i].withdraw(400);
                double afterFirst = accounts[i].getBalance();
                boolean secondAccepted = accounts[i].withdraw(200);
                double afterSecond = accounts[i].getBalance();

                String name = accounts[i].getClass().getSimpleName().replace("Account", "");
                String firstNote = firstAccepted ? "" : " (rejected)";
                String secondNote = secondAccepted ? "" : " (rejected)";

                System.out.println(name + ": PHP " + money(afterFirst) + " after the first attempt" + firstNote
                        + " | PHP " + money(afterSecond) + " after the second" + secondNote);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
