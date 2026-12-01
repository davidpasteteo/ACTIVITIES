import java.util.Scanner;

public class ProgPrac10 {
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

        int[][] received = new int[3][7];
        int[][] demand = new int[3][7];
        int[][] sold = new int[3][7];
        int[][] closing = new int[3][7];
        int[] stock = {10, 15, 20};
        int[] openingStock = {10, 15, 20};
        int[] reorder = {5, 5, 5};
        int[] price = {100, 50, 25};

        for (int d = 0; d < 7; d++) {
            for (int p = 0; p < 3; p++) {
                System.out.println("Day " + (d + 1) + " product " + (p + 1));
                received[p][d] = readNumber(input, "Delivery: ", 0, 1000);
                demand[p][d] = readNumber(input, "Demand: ", 0, 1000);

                int available = stock[p] + received[p][d];
                if (demand[p][d] < available) {
                    sold[p][d] = demand[p][d];
                } else {
                    sold[p][d] = available;
                }
                int lost = demand[p][d] - sold[p][d];
                stock[p] = available - sold[p][d];
                closing[p][d] = stock[p];

                System.out.println("Sold=" + sold[p][d] + " Lost=" + lost + " Closing=" + closing[p][d]);
            }
        }

        int[] dayRevenue = new int[7];

        for (int p = 0; p < 3; p++) {
            int unitsSold = 0;
            int unitsLost = 0;
            int unitsReceived = 0;
            for (int d = 0; d < 7; d++) {
                unitsSold += sold[p][d];
                unitsLost += demand[p][d] - sold[p][d];
                unitsReceived += received[p][d];
                dayRevenue[d] += sold[p][d] * price[p];
            }
            int revenue = unitsSold * price[p];
            boolean balanced = openingStock[p] + unitsReceived - unitsSold == closing[p][6];

            System.out.println("Product " + (p + 1) + " sold=" + unitsSold + " lost=" + unitsLost + " revenue PHP " + revenue + " final=" + stock[p] + " balanced=" + balanced);
            if (stock[p] <= reorder[p]) {
                System.out.println("LOW STOCK product " + (p + 1));
            }
        }

        int highestRevenue = dayRevenue[0];
        for (int d = 0; d < 7; d++) {
            System.out.println("Day " + (d + 1) + " revenue PHP " + dayRevenue[d]);
            if (dayRevenue[d] > highestRevenue) {
                highestRevenue = dayRevenue[d];
            }
        }

        String topDays = "";
        for (int d = 0; d < 7; d++) {
            if (dayRevenue[d] == highestRevenue) {
                topDays += " " + (d + 1);
            }
        }
        System.out.println("Highest revenue day:" + topDays);

        input.close();
    }
}
