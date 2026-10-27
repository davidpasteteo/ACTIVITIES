public class Program3 {
    public static void main(String[] args) {
        Dean dean = new Dean("John Cena", 32000, "English");
        Executive executive = new Executive("Ronald McDonald", 42000, "Computer Science");

        System.out.println(dean.toString());
        System.out.println("--------------------------------------------------");
        System.out.println(executive.toString());
    }
}

class Professor {
    private String name;
    private int salary;

    public Professor(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public int getSalary() {
        return salary;
    }
}

class Dean extends Professor {
    private String department;

    public Dean(String name, int salary, String department) {
        super(name, salary);
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    public String getInfo() {
        return "Name: " + getName() + "\n"
                + "Department: " + department + "\n"
                + "Salary: " + getSalary();
    }

    public String toString() {
        return "Status\nRank: Dean\n" + getInfo();
    }
}

class Executive extends Dean {
    public Executive(String name, int salary, String department) {
        super(name, salary, department);
    }

    public String toString() {
        return "Status\nRank: Executive\n" + getInfo();
    }
}