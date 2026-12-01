import java.util.Scanner;

public class ProgPrac8 {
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

        int students = readNumber(input, "Students: ", 2, 10);
        int[][] marks = new int[students][4];
        int[] total = new int[students];
        double[] average = new double[students];
        boolean[] qualified = new boolean[students];
        int[] order = new int[students];
        int[] rank = new int[students];
        int[] subjectTotal = new int[4];

        for (int s = 0; s < students; s++) {
            boolean allAboveSixty = true;
            for (int j = 0; j < 4; j++) {
                marks[s][j] = readNumber(input, "Student " + (s + 1) + " subject " + (j + 1) + ": ", 0, 100);
                total[s] += marks[s][j];
                subjectTotal[j] += marks[s][j];
                if (marks[s][j] < 60) {
                    allAboveSixty = false;
                }
            }
            average[s] = total[s] / 4.0;
            qualified[s] = average[s] >= 75 && allAboveSixty;
            order[s] = s;
        }

        for (int i = 1; i < students; i++) {
            int current = order[i];
            int j = i - 1;
            while (j >= 0 && total[order[j]] < total[current]) {
                order[j + 1] = order[j];
                j--;
            }
            order[j + 1] = current;
        }

        rank[order[0]] = 1;
        for (int k = 1; k < students; k++) {
            if (total[order[k]] == total[order[k - 1]]) {
                rank[order[k]] = rank[order[k - 1]];
            } else {
                rank[order[k]] = k + 1;
            }
        }

        for (int k = 0; k < students; k++) {
            int s = order[k];
            String status = qualified[s] ? "Qualified" : "Not Qualified";
            System.out.println("Rank " + rank[s] + " Student " + (s + 1) + " Average " + String.format("%.2f", average[s]) + " " + status);
        }

        int lowestTotal = subjectTotal[0];
        for (int j = 0; j < 4; j++) {
            System.out.println("Subject " + (j + 1) + " average " + String.format("%.2f", subjectTotal[j] / (double) students));
            if (subjectTotal[j] < lowestTotal) {
                lowestTotal = subjectTotal[j];
            }
        }

        String lowestSubjects = "";
        for (int j = 0; j < 4; j++) {
            if (subjectTotal[j] == lowestTotal) {
                lowestSubjects += " " + (j + 1);
            }
        }
        System.out.println("Lowest average subject:" + lowestSubjects);

        input.close();
    }
}
