import java.util.Scanner;

public class ProgPrac9 {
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

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[][] seats = new int[5][8];
        int nextId = 1;
        boolean running = true;

        while (running) {
            System.out.println("1 Book group 2 Cancel ID 3 Display 0 Exit");
            int choice = readNumber(input, "Choice: ", 0, 3);

            if (choice == 1) {
                int groupSize = readNumber(input, "Group size: ", 1, 8);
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
                int bookingId = readNumber(input, "Booking ID: ", 1, Integer.MAX_VALUE);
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

        input.close();
    }
}
