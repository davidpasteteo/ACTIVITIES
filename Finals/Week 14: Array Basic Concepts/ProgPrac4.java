import java.util.Scanner;

public class ProgPrac4 {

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

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[][] seats = new int[4][5];
        int choice;

        showSeats(seats);
        System.out.println("Available: " + countAvailable(seats));

        do {
            System.out.println("1 Book 2 Cancel 3 Display 0 Exit");
            choice = readNumber(input, "Choice: ", 0, 3);

            if (choice == 1 || choice == 2) {
                int row = readNumber(input, "Row: ", 1, 4) - 1;
                int column = readNumber(input, "Column: ", 1, 5) - 1;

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

        input.close();
    }
}
