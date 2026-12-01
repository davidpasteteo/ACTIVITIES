class EmployeeDemo {
    public static void main(String[] args) {
        try {
            Employee[] employees = {
                new SalariedEmployee("E101", "Ana", 15000),
                new HourlyEmployee("E102", "Ben", 20, 200)
            };

            for (Employee employee : employees) {
                System.out.println(employee.getEmployeeId() + " | " + employee.getName() + " | PHP "
                        + String.format("%,.2f", employee.calculatePay()) + employee.getPayDetails());
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

abstract class Employee {
    private String employeeId;
    private String name;

    public Employee(String employeeId, String name) {
        setEmployeeId(employeeId);
        setName(name);
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public void setEmployeeId(String employeeId) {
        if (employeeId == null || employeeId.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee ID cannot be empty.");
        }
        this.employeeId = employeeId.trim();
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    public abstract double calculatePay();

    public String getPayDetails() {
        return "";
    }
}

class SalariedEmployee extends Employee {
    private double fixedPay;

    public SalariedEmployee(String employeeId, String name, double fixedPay) {
        super(employeeId, name);
        setFixedPay(fixedPay);
    }

    public double getFixedPay() {
        return fixedPay;
    }

    public void setFixedPay(double fixedPay) {
        if (fixedPay < 0) {
            throw new IllegalArgumentException("Fixed pay cannot be negative.");
        }
        this.fixedPay = fixedPay;
    }

    @Override
    public double calculatePay() {
        return fixedPay;
    }
}

class HourlyEmployee extends Employee {
    private int hoursWorked;
    private int hourlyRate;

    public HourlyEmployee(String employeeId, String name, int hoursWorked, int hourlyRate) {
        super(employeeId, name);
        setHoursWorked(hoursWorked);
        setHourlyRate(hourlyRate);
    }

    public int getHoursWorked() {
        return hoursWorked;
    }

    public int getHourlyRate() {
        return hourlyRate;
    }

    public void setHoursWorked(int hoursWorked) {
        if (hoursWorked < 0) {
            throw new IllegalArgumentException("Hours worked cannot be negative.");
        }
        this.hoursWorked = hoursWorked;
    }

    public void setHourlyRate(int hourlyRate) {
        if (hourlyRate < 0) {
            throw new IllegalArgumentException("Hourly rate cannot be negative.");
        }
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculatePay() {
        return (double) hoursWorked * hourlyRate;
    }

    @Override
    public String getPayDetails() {
        return " (" + hoursWorked + " hours at PHP " + hourlyRate + " per hour)";
    }
}
