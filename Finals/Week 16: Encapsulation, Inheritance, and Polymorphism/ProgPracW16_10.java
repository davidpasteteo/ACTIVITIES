abstract class UtilityAccount {
    private String accountNumber;
    private String accountHolder;

    public UtilityAccount(String accountNumber, String accountHolder) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    protected static String plain(double value) {
        if (value == Math.floor(value)) {
            return String.valueOf((int) value);
        }
        return String.format("%.2f", value);
    }

    public abstract double calculateBill();
}

class ElectricityAccount extends UtilityAccount {
    private double usage;
    private double firstBlockKwh = 100;
    private double firstBlockRate = 10;
    private double extraRate = 15;

    public ElectricityAccount(String accountNumber, String accountHolder, double usage) {
        super(accountNumber, accountHolder);
        setUsage(usage);
    }

    public double getUsage() {
        return usage;
    }

    public void setUsage(double usage) {
        if (usage < 0) {
            throw new IllegalArgumentException("Electricity usage cannot be negative.");
        }
        this.usage = usage;
    }

    @Override
    public double calculateBill() {
        if (usage <= firstBlockKwh) {
            return usage * firstBlockRate;
        }
        return firstBlockKwh * firstBlockRate + (usage - firstBlockKwh) * extraRate;
    }

    @Override
    public String toString() {
        return "Electricity (" + plain(usage) + " kWh)";
    }
}

class WaterAccount extends UtilityAccount {
    private double usage;
    private double firstBlockCubicMeters = 10;
    private double firstBlockRate = 20;
    private double extraRate = 35;

    public WaterAccount(String accountNumber, String accountHolder, double usage) {
        super(accountNumber, accountHolder);
        setUsage(usage);
    }

    public double getUsage() {
        return usage;
    }

    public void setUsage(double usage) {
        if (usage < 0) {
            throw new IllegalArgumentException("Water usage cannot be negative.");
        }
        this.usage = usage;
    }

    @Override
    public double calculateBill() {
        if (usage <= firstBlockCubicMeters) {
            return usage * firstBlockRate;
        }
        return firstBlockCubicMeters * firstBlockRate + (usage - firstBlockCubicMeters) * extraRate;
    }

    @Override
    public String toString() {
        return "Water (" + plain(usage) + " m³)";
    }
}

class InternetAccount extends UtilityAccount {
    private double usage;
    private double basePrice = 999;
    private double includedGb = 100;
    private double extraRate = 10;

    public InternetAccount(String accountNumber, String accountHolder, double usage) {
        super(accountNumber, accountHolder);
        setUsage(usage);
    }

    public double getUsage() {
        return usage;
    }

    public void setUsage(double usage) {
        if (usage < 0) {
            throw new IllegalArgumentException("Internet usage cannot be negative.");
        }
        this.usage = usage;
    }

    @Override
    public double calculateBill() {
        if (usage <= includedGb) {
            return basePrice;
        }
        return basePrice + (usage - includedGb) * extraRate;
    }

    @Override
    public String toString() {
        return "Internet (" + plain(usage) + " GB)";
    }
}

public class UtilityBillingDemo {
    static String money(double amount) {
        return String.format("%,.2f", amount);
    }

    static void printEntries(String[] entries) {
        for (int i = 0; i < entries.length; i++) {
            System.out.print(entries[i]);
            if (i % 2 == 1 || i == entries.length - 1) {
                System.out.println();
            } else {
                System.out.print(" | ");
            }
        }
    }

    public static void main(String[] args) {
        try {
            UtilityAccount[] accounts = {
                new ElectricityAccount("EL-101", "Science Building", 120),
                new WaterAccount("WA-201", "Dormitory", 15),
                new InternetAccount("IN-301", "Library", 120)
            };

            String[] entries = new String[accounts.length + 1];
            double highestBill = -1;
            String highestName = "";

            for (int i = 0; i < accounts.length; i++) {
                double bill = accounts[i].calculateBill();
                entries[i] = accounts[i] + ": PHP " + money(bill);
                if (bill > highestBill) {
                    highestBill = bill;
                    highestName = accounts[i].getClass().getSimpleName().replace("Account", "");
                }
            }
            entries[accounts.length] = "Highest bill: " + highestName + ", PHP " + money(highestBill);

            printEntries(entries);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
