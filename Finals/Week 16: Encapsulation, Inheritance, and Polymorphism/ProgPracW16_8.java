import java.util.ArrayList;

abstract class LibraryItem {
    private String itemId;
    private String title;
    private int daysOverdue;

    public LibraryItem(String itemId, String title, int daysOverdue) {
        this.itemId = itemId;
        this.title = title;
        setDaysOverdue(daysOverdue);
    }

    public String getItemId() {
        return itemId;
    }

    public String getTitle() {
        return title;
    }

    public int getDaysOverdue() {
        return daysOverdue;
    }

    public void setDaysOverdue(int daysOverdue) {
        if (daysOverdue < 0) {
            throw new IllegalArgumentException("Days overdue cannot be negative.");
        }
        this.daysOverdue = daysOverdue;
    }

    public abstract double calculateLateFee();

    @Override
    public String toString() {
        String dayWord = daysOverdue == 1 ? " day" : " days";
        return getClass().getSimpleName() + " (" + daysOverdue + dayWord + ")";
    }
}

class Book extends LibraryItem {
    private double feePerDay = 5;

    public Book(String itemId, String title, int daysOverdue) {
        super(itemId, title, daysOverdue);
    }

    @Override
    public double calculateLateFee() {
        return getDaysOverdue() * feePerDay;
    }
}

class Magazine extends LibraryItem {
    private double feePerDay = 3;
    private double maximumFee = 30;

    public Magazine(String itemId, String title, int daysOverdue) {
        super(itemId, title, daysOverdue);
    }

    @Override
    public double calculateLateFee() {
        double fee = getDaysOverdue() * feePerDay;
        if (fee > maximumFee) {
            fee = maximumFee;
        }
        return fee;
    }
}

class DVD extends LibraryItem {
    private double feePerDay = 10;

    public DVD(String itemId, String title, int daysOverdue) {
        super(itemId, title, daysOverdue);
    }

    @Override
    public double calculateLateFee() {
        return getDaysOverdue() * feePerDay;
    }
}

public class LibraryDemo {
    static String money(double amount) {
        return String.format("%,.2f", amount);
    }

    public static void main(String[] args) {
        try {
            ArrayList<LibraryItem> items = new ArrayList<LibraryItem>();
            items.add(new Book("B-101", "Java Basics", 4));
            items.add(new Magazine("M-201", "Tech Monthly", 12));
            items.add(new DVD("D-301", "Documentary", 0));

            String[] entries = new String[items.size() + 1];
            double totalFees = 0;
            int itemsWithFee = 0;

            for (int i = 0; i < items.size(); i++) {
                double fee = items.get(i).calculateLateFee();
                totalFees += fee;
                if (fee > 0) {
                    itemsWithFee++;
                }
                entries[i] = items.get(i) + ": PHP " + money(fee);
            }

            String itemWord = itemsWithFee == 1 ? " item" : " items";
            entries[items.size()] = "Total: PHP " + money(totalFees) + " across " + itemsWithFee + itemWord;

            for (int i = 0; i < items.size(); i++) {
                System.out.print(entries[i]);
                if (i < items.size() - 1) {
                    System.out.print(" | ");
                } else {
                    System.out.println();
                }
            }
            System.out.println(entries[items.size()]);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
