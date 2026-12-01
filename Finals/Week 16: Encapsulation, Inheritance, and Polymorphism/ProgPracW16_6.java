abstract class RentalVehicle {
    private String plateNumber;
    private int rentalDays;

    public RentalVehicle(String plateNumber, int rentalDays) {
        this.plateNumber = plateNumber;
        setRentalDays(rentalDays);
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public void setRentalDays(int rentalDays) {
        if (rentalDays < 1) {
            throw new IllegalArgumentException("Rental period must be at least one day.");
        }
        this.rentalDays = rentalDays;
    }

    public abstract double calculateRentalCost();
}

class Car extends RentalVehicle {
    private double dailyRate = 1500;

    public Car(String plateNumber, int rentalDays) {
        super(plateNumber, rentalDays);
    }

    @Override
    public double calculateRentalCost() {
        return getRentalDays() * dailyRate;
    }
}

class Motorcycle extends RentalVehicle {
    private double dailyRate = 600;
    private double discountRate = 0.10;
    private int discountMinimumDays = 3;

    public Motorcycle(String plateNumber, int rentalDays) {
        super(plateNumber, rentalDays);
    }

    @Override
    public double calculateRentalCost() {
        double cost = getRentalDays() * dailyRate;
        if (getRentalDays() >= discountMinimumDays) {
            cost = cost - cost * discountRate;
        }
        return cost;
    }
}

class Van extends RentalVehicle {
    private double dailyRate = 2000;
    private double cleaningFee = 500;

    public Van(String plateNumber, int rentalDays) {
        super(plateNumber, rentalDays);
    }

    @Override
    public double calculateRentalCost() {
        return getRentalDays() * dailyRate + cleaningFee;
    }
}

public class RentalDemo {
    static String money(double amount) {
        return String.format("%,.2f", amount);
    }

    public static void main(String[] args) {
        try {
            RentalVehicle[] vehicles = {
                new Car("CAR-101", 3),
                new Motorcycle("MOTO-202", 3),
                new Van("VAN-303", 3)
            };

            double total = 0;
            for (int i = 0; i < vehicles.length; i++) {
                double cost = vehicles[i].calculateRentalCost();
                total += cost;
                System.out.print(vehicles[i].getClass().getSimpleName() + " PHP " + money(cost));
                if (i < vehicles.length - 1) {
                    System.out.print(" | ");
                } else {
                    System.out.println();
                }
            }
            System.out.println("Combined total: PHP " + money(total));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
