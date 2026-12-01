import java.util.Scanner;

public class ProgPrac5 {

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

        int[][] temperatures = new int[3][4];

        for (int sensor = 0; sensor < 3; sensor++) {
            int sensorTotal = 0;

            for (int period = 0; period < 4; period++) {
                temperatures[sensor][period] = readNumber(input,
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

        input.close();
    }
}
