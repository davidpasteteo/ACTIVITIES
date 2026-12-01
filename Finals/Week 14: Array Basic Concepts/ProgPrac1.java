import java.util.Scanner;

public class ProgPrac1 {

    static int readNumber(Scanner input, String message, int min, int max) {
        while (true) {
            System.out.print(message);
            String text = input.nextLine().trim();
            try {
                int value = Integer.parseInt(text);
                if (value < min || value > max) {
                    System.out.println("Invalid input. Enter a number from " + min + " to " + max + ".");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int studentCount = readNumber(input, "Students: ", 1, 50);
        int[] scores = new int[studentCount];

        for (int i = 0; i < studentCount; i++) {
            scores[i] = readNumber(input, "Score " + (i + 1) + ": ", 0, 100);
        }

        int total = 0;
        int highest = scores[0];
        int lowest = scores[0];
        int passed = 0;
        int failed = 0;

        for (int i = 0; i < studentCount; i++) {
            total += scores[i];

            if (scores[i] > highest) {
                highest = scores[i];
            }
            if (scores[i] < lowest) {
                lowest = scores[i];
            }
            if (scores[i] >= 75) {
                passed++;
            } else {
                failed++;
            }
        }

        double average = (double) total / studentCount;

        System.out.printf("Average: %.2f%n", average);
        System.out.println("Highest: " + highest + " Lowest: " + lowest);
        System.out.println("Passed: " + passed + " Failed: " + failed);

        System.out.print("Top student numbers:");
        for (int i = 0; i < studentCount; i++) {
            if (scores[i] == highest) {
                System.out.print(" " + (i + 1));
            }
        }
        System.out.println();

        input.close();
    }
}
