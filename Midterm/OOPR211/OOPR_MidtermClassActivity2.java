import java.util.Scanner;

public class OOPR_MidtermLabActivity2 {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);

        String name;
        System.out.print("Enter name: ");
        name = input.nextLine();

        System.out.println("------------------------");
        System.out.println("\tWelcome " + name);
        System.out.println("------------------------\n");

        int pages, pagesRead, pagesLeft, daysLeft, day, month, year, dayA, monthA, yearA;
        int issuedKey, dueKey, curDay, curMonth, curYear, monthDays;

        System.out.print("How many pages does the book have? ");
        while (!input.hasNextInt()) {
            System.out.print("Invalid! Enter a whole number only: ");
            input.next();
        }
        pages = input.nextInt();

        do {
            System.out.print("How many pages have you read? ");
            while (!input.hasNextInt()) {
                System.out.print("Invalid! Enter a whole number only: ");
                input.next();
            }
            pagesRead = input.nextInt();

            if (pagesRead > pages) {
                System.out.println("Pages read cannot be more than the total pages (" + pages + "). Try again.\n");
            }
        } while (pagesRead > pages);

        System.out.print("Issued Date (MM DD YYYY): ");
        while (!input.hasNextInt()) {
            System.out.print("Invalid! Enter a whole number only: ");
            input.next();
        }
        month = input.nextInt();
        while (!input.hasNextInt()) {
            System.out.print("Invalid! Enter a whole number only: ");
            input.next();
        }
        day = input.nextInt();
        while (!input.hasNextInt()) {
            System.out.print("Invalid! Enter a whole number only: ");
            input.next();
        }
        year = input.nextInt();

        issuedKey = year * 10000 + month * 100 + day;

        do {
            System.out.print("Due Date (MM DD YYYY): ");
            while (!input.hasNextInt()) {
                System.out.print("Invalid! Enter a whole number only: ");
                input.next();
            }
            monthA = input.nextInt();
            while (!input.hasNextInt()) {
                System.out.print("Invalid! Enter a whole number only: ");
                input.next();
            }
            dayA = input.nextInt();
            while (!input.hasNextInt()) {
                System.out.print("Invalid! Enter a whole number only: ");
                input.next();
            }
            yearA = input.nextInt();

            dueKey = yearA * 10000 + monthA * 100 + dayA;

            if (dueKey < issuedKey) {
                System.out.println("Due date cannot be earlier than the issued date. Try again.\n");
            }
        } while (dueKey < issuedKey);

        curDay = day;
        curMonth = month;
        curYear = year;
        daysLeft = 0;

        while (curYear * 10000 + curMonth * 100 + curDay < dueKey) {

            if (curMonth == 2) {
                if ((curYear % 4 == 0 && curYear % 100 != 0) || curYear % 400 == 0) {
                    monthDays = 29;
                } else {
                    monthDays = 28;
                }
            } else if (curMonth == 4 || curMonth == 6 || curMonth == 9 || curMonth == 11) {
                monthDays = 30;
            } else {
                monthDays = 31;
            }
            curDay++;
            if (curDay > monthDays) {
                curDay = 1;
                curMonth++;
                if (curMonth > 12) {
                    curMonth = 1;
                    curYear++;
                }
            }
            daysLeft++;
        }

        pagesLeft = pages - pagesRead;
        int pagesDaily = pagesLeft / daysLeft;
        float percent = (float)pagesRead / (float)pages * 100;
        System.out.println("\n================================================");
        System.out.println("You have read " + percent + "% " + "of the book.");
        System.out.println("Days remaining until due date: " + daysLeft);
        System.out.println("You should read " + pagesDaily + " page/s a day in " + daysLeft + " day/s!");
        System.out.println("================================================");

    }
}
