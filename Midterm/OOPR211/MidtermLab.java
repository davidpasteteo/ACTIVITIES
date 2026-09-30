import java.io.File;
import java.util.Scanner;


// for prog6
class Student {

    private String studentNo;
    private String studentName;
    private String dateOfBirth;
    private int tariffPoints;

    // class variable
    public static int noOfStudents = 0;

    // no parameters, default
    public Student() {
        this.studentNo = "not known";
        this.studentName = "not known";
        this.dateOfBirth = "1st January 1995";
        this.tariffPoints = 20;

        // Add 1 to total student count
        noOfStudents = noOfStudents + 1;
    }

    // parameterized, upto 4values
    public Student(String studentNo, String studentName, String dateOfBirth, int tariffPoints) {
        this.studentNo = studentNo;
        this.studentName = studentName;
        this.dateOfBirth = dateOfBirth;

        // adds 1 to the total
        if (tariffPoints >= 20 && tariffPoints <= 280) {
            this.tariffPoints = tariffPoints;
        } else {
            this.tariffPoints = 20; // default fallback if wrong
        }

        // adds 1 to the total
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

//main
public class MidtermLab {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char choice;

        do {
            // Display selection options in exact sequential order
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

            // Select program task sequentially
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

            // Loop continuation prompt
            System.out.print("\nDo you want to continue ? Y/N: ");
            choice = input.next().toUpperCase().charAt(0);

        } while (choice == 'Y');

        System.out.println("Program terminated. Goodbye!");
        input.close();
    }

    // ==========================================
    // PROGRAM 1 (Reals Analysis)
    // ==========================================
    public static void runProg1(Scanner input) {
        int[] numbers = new int[10];

        // looping 10
        System.out.println("Enter 10 real numbers (positive or negative):");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        // sum and count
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

        // count negative
        int negativeCount = 0;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] < 0) {
                negativeCount++;
            }
        }
        System.out.println("\n--Negative Numbers Results--");
        System.out.println("Counted negative numbers: " + negativeCount);

        // compare the values and find the smallest
        int smallValue = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < smallValue) {
                smallValue = numbers[i];
            }
        }
        System.out.println("\n--Minimum Value--");
        System.out.println("Smallest value: " + smallValue);
    }

    // ==========================================
    // PROGRAM 2 (Duplicates & Sorting)
    // ==========================================
    public static void runProg2(Scanner input) {
        // create array holder upto 8
        int[] numbers = new int[8];

        // reads 8 integer
        System.out.println("Enter 8 integers:");
        for (int i = 0; i < 8; i++) {
            numbers[i] = input.nextInt();
        }

        // remove dupes
        int[] uniqueNumbers = new int[8];
        int uniqueCount = 0;

        for (int i = 0; i < 8; i++) {
            boolean alreadyExists = false;

            // check if the current number is already in our unique array
            for (int j = 0; j < uniqueCount; j++) {
                if (numbers[i] == uniqueNumbers[j]) {
                    alreadyExists = true;
                    break;
                }
            }

            // If it is not a duplicate, add it to our unique array
            if (alreadyExists == false) {
                uniqueNumbers[uniqueCount] = numbers[i];
                uniqueCount++;
            }
        }

        // print the new array (removed the dupes)
        System.out.print("Array after removing duplicates: ");
        for (int i = 0; i < uniqueCount; i++) {
            System.out.print(uniqueNumbers[i] + " ");
        }
        System.out.println();

        // bubble sorting
        for (int i = 0; i < uniqueCount - 1; i++) {
            for (int j = 0; j < uniqueCount - 1; j++) {
                // If the left number is bigger than the right number, swap them
                if (uniqueNumbers[j] > uniqueNumbers[j + 1]) {
                    int temp = uniqueNumbers[j];
                    uniqueNumbers[j] = uniqueNumbers[j + 1];
                    uniqueNumbers[j + 1] = temp;
                }
            }
        }

        // second largest and second smallest
        if (uniqueCount < 2) {
            System.out.println("Not enough unique numbers to find second largest or smallest.");
        } else {
            // Index 1 is the SECOND SMALLEST
            int secondSmallest = uniqueNumbers[1];

            // Index uniqueCount - 2 is the SECOND LARGEST
            int secondLargest = uniqueNumbers[uniqueCount - 2];

            System.out.println("Second smallest element: " + secondSmallest);
            System.out.println("Second largest element: " + secondLargest);
        }
    }

    // ==========================================
    // PROGRAM 3 (Element Deletion)
    // ==========================================
    public static void runProg3(Scanner input) {
        // create array holder upto 5
        int[] arr = new int[5];

        // enters data
        System.out.print("Enter Data in Array: ");
        for (int i = 0; i < 5; i++) {
            arr[i] = input.nextInt();
        }

        // display entered data
        System.out.print("Stored Data in Array: ");
        for (int i = 0; i < 5; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        // asks what index to be removed
        System.out.print("Enter poss. of Element to Delete: ");
        int pos = input.nextInt();

        // deletes the element by shifting numbers to the left
        // starting from the position to delete, move every next element back by 1
        for (int i = pos; i < 4; i++) {
            arr[i] = arr[i + 1];
        }

        // print the new data (loop stops at 4 because 1 item was removed)
        System.out.print("New data in Array: ");
        for (int i = 0; i < 4; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // ==========================================
    // PROGRAM 4 (Even / Odd Shifting)
    // ==========================================
    public static void runProg4(Scanner input) {
        // enters the size of array
        System.out.print("Enter Size of Array : ");
        int size = input.nextInt();

        // creates array holder upto size input
        int[] arr = new int[size];

        // read the numbers into array
        System.out.println("Enter any " + size + " elements in Array:");
        for (int i = 0; i < size; i++) {
            arr[i] = input.nextInt();
        }

        // finding the even numbers
        System.out.print("Even Elements: ");
        for (int i = 0; i < size; i++) {
            if (arr[i] % 2 == 0) {
                System.out.print(arr[i] + " ");
            }
        }
        System.out.println();

        // finding the odd numbers
        System.out.print("Odd Elements: ");
        for (int i = 0; i < size; i++) {
            if (arr[i] % 2 != 0) {
                System.out.print(arr[i] + " ");
            }
        }
        System.out.println();
    }

    public static void runProg5(){
        // 4 rows
        for (int i = 1; i <= 4; i++) {

            // items per row
            for (int j = 1; j <= i; j++) {
                System.out.print("*");

                // print A if not *
                if (j < i) {
                    System.out.print("A");
                }
            }
            // moves it to the next line
            System.out.println();
        }
    }

    public static void runProg6(){
        System.out.println("--- Testing Student Class (Program 6) --- \n");

        // for no parameter
        Student student1 = new Student();
        System.out.println("Student 1 (Default values):");
        System.out.println("No: " + student1.getStudentNo());
        System.out.println("Name: " + student1.getStudentName());
        System.out.println("DOB: " + student1.getDateOfBirth());
        System.out.println("Points: " + student1.getTariffPoints());
        System.out.println("Current student count: " + Student.noOfStudents);
        System.out.println();

        // for with parameter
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
7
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