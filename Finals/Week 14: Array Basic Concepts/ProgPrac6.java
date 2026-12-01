import java.util.Scanner;

public class ProgPrac6 {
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

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] names = {"USB", "Notebook", "Pen", "Folder"};
        int[] prices = {350, 200, 20, 15};
        int[] stock = {10, 10, 20, 20};
        int[] cart = new int[4];
        boolean selling = true;

        while (selling) {
            showProducts(names, prices, stock, cart);
            System.out.println("1 Add 2 Remove 3 View 4 Pay 0 Cancel");
            int choice = readNumber(input, "Choice: ", 0, 4);

            if (choice == 1) {
                int product = readNumber(input, "Product number: ", 1, 4) - 1;
                int quantity = readNumber(input, "Quantity: ", 1, 10000);
                if (cart[product] + quantity > stock[product]) {
                    System.out.println("Not enough stock. You can still add " + (stock[product] - cart[product]) + ".");
                } else {
                    cart[product] += quantity;
                    System.out.println("Added " + quantity + " " + names[product] + ".");
                }
            } else if (choice == 2) {
                int product = readNumber(input, "Product number: ", 1, 4) - 1;
                int quantity = readNumber(input, "Quantity: ", 1, 10000);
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
                    int cash = readNumber(input, "Cash payment in whole pesos: ", 0, 1000000);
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

        input.close();
    }
}
