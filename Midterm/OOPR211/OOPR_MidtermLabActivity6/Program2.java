import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Program2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<IndoorPatient> patients = new ArrayList<>();
        PatientFile file = new PatientFile("patients.txt");

        file.load(patients);
        System.out.println("Patients loaded from the file: " + patients.size());

        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("========== HOSPITAL PATIENT DATABASE ==========");
            System.out.println("1. Insert New Patient");
            System.out.println("2. Display all Patient");
            System.out.println("3. Display pediatric patient");
            System.out.println("4. Exit");
            System.out.print("Choice: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    IndoorPatient patient = new IndoorPatient();
                    patient.enterInformation(sc);
                    patients.add(patient);
                    file.save(patient);
                    System.out.println("Patient added to the database.");
                    break;
                case "2":
                    if (patients.isEmpty()) {
                        System.out.println("No patients in the database.");
                    } else {
                        for (int i = 0; i < patients.size(); i++) {
                            System.out.println("--- Patient " + (i + 1) + " ---");
                            patients.get(i).display();
                        }
                    }
                    break;
                case "3":
                    int count = 0;
                    for (int i = 0; i < patients.size(); i++) {
                        if (patients.get(i).isPediatric()) {
                            count++;
                            System.out.println("--- Pediatric Patient " + count + " ---");
                            patients.get(i).display();
                        }
                    }
                    if (count == 0) {
                        System.out.println("No pediatric patients found.");
                    }
                    break;
                case "4":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1, 2, 3 or 4.");
            }
        }
        System.out.println("Thank you for using the system!");
    }
}

class InputHelper {
    public static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    public static String readText(Scanner sc, String prompt) {
        String text = "";
        while (text.isEmpty()) {
            System.out.print(prompt);
            text = sc.nextLine().trim();
            if (text.isEmpty()) {
                System.out.println("This field cannot be empty.");
            }
        }
        return text;
    }

    public static DateInfo readDate(Scanner sc, String label) {
        DateInfo date = null;
        while (date == null) {
            System.out.println(label + ":");
            int year = readInt(sc, "  Year : ");
            int month = readInt(sc, "  Month: ");
            int day = readInt(sc, "  Day  : ");
            try {
                date = new DateInfo(year, month, day);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
        return date;
    }
}

class DateInfo {
    private int year;
    private int month;
    private int day;

    public DateInfo(int year, int month, int day) {
        if (year < 1900 || year > 2100) {
            throw new IllegalArgumentException("Year must be between 1900 and 2100.");
        }
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Month must be between 1 and 12.");
        }
        if (day < 1 || day > daysInMonth(year, month)) {
            throw new IllegalArgumentException("That day is not valid for the month.");
        }
        this.year = year;
        this.month = month;
        this.day = day;
    }

    private static int daysInMonth(int year, int month) {
        if (month == 2) {
            boolean leapYear = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
            if (leapYear) {
                return 29;
            } else {
                return 28;
            }
        }
        if (month == 4 || month == 6 || month == 9 || month == 11) {
            return 30;
        }
        return 31;
    }

    public static DateInfo fromText(String text) {
        String[] parts = text.split("-");
        if (parts.length != 3) {
            throw new IllegalArgumentException("Bad date: " + text);
        }
        return new DateInfo(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]), Integer.parseInt(parts[2]));
    }

    public boolean isBefore(DateInfo other) {
        if (year != other.year) {
            return year < other.year;
        }
        if (month != other.month) {
            return month < other.month;
        }
        return day < other.day;
    }

    public String toString() {
        return String.format("%04d-%02d-%02d", year, month, day);
    }
}

class Patient {
    private String name;
    private DateInfo admissionDate;
    private String disease;
    private DateInfo dischargeDate;

    public Patient() {
    }

    public Patient(String name, DateInfo admissionDate, String disease, DateInfo dischargeDate) {
        setName(name);
        setAdmissionDate(admissionDate);
        setDisease(disease);
        setDischargeDate(dischargeDate);
    }

    public String getName() {
        return name;
    }

    public DateInfo getAdmissionDate() {
        return admissionDate;
    }

    public String getDisease() {
        return disease;
    }

    public DateInfo getDischargeDate() {
        return dischargeDate;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim().replace("|", " ");
    }

    public void setAdmissionDate(DateInfo admissionDate) {
        if (admissionDate == null) {
            throw new IllegalArgumentException("Date of admission is required.");
        }
        this.admissionDate = admissionDate;
    }

    public void setDisease(String disease) {
        if (disease == null || disease.trim().isEmpty()) {
            throw new IllegalArgumentException("Disease cannot be empty.");
        }
        this.disease = disease.trim().replace("|", " ");
    }

    public void setDischargeDate(DateInfo dischargeDate) {
        if (dischargeDate == null) {
            throw new IllegalArgumentException("Date of discharge is required.");
        }
        if (admissionDate != null && dischargeDate.isBefore(admissionDate)) {
            throw new IllegalArgumentException("Date of discharge cannot be earlier than the date of admission.");
        }
        this.dischargeDate = dischargeDate;
    }

    public void enterInformation(Scanner sc) {
        setName(InputHelper.readText(sc, "Name of the patient: "));
        setAdmissionDate(InputHelper.readDate(sc, "Date of admission"));
        setDisease(InputHelper.readText(sc, "Disease: "));

        boolean valid = false;
        while (!valid) {
            try {
                setDischargeDate(InputHelper.readDate(sc, "Date of discharge"));
                valid = true;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public void display() {
        System.out.println("Name of the patient : " + name);
        System.out.println("Date of admission   : " + admissionDate);
        System.out.println("Disease             : " + disease);
        System.out.println("Date of discharge   : " + dischargeDate);
    }
}

class IndoorPatient extends Patient {
    private int age;

    public IndoorPatient() {
        super();
    }

    public IndoorPatient(String name, DateInfo admissionDate, String disease, DateInfo dischargeDate, int age) {
        super(name, admissionDate, disease, dischargeDate);
        setAge(age);
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0 || age > 120) {
            throw new IllegalArgumentException("Age must be between 0 and 120.");
        }
        this.age = age;
    }

    public boolean isPediatric() {
        return age < 12;
    }

    public void enterInformation(Scanner sc) {
        super.enterInformation(sc);

        boolean valid = false;
        while (!valid) {
            try {
                setAge(InputHelper.readInt(sc, "Age: "));
                valid = true;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public void display() {
        super.display();
        System.out.println("Age                 : " + age);
    }
}

class PatientFile {
    private String fileName;

    public PatientFile(String fileName) {
        this.fileName = fileName;
    }

    public void save(IndoorPatient p) {
        String line = p.getName() + "|" + p.getAdmissionDate() + "|" + p.getDisease() + "|" + p.getDischargeDate()
                + "|" + p.getAge();
        try (FileWriter writer = new FileWriter(fileName, true)) {
            writer.write(line + System.lineSeparator());
        } catch (IOException e) {
            System.out.println("Could not save to the file: " + e.getMessage());
        }
    }

    public void load(ArrayList<IndoorPatient> patients) {
        File file = new File(fileName);
        if (!file.exists()) {
            return;
        }
        try (Scanner reader = new Scanner(file)) {
            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                String[] parts = line.split("\\|");
                if (parts.length != 5) {
                    continue;
                }
                try {
                    IndoorPatient p = new IndoorPatient(parts[0], DateInfo.fromText(parts[1]), parts[2],
                            DateInfo.fromText(parts[3]), Integer.parseInt(parts[4]));
                    patients.add(p);
                } catch (IllegalArgumentException e) {
                    System.out.println("Skipped a bad line in the file: " + line);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Could not open the file: " + e.getMessage());
        }
    }
}
