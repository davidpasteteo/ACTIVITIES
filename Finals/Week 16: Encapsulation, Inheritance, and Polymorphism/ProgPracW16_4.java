class DeliveryDemo {
    public static void main(String[] args) {
        try {
            Delivery[] deliveries = {
                new StandardDelivery("D101", 80),
                new ExpressDelivery("D102", 80, 50)
            };

            for (Delivery delivery : deliveries) {
                System.out.println(delivery.getTrackingNumber() + " | " + delivery.getType() + " | PHP "
                        + String.format("%,.2f", delivery.calculateFee()) + delivery.getFeeDetails());
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

abstract class Delivery {
    private String trackingNumber;

    public Delivery(String trackingNumber) {
        setTrackingNumber(trackingNumber);
    }

    public String getTrackingNumber() {
        return trackingNumber;
    }

    public void setTrackingNumber(String trackingNumber) {
        if (trackingNumber == null || trackingNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Tracking number cannot be empty.");
        }
        this.trackingNumber = trackingNumber.trim();
    }

    public abstract double calculateFee();

    public abstract String getType();

    public String getFeeDetails() {
        return "";
    }
}

class StandardDelivery extends Delivery {
    private int baseFee;

    public StandardDelivery(String trackingNumber, int baseFee) {
        super(trackingNumber);
        setBaseFee(baseFee);
    }

    public int getBaseFee() {
        return baseFee;
    }

    public void setBaseFee(int baseFee) {
        if (baseFee < 0) {
            throw new IllegalArgumentException("Base fee cannot be negative.");
        }
        this.baseFee = baseFee;
    }

    @Override
    public double calculateFee() {
        return baseFee;
    }

    @Override
    public String getType() {
        return "Standard";
    }
}

class ExpressDelivery extends Delivery {
    private int baseFee;
    private int expressSurcharge;

    public ExpressDelivery(String trackingNumber, int baseFee, int expressSurcharge) {
        super(trackingNumber);
        setBaseFee(baseFee);
        setExpressSurcharge(expressSurcharge);
    }

    public int getBaseFee() {
        return baseFee;
    }

    public int getExpressSurcharge() {
        return expressSurcharge;
    }

    public void setBaseFee(int baseFee) {
        if (baseFee < 0) {
            throw new IllegalArgumentException("Base fee cannot be negative.");
        }
        this.baseFee = baseFee;
    }

    public void setExpressSurcharge(int expressSurcharge) {
        if (expressSurcharge < 0) {
            throw new IllegalArgumentException("Express surcharge cannot be negative.");
        }
        this.expressSurcharge = expressSurcharge;
    }

    @Override
    public double calculateFee() {
        return baseFee + expressSurcharge;
    }

    @Override
    public String getType() {
        return "Express";
    }

    @Override
    public String getFeeDetails() {
        return " (PHP " + baseFee + " base fee plus PHP " + expressSurcharge + " surcharge)";
    }
}
