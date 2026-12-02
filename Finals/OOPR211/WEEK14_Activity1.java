import java.util.Scanner;

public class Activity1 {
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
        int choice;

        do {
            System.out.println("PROGRAMMING PRACTICE - ALL PROGRAMS");
            System.out.println("1 Score Statistics");
            System.out.println("2 Inventory Reorder Checker");
            System.out.println("3 Branch Sales Summary");
            System.out.println("4 Seat Booking (Single Seat)");
            System.out.println("5 Temperature Monitor");
            System.out.println("6 Shopping Cart and Checkout");
            System.out.println("7 Warehouse Stock Transfer");
            System.out.println("8 Student Ranking and Qualification");
            System.out.println("9 Group Seat Booking");
            System.out.println("10 Weekly Inventory and Sales");
            System.out.println("0 Exit");
            choice = readNumber(input, "Choice: ", 0, 10);
            System.out.println();

            switch (choice) {
                case 1:
                    ProgPrac1.run(input);
                    break;
                case 2:
                    ProgPrac2.run(input);
                    break;
                case 3:
                    ProgPrac3.run(input);
                    break;
                case 4:
                    ProgPrac4.run(input);
                    break;
                case 5:
                    ProgPrac5.run(input);
                    break;
                case 6:
                    ProgPrac6.run(input);
                    break;
                case 7:
                    ProgPrac7.run(input);
                    break;
                case 8:
                    ProgPrac8.run(input);
                    break;
                case 9:
                    ProgPrac9.run(input);
                    break;
                case 10:
                    ProgPrac10.run(input);
                    break;
                default:
                    System.out.println("Goodbye.");
                    break;
            }
            System.out.println();
        } while (choice != 0);

        input.close();
    }
}
// Program 1
class ProgPrac1 {

    static void run(Scanner input) {

        int studentCount = ProgPracAll.readNumber(input, "Students: ", 1, 50);
        int[] scores = new int[studentCount];

        for (int i = 0; i < studentCount; i++) {
            scores[i] = ProgPracAll.readNumber(input, "Score " + (i + 1) + ": ", 0, 100);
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
    }
}
// Program 2
class ProgPrac2 {

    static void run(Scanner input) {

        String[] names = {"Notebook", "Pen", "Folder", "USB"};
        int[] stock = new int[4];
        int[] reorder = {5, 10, 5, 2};
        int[] target = {20, 30, 20, 10};

        for (int i = 0; i < names.length; i++) {
            stock[i] = ProgPracAll.readNumber(input, names[i] + " stock: ", 0, 10000);
        }

        int totalStock = 0;
        int totalOrder = 0;

        for (int i = 0; i < names.length; i++) {
            int suggestedOrder = 0;

            if (stock[i] <= reorder[i]) {
                suggestedOrder = target[i] - stock[i];
            }

            totalStock += stock[i];
            totalOrder += suggestedOrder;

            System.out.println(names[i] + " stock=" + stock[i] + " order=" + suggestedOrder);
        }

        System.out.println("Total stock: " + totalStock);
        System.out.println("Total suggested order: " + totalOrder);
    }
}
// Program 3
class ProgPrac3 {

    static void run(Scanner input) {

        int[][] sales = new int[3][5];

        for (int branch = 0; branch < 3; branch++) {
            for (int day = 0; day < 5; day++) {
                sales[branch][day] = ProgPracAll.readNumber(input,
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
    }
}
// Program 4
class ProgPrac4 {

    static void showSeats(int[][] seats) {
        for (int row = 0; row < 4; row++) {
            for (int column = 0; column < 5; column++) {
                System.out.print(seats[row][column] + " ");
            }
            System.out.println();
        }
    }

    static int countAvailable(int[][] seats) {
        int available = 0;
        for (int row = 0; row < 4; row++) {
            for (int column = 0; column < 5; column++) {
                if (seats[row][column] == 0) {
                    available++;
                }
            }
        }
        return available;
    }

    static void run(Scanner input) {

        int[][] seats = new int[4][5];
        int choice;

        showSeats(seats);
        System.out.println("Available: " + countAvailable(seats));

        do {
            System.out.println("1 Book 2 Cancel 3 Display 0 Exit");
            choice = ProgPracAll.readNumber(input, "Choice: ", 0, 3);

            if (choice == 1 || choice == 2) {
                int row = ProgPracAll.readNumber(input, "Row: ", 1, 4) - 1;
                int column = ProgPracAll.readNumber(input, "Column: ", 1, 5) - 1;

                if (choice == 1) {
                    if (seats[row][column] == 1) {
                        System.out.println("Seat is already booked.");
                    } else {
                        seats[row][column] = 1;
                    }
                } else {
                    if (seats[row][column] == 0) {
                        System.out.println("Seat is already empty.");
                    } else {
                        seats[row][column] = 0;
                    }
                }

                showSeats(seats);
                System.out.println("Available: " + countAvailable(seats));
            } else if (choice == 3) {
                showSeats(seats);
                System.out.println("Available: " + countAvailable(seats));
            }
        } while (choice != 0);
    }
}
// Program 5
class ProgPrac5 {

    static void run(Scanner input) {

        int[][] temperatures = new int[3][4];

        for (int sensor = 0; sensor < 3; sensor++) {
            int sensorTotal = 0;

            for (int period = 0; period < 4; period++) {
                temperatures[sensor][period] = ProgPracAll.readNumber(input,
                        "Sensor " + (sensor + 1) + " period " + (period + 1) + ": ", -20, 60);
                sensorTotal += temperatures[sensor][period];
            }

            double sensorAverage = (double) sensorTotal / 4;
            System.out.printf("Sensor %d average: %.2f%n", sensor + 1, sensorAverage);
        }

        int maximum = temperatures[0][0];
        for (int sensor = 0; sensor < 3; sensor++) {
            for (int period = 0; period < 4; period++) {
                if (temperatures[sensor][period] > maximum) {
                    maximum = temperatures[sensor][period];
                }
            }
        }

        System.out.println("Maximum temperature: " + maximum);

        boolean hasAlert = false;
        for (int sensor = 0; sensor < 3; sensor++) {
            for (int period = 0; period < 4; period++) {
                if (temperatures[sensor][period] > 35) {
                    System.out.println("ALERT sensor " + (sensor + 1) + " period " + (period + 1)
                            + " temperature " + temperatures[sensor][period]);
                    hasAlert = true;
                }
            }
        }

        if (!hasAlert) {
            System.out.println("No alerts.");
        }

        for (int sensor = 0; sensor < 3; sensor++) {
            for (int period = 0; period < 4; period++) {
                if (temperatures[sensor][period] == maximum) {
                    System.out.println("Maximum at sensor " + (sensor + 1) + " period " + (period + 1));
                }
            }
        }
    }
}
// Program 6
class ProgPrac6 {
    static String pesos(long centavos) {
        return String.format("%d.%02d", centavos / 100, centavos % 100);
    }

    static void showProducts(String[] names, int[] prices, int[] stock, int[] cart) {
        for (int i = 0; i < names.length; i++) {
            System.out.println((i + 1) + " " + names[i] + " PHP " + prices[i] + " stock=" + stock[i] + " cart=" + cart[i]);
        }
    }

    static int getSubtotal(int[] prices, int[] cart) {
        int subtotal = 0;
        for (int i = 0; i < cart.length; i++) {
            subtotal += prices[i] * cart[i];
        }
        return subtotal;
    }

    static long getDiscount(long subtotalCentavos, int subtotal) {
        if (subtotal >= 1000) {
            return (subtotalCentavos * 10 + 50) / 100;
        }
        return 0;
    }

    static void run(Scanner input) {

        String[] names = {"USB", "Notebook", "Pen", "Folder"};
        int[] prices = {350, 200, 20, 15};
        int[] stock = {10, 10, 20, 20};
        int[] cart = new int[4];
        boolean selling = true;

        while (selling) {
            showProducts(names, prices, stock, cart);
            System.out.println("1 Add 2 Remove 3 View 4 Pay 0 Cancel");
            int choice = ProgPracAll.readNumber(input, "Choice: ", 0, 4);

            if (choice == 1) {
                int product = ProgPracAll.readNumber(input, "Product number: ", 1, 4) - 1;
                int quantity = ProgPracAll.readNumber(input, "Quantity: ", 1, 10000);
                if (cart[product] + quantity > stock[product]) {
                    System.out.println("Not enough stock. You can still add " + (stock[product] - cart[product]) + ".");
                } else {
                    cart[product] += quantity;
                    System.out.println("Added " + quantity + " " + names[product] + ".");
                }
            } else if (choice == 2) {
                int product = ProgPracAll.readNumber(input, "Product number: ", 1, 4) - 1;
                int quantity = ProgPracAll.readNumber(input, "Quantity: ", 1, 10000);
                if (quantity > cart[product]) {
                    System.out.println("Cannot remove more than the " + cart[product] + " in the cart.");
                } else {
                    cart[product] -= quantity;
                    System.out.println("Removed " + quantity + " " + names[product] + ".");
                }
            } else if (choice == 3) {
                int subtotal = getSubtotal(prices, cart);
                long subtotalCentavos = subtotal * 100L;
                long discount = getDiscount(subtotalCentavos, subtotal);
                boolean empty = true;
                for (int i = 0; i < cart.length; i++) {
                    if (cart[i] > 0) {
                        empty = false;
                        System.out.println(names[i] + " x " + cart[i] + " = PHP " + (cart[i] * prices[i]));
                    }
                }
                if (empty) {
                    System.out.println("Cart is empty.");
                } else {
                    System.out.println("Subtotal PHP " + pesos(subtotalCentavos) + " Discount PHP " + pesos(discount) + " Total PHP " + pesos(subtotalCentavos - discount));
                }
            } else if (choice == 4) {
                int subtotal = getSubtotal(prices, cart);
                if (subtotal == 0) {
                    System.out.println("Cart is empty. Cannot check out.");
                } else {
                    long subtotalCentavos = subtotal * 100L;
                    long discount = getDiscount(subtotalCentavos, subtotal);
                    long total = subtotalCentavos - discount;
                    System.out.println("Subtotal PHP " + pesos(subtotalCentavos) + " Discount PHP " + pesos(discount) + " Total PHP " + pesos(total));
                    int cash = ProgPracAll.readNumber(input, "Cash payment in whole pesos: ", 0, 1000000);
                    long cashCentavos = cash * 100L;
                    if (cashCentavos < total) {
                        System.out.println("Insufficient payment. Cart and stock unchanged.");
                    } else {
                        for (int i = 0; i < cart.length; i++) {
                            stock[i] -= cart[i];
                        }
                        System.out.println("RECEIPT");
                        for (int i = 0; i < cart.length; i++) {
                            if (cart[i] > 0) {
                                System.out.println(names[i] + " x " + cart[i] + " remaining stock=" + stock[i]);
                            }
                        }
                        System.out.println("Paid PHP " + pesos(cashCentavos) + " Change PHP " + pesos(cashCentavos - total));
                        selling = false;
                    }
                }
            } else {
                System.out.println("Sale cancelled. Stock unchanged.");
                selling = false;
            }
        }
    }
}
// Program 7
class ProgPrac7 {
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

    static void run(Scanner input) {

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
            int choice = ProgPracAll.readNumber(input, "Choice: ", 0, 3);

            if (choice == 1) {
                int source = ProgPracAll.readNumber(input, "Source warehouse: ", 1, 3) - 1;
                int destination = ProgPracAll.readNumber(input, "Destination warehouse: ", 1, 3) - 1;
                int product = ProgPracAll.readNumber(input, "Product: ", 1, 4) - 1;
                int quantity = ProgPracAll.readNumber(input, "Quantity: ", 1, 1000);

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
    }
}
// Program 8
class ProgPrac8 {
    static void run(Scanner input) {

        int students = ProgPracAll.readNumber(input, "Students: ", 2, 10);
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
                marks[s][j] = ProgPracAll.readNumber(input, "Student " + (s + 1) + " subject " + (j + 1) + ": ", 0, 100);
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
    }
}
// Program 9
class ProgPrac9 {
    static void showSeats(int[][] seats) {
        for (int r = 0; r < seats.length; r++) {
            for (int c = 0; c < seats[r].length; c++) {
                System.out.print(String.format("%2d", seats[r][c]));
            }
            System.out.println();
        }
    }

    static int countAvailable(int[][] seats) {
        int count = 0;
        for (int r = 0; r < seats.length; r++) {
            for (int c = 0; c < seats[r].length; c++) {
                if (seats[r][c] == 0) {
                    count++;
                }
            }
        }
        return count;
    }

    static void run(Scanner input) {

        int[][] seats = new int[5][8];
        int nextId = 1;
        boolean running = true;

        while (running) {
            System.out.println("1 Book group 2 Cancel ID 3 Display 0 Exit");
            int choice = ProgPracAll.readNumber(input, "Choice: ", 0, 3);

            if (choice == 1) {
                int groupSize = ProgPracAll.readNumber(input, "Group size: ", 1, 8);
                int foundRow = -1;
                int foundStart = -1;

                for (int r = 0; r < 5 && foundRow == -1; r++) {
                    for (int start = 0; start + groupSize <= 8 && foundRow == -1; start++) {
                        boolean allFree = true;
                        for (int c = start; c < start + groupSize; c++) {
                            if (seats[r][c] != 0) {
                                allFree = false;
                            }
                        }
                        if (allFree) {
                            foundRow = r;
                            foundStart = start;
                        }
                    }
                }

                if (foundRow == -1) {
                    System.out.println("No block of " + groupSize + " consecutive seats is available. Nothing changed.");
                } else {
                    for (int c = foundStart; c < foundStart + groupSize; c++) {
                        seats[foundRow][c] = nextId;
                    }
                    System.out.println("Booking " + nextId + " row " + (foundRow + 1) + " seats " + (foundStart + 1) + " to " + (foundStart + groupSize));
                    nextId++;
                    showSeats(seats);
                    System.out.println("Available seats: " + countAvailable(seats));
                }
            } else if (choice == 2) {
                int bookingId = ProgPracAll.readNumber(input, "Booking ID: ", 1, Integer.MAX_VALUE);
                int cancelled = 0;
                if (bookingId >= nextId) {
                    System.out.println("Unknown booking ID.");
                } else {
                    for (int r = 0; r < 5; r++) {
                        for (int c = 0; c < 8; c++) {
                            if (seats[r][c] == bookingId) {
                                seats[r][c] = 0;
                                cancelled++;
                            }
                        }
                    }
                    if (cancelled == 0) {
                        System.out.println("Booking ID " + bookingId + " is already cancelled.");
                    } else {
                        System.out.println("Cancelled seats: " + cancelled);
                        showSeats(seats);
                        System.out.println("Available seats: " + countAvailable(seats));
                    }
                }
            } else if (choice == 3) {
                showSeats(seats);
                System.out.println("Available seats: " + countAvailable(seats));
            } else {
                running = false;
            }
        }
    }
}
// Program 10
class ProgPrac10 {
    static void run(Scanner input) {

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
                received[p][d] = ProgPracAll.readNumber(input, "Delivery: ", 0, 1000);
                demand[p][d] = ProgPracAll.readNumber(input, "Demand: ", 0, 1000);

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
    }
}
