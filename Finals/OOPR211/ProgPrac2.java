import java.util.Scanner;

public class ProgPrac2 {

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

        String[] names = {"Notebook", "Pen", "Folder", "USB"};
        int[] stock = new int[4];
        int[] reorder = {5, 10, 5, 2};
        int[] target = {20, 30, 20, 10};

        for (int i = 0; i < names.length; i++) {
            stock[i] = readNumber(input, names[i] + " stock: ", 0, 10000);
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

        input.close();
    }
}
