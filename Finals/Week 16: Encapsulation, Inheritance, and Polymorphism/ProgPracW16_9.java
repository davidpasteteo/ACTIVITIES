import java.util.ArrayList;

abstract class Product {
    private String name;
    private double unitPrice;
    private int quantity;

    public Product(String name, double unitPrice, int quantity) {
        if (unitPrice < 0) {
            throw new IllegalArgumentException("Unit price cannot be negative.");
        }
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least one.");
        }
        this.name = name;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getBaseSubtotal() {
        return unitPrice * quantity;
    }

    protected static String plain(double value) {
        if (value == Math.floor(value)) {
            return String.valueOf((int) value);
        }
        return String.format("%.2f", value);
    }

    public abstract double calculateSubtotal();

    @Override
    public String toString() {
        return name + " (" + quantity + " × PHP " + plain(unitPrice) + ")";
    }
}

class RegularProduct extends Product {
    public RegularProduct(String name, double unitPrice, int quantity) {
        super(name, unitPrice, quantity);
    }

    @Override
    public double calculateSubtotal() {
        return getBaseSubtotal();
    }
}

class DiscountedProduct extends Product {
    private double discountPercent;

    public DiscountedProduct(String name, double unitPrice, int quantity, double discountPercent) {
        super(name, unitPrice, quantity);
        setDiscountPercent(discountPercent);
    }

    public double getDiscountPercent() {
        return discountPercent;
    }

    public void setDiscountPercent(double discountPercent) {
        if (discountPercent < 0 || discountPercent > 100) {
            throw new IllegalArgumentException("Discount must be from 0 to 100 percent.");
        }
        this.discountPercent = discountPercent;
    }

    @Override
    public double calculateSubtotal() {
        double discountAmount = getBaseSubtotal() * discountPercent / 100;
        return getBaseSubtotal() - discountAmount;
    }

    @Override
    public String toString() {
        return getName() + " (" + getQuantity() + " × PHP " + plain(getUnitPrice()) + ", " + plain(discountPercent) + "% off)";
    }
}

class BundleProduct extends Product {
    public BundleProduct(String name, double unitPrice, int quantity) {
        super(name, unitPrice, quantity);
    }

    @Override
    public double calculateSubtotal() {
        int completeGroups = getQuantity() / 3;
        int remainingUnits = getQuantity() % 3;
        int chargedUnits = completeGroups * 2 + remainingUnits;
        return chargedUnits * getUnitPrice();
    }
}

public class CheckoutDemo {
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
            ArrayList<Product> cart = new ArrayList<Product>();
            cart.add(new RegularProduct("Regular", 100, 2));
            cart.add(new DiscountedProduct("Discounted", 200, 3, 10));
            cart.add(new BundleProduct("Bundle", 50, 7));

            String[] entries = new String[cart.size() + 1];
            double grandTotal = 0;

            for (int i = 0; i < cart.size(); i++) {
                double subtotal = cart.get(i).calculateSubtotal();
                grandTotal += subtotal;
                entries[i] = cart.get(i) + ": PHP " + money(subtotal);
            }
            entries[cart.size()] = "Grand total: PHP " + money(grandTotal);

            printEntries(entries);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
