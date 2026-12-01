import java.util.Scanner;

public class ProgPrac3 {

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

        int[][] sales = new int[3][5];

        for (int branch = 0; branch < 3; branch++) {
            for (int day = 0; day < 5; day++) {
                sales[branch][day] = readNumber(input,
                        "Branch " + (branch + 1) + " day " + (day + 1) + ": ", 0, 1000000);
            }
        }

        int[] branchTotals = new int[3];
        int[] dayTotals = new int[5];
        int grandTotal = 0;

        for (int branch = 0; branch < 3; branch++) {
            for (int day = 0; day < 5; day++) {
                branchTotals[branch] += sales[branch][day];
                dayTotals[day] += sales[branch][day];
                grandTotal += sales[branch][day];
            }
        }

        for (int branch = 0; branch < 3; branch++) {
            System.out.println("Branch " + (branch + 1) + " PHP " + branchTotals[branch]);
        }

        for (int day = 0; day < 5; day++) {
            System.out.println("Day " + (day + 1) + " PHP " + dayTotals[day]);
        }

        System.out.println("Grand total PHP " + grandTotal);

        int highestBranchTotal = branchTotals[0];
        for (int branch = 1; branch < 3; branch++) {
            if (branchTotals[branch] > highestBranchTotal) {
                highestBranchTotal = branchTotals[branch];
            }
        }

        System.out.print("Top branch:");
        for (int branch = 0; branch < 3; branch++) {
            if (branchTotals[branch] == highestBranchTotal) {
                System.out.print(" " + (branch + 1));
            }
        }
        System.out.println();

        input.close();
    }
}
