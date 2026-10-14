import java.io.File;
import java.util.Scanner;

// for prog6
class Student {

    private String studentNo;
    private String studentName;
    private String dateOfBirth;
    private int tariffPoints;

    public static int noOfStudents = 0;

    // no parameters
    public Student() {
        this.studentNo = "not known";
        this.studentName = "not known";
        this.dateOfBirth = "1st January 1995";
        this.tariffPoints = 20;

        noOfStudents = noOfStudents + 1;
    }

    // parameterized
    public Student(String studentNo, String studentName, String dateOfBirth, int tariffPoints) {
        this.studentNo = studentNo;
        this.studentName = studentName;
        this.dateOfBirth = dateOfBirth;

        if (tariffPoints >= 20 && tariffPoints <= 280) {
            this.tariffPoints = tariffPoints;
        } else {
            this.tariffPoints = 20;
        }
        noOfStudents = noOfStudents + 1;
    }

    // getters and setters
    public String getStudentNo() { return studentNo; }
    public void setStudentNo(String studentNo) { this.studentNo = studentNo; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(String dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public int getTariffPoints() { return tariffPoints; }
    public void setTariffPoints(int tariffPoints) {
        if (tariffPoints >= 20 && tariffPoints <= 280) {
            this.tariffPoints = tariffPoints;
        }
    }
}

public class OOPR_MidtermLabAcitvity1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char choice;

        do {
            System.out.println("\nChoose the program you want to run");
            System.out.println("[1] Positive/Negative on 10 Real Numbers");
            System.out.println("[2] Duplicates, 2nd largest & 2nd smallest");
            System.out.println("[3] Delete element from specific position");
            System.out.println("[4] Separate even and odd numbers");
            System.out.println("[5] Print *A* in an alternating pattern");
            System.out.println("[6] Student class OOP demonstration");
            System.out.println("[7] Read tab-separated file data");
            System.out.print("\nEnter your choice [1-7]: ");

            int programNo = input.nextInt();
            switch (programNo) {
                case 1:
                    runProg1(input);
                    break;
                case 2:
                    runProg2(input);
                    break;
                case 3:
                    runProg3(input);
                    break;
                case 4:
                    runProg4(input);
                    break;
                case 5:
                    runProg5();
                    break;
                case 6:
                    runProg6();
                    break;
                case 7:
                    runProg7();
                    break;
                default:
                    System.out.println("Invalid selection!");
            }

            System.out.print("\nDo you want to continue ? Y/N: ");
            choice = input.next().toUpperCase().charAt(0);

        } while (choice == 'Y');

        System.out.println("Program terminated. Goodbye!");
        input.close();
    }
    public static void runProg1(Scanner input) {
        int[] numbers = new int[10];

        System.out.println("Enter 10 real numbers (positive or negative):");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }
        int positiveSum = 0;
        int positiveCount = 0;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > 0) {
                positiveSum += numbers[i];
                positiveCount++;
            }
        }
        System.out.println("\n--- Positive Numbers Results ---");
        System.out.println("Computed sum is: " + positiveSum);
        if (positiveCount > 0) {
            int positiveAverage = positiveSum / positiveCount;
            System.out.println("Computed average is: " + positiveAverage);
        } else {
            System.out.println("Computed average is: N/A (No positive numbers entered)");
        }
        int negativeCount = 0;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] < 0) {
                negativeCount++;
            }
        }
        System.out.println("\n--Negative Numbers Results--");
        System.out.println("Counted negative numbers: " + negativeCount);
        
        int smallValue = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < smallValue) {
                smallValue = numbers[i];
            }
        }
        System.out.println("\n--Minimum Value--");
        System.out.println("Smallest value: " + smallValue);
    }
    public static void runProg2(Scanner input) {
        int[] numbers = new int[8];

        System.out.println("Enter 8 integers:");
        for (int i = 0; i < 8; i++) {
            numbers[i] = input.nextInt();
        }
        int[] uniqueNumbers = new int[8];
        int uniqueCount = 0;

        for (int i = 0; i < 8; i++) {
            boolean alreadyExists = false;
            for (int j = 0; j < uniqueCount; j++) {
                if (numbers[i] == uniqueNumbers[j]) {
                    alreadyExists = true;
                    break;
                }
            }
            if (alreadyExists == false) {
                uniqueNumbers[uniqueCount] = numbers[i];
                uniqueCount++;
            }
        }
        System.out.print("Array after removing duplicates: ");
        for (int i = 0; i < uniqueCount; i++) {
            System.out.print(uniqueNumbers[i] + " ");
        }
        System.out.println();
        for (int i = 0; i < uniqueCount - 1; i++) {
            for (int j = 0; j < uniqueCount - 1; j++) {
                if (uniqueNumbers[j] > uniqueNumbers[j + 1]) {
                    int temp = uniqueNumbers[j];
                    uniqueNumbers[j] = uniqueNumbers[j + 1];
                    uniqueNumbers[j + 1] = temp;
                }
            }
        }
        if (uniqueCount < 2) {
            System.out.println("Not enough unique numbers to find second largest or smallest.");
        } else {
            int secondSmallest = uniqueNumbers[1];
            int secondLargest = uniqueNumbers[uniqueCount - 2];

            System.out.println("Second smallest element: " + secondSmallest);
            System.out.println("Second largest element: " + secondLargest);
        }
    }
    public static void runProg3(Scanner input) {
        int[] arr = new int[5];
        System.out.print("Enter Data in Array: ");
        for (int i = 0; i < 5; i++) {
            arr[i] = input.nextInt();
        }
        System.out.print("Stored Data in Array: ");
        for (int i = 0; i < 5; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        System.out.print("Enter poss. of Element to Delete: ");
        int pos = input.nextInt();
        for (int i = pos; i < 4; i++) {
            arr[i] = arr[i + 1];
        }
        System.out.print("New data in Array: ");
        for (int i = 0; i < 4; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    public static void runProg4(Scanner input) {
        System.out.print("Enter Size of Array : ");
        int size = input.nextInt();
        int[] arr = new int[size];

        System.out.println("Enter any " + size + " elements in Array:");
        for (int i = 0; i < size; i++) {
            arr[i] = input.nextInt();
        }
        System.out.print("Even Elements: ");
        for (int i = 0; i < size; i++) {
            if (arr[i] % 2 == 0) {
                System.out.print(arr[i] + " ");
            }
        }
        System.out.println();
        System.out.print("Odd Elements: ");
        for (int i = 0; i < size; i++) {
            if (arr[i] % 2 != 0) {
                System.out.print(arr[i] + " ");
            }
        }
        System.out.println();
    }
    public static void runProg5(){
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
                if (j < i) {
                    System.out.print("A");
                }
            }
            System.out.println();
        }
    }

    public static void runProg6(){
        System.out.println("--- Testing Student Class (Program 6) --- \n");

        Student student1 = new Student();
        System.out.println("Student 1 (Default values):");
        System.out.println("No: " + student1.getStudentNo());
        System.out.println("Name: " + student1.getStudentName());
        System.out.println("DOB: " + student1.getDateOfBirth());
        System.out.println("Points: " + student1.getTariffPoints());
        System.out.println("Current student count: " + Student.noOfStudents);
        System.out.println();

        Student student2 = new Student("S101", "Alex Smith", "15th March 2002", 150);
        System.out.println("Student 2 (Custom values):");
        System.out.println("No: " + student2.getStudentNo());
        System.out.println("Name: " + student2.getStudentName());
        System.out.println("DOB: " + student2.getDateOfBirth());
        System.out.println("Points: " + student2.getTariffPoints());
        System.out.println("Current student count: " + Student.noOfStudents);
    }

    public static void runProg7(){
        File file = new File("C:\\Users\\LENOVO\\IdeaProjects\\Practice\\src\\data.txt");
        try {
            Scanner fileScanner = new Scanner(file);
            
            System.out.println("---Reading Data from File---");
            System.out.println("E-Number\tE-Name\t\tMobile");
            System.out.println("---------------------------------");
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] data = line.split("[,\t]");
                if (data.length == 3) {
                    String eno = data[0].trim();
                    String ename = data[1].trim();
                    String mobile = data[2].trim();

                    System.out.println(eno + "\t" + ename + "\t\t" + mobile);
                }
            }
            fileScanner.close();
        } catch (Exception e) {
            System.out.println("Error: System still could not find the file.");
            System.out.println("Tried looking at: " + file.getAbsolutePath());
        }
    }
}
