import java.util.Scanner;

public class ProgPrac7 {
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

    static int getTotalStock(int[][] stock) {
        int total = 0;
        for (int w = 0; w < stock.length; w++) {
            for (int p = 0; p < stock[w].length; p++) {
                total += stock[w][p];
            }
        }
        return total;
    }

    static void showProductTotals(int[][] stock) {
        for (int p = 0; p < 4; p++) {
            int productTotal = 0;
            for (int w = 0; w < 3; w++) {
                productTotal += stock[w][p];
            }
            System.out.println("Product " + (p + 1) + " total=" + productTotal);
        }
    }

    static void showConserved(int[][] stock, int startingTotal) {
        int currentTotal = getTotalStock(stock);
        System.out.println("Stock conserved: " + (currentTotal == startingTotal) + " total=" + currentTotal);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[][] stock = {
            {20, 30, 40, 50},
            {15, 25, 35, 45},
            {10, 20, 30, 40}
        };
        int[][] history = new int[50][4];
        int historyCount = 0;
        int startingTotal = getTotalStock(stock);

        showProductTotals(stock);
        showConserved(stock, startingTotal);

        boolean running = true;
        while (running) {
            System.out.println("1 Transfer 2 Stock 3 History 0 Exit");
            int choice = readNumber(input, "Choice: ", 0, 3);

            if (choice == 1) {
                int source = readNumber(input, "Source warehouse: ", 1, 3) - 1;
                int destination = readNumber(input, "Destination warehouse: ", 1, 3) - 1;
                int product = readNumber(input, "Product: ", 1, 4) - 1;
                int quantity = readNumber(input, "Quantity: ", 1, 1000);

                if (source == destination) {
                    System.out.println("Transfer rejected. Warehouses must be different.");
                } else if (stock[source][product] < quantity) {
                    System.out.println("Transfer rejected. Not enough stock in the source warehouse.");
                } else if (stock[destination][product] + quantity > 1000) {
                    System.out.println("Transfer rejected. Destination capacity of 1000 would be exceeded.");
                } else if (historyCount >= 50) {
                    System.out.println("Transfer rejected. History is full.");
                } else {
                    stock[source][product] -= quantity;
                    stock[destination][product] += quantity;
                    history[historyCount][0] = source + 1;
                    history[historyCount][1] = destination + 1;
                    history[historyCount][2] = product + 1;
                    history[historyCount][3] = quantity;
                    historyCount++;
                    System.out.println("Transfer recorded.");
                    showConserved(stock, startingTotal);
                }
            } else if (choice == 2) {
                for (int w = 0; w < 3; w++) {
                    System.out.print("Warehouse " + (w + 1) + ": ");
                    for (int p = 0; p < 4; p++) {
                        System.out.print(stock[w][p] + " ");
                    }
                    System.out.println();
                }
                showProductTotals(stock);
                showConserved(stock, startingTotal);
            } else if (choice == 3) {
                if (historyCount == 0) {
                    System.out.println("No transfers recorded.");
                }
                for (int i = 0; i < historyCount; i++) {
                    System.out.println((i + 1) + " from=" + history[i][0] + " to=" + history[i][1] + " product=" + history[i][2] + " quantity=" + history[i][3]);
                }
                showConserved(stock, startingTotal);
            } else {
                running = false;
            }
        }

        input.close();
    }
}
