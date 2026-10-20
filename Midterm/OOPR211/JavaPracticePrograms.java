import java.util.Scanner;

public class JavaPracticePrograms {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int rows;
        int inputNum;
        int arrSize;
        int searchVal;

        do {
            System.out.print("Enter the pattern size (1 or more): ");
            rows = sc.nextInt();
        } while (rows < 1);

        do {
            System.out.print("Enter a number from 1 to 3999: ");
            inputNum = sc.nextInt();
        } while (inputNum < 1 || inputNum > 3999);

        do {
            System.out.print("How many elements does the array have? ");
            arrSize = sc.nextInt();
        } while (arrSize < 1);

        int[] arr = new int[arrSize];
        System.out.println("Enter " + arrSize + " integers:");
        for (int i = 0; i < arrSize; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the value to search for: ");
        searchVal = sc.nextInt();
        sc.close();

        int[] sorted = new int[arrSize];
        for (int i = 0; i < arrSize; i++) {
            sorted[i] = arr[i];
        }
        for (int i = 0; i < arrSize - 1; i++) {
            for (int j = i + 1; j < arrSize; j++) {
                if (sorted[i] > sorted[j]) {
                    int temp = sorted[i];
                    sorted[i] = sorted[j];
                    sorted[j] = temp;
                }
            }
        }

        System.out.println("\n----------------- OUTPUT -----------------");

        // Odd numbers between 1 - 100: display, sum, and count
        {
            System.out.println("\n=== Odd numbers between 1 and 100 ===");
            int sum = 0, count = 0;
            for (int i = 1; i <= 100; i++) {
                if (i % 2 != 0) {
                    System.out.print(i + " ");
                    sum += i;
                    count++;
                }
            }
            System.out.println();
            System.out.println("Sum of the odd numbers: " + sum);
            System.out.println("Count of the odd numbers: " + count);
        }

        // Sum of the first n numbers
        {
            System.out.println("\n=== Sum of the first " + rows + " numbers ===");
            int sum = 0;
            for (int i = 1; i <= rows; i++) {
                sum = sum + i;
            }
            System.out.println("The sum of " + rows + " numbers is: " + sum);
        }

        // Sum of the digits of a number
        {
            System.out.println("\n=== Sum of the digits ===");
            int number = 251025, temp = number, rem, sum = 0;
            while (temp > 0) {
                rem = temp % 10;
                sum = sum + rem;
                temp = temp / 10;
            }
            System.out.println("Sum of digits of " + number + " is " + sum);
        }

        // Electricity bill
        {
            System.out.println("\n=== Electricity bill ===");
            int units = 123;
            int bill;
            if (units > 300) {
                bill = units * 8;
            } else if (units >= 200) {
                bill = units * 6;
            } else if (units > 100) {
                bill = units * 5;
            } else {
                bill = 0;
            }
            System.out.println("CHENNAI ELECTRICITY LTD, CHENNAI");
            System.out.println("Units Consumed : " + units);
            System.out.println("Total Bill : " + bill);
        }

        // Armstrong number
        {
            System.out.println("\n=== Armstrong number ===");
            int number = 153, temp = number, digits = 0, sum = 0;
            while (temp > 0) {          // count the digits
                digits++;
                temp = temp / 10;
            }
            temp = number;
            while (temp > 0) {          // add each digit raised to the number of digits
                int rem = temp % 10;
                int power = 1;
                for (int k = 0; k < digits; k++) {
                    power = power * rem;
                }
                sum = sum + power;
                temp = temp / 10;
            }
            if (number == sum) {
                System.out.println("Given number is an Armstrong number: " + number);
            } else {
                System.out.println("Given number is not an Armstrong number: " + number);
            }
        }

        // Armstrong numbers between 1 and 1000
        {
            System.out.println("\n=== Armstrong numbers from 1 to 1000 ===");
            for (int i = 1; i <= 1000; i++) {
                int temp = i, digits = 0, sum = 0;
                while (temp > 0) {
                    digits++;
                    temp = temp / 10;
                }
                temp = i;
                while (temp > 0) {
                    int rem = temp % 10;
                    int power = 1;
                    for (int k = 0; k < digits; k++) {
                        power = power * rem;
                    }
                    sum = sum + power;
                    temp = temp / 10;
                }
                if (sum == i) {
                    System.out.print(i + " ");
                }
            }
            System.out.println();
        }

        // Print the given number in words
        {
            System.out.println("\n=== Number in words ===");
            String[] ones = { "", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight",
                    "Nine", "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen",
                    "Sixteen", "Seventeen", "Eighteen", "Nineteen" };
            String[] tens = { "", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy",
                    "Eighty", "Ninety" };
            String words = "";
            int temp = inputNum;
            if (temp >= 1000) {
                words = words + ones[temp / 1000] + " Thousand ";
                temp = temp % 1000;
            }
            if (temp >= 100) {
                words = words + ones[temp / 100] + " Hundred ";
                temp = temp % 100;
            }
            if (temp >= 20) {
                words = words + tens[temp / 10] + " ";
                temp = temp % 10;
            }
            if (temp > 0) {
                words = words + ones[temp];
            }
            System.out.println(inputNum + " ---> " + words.trim());
        }

        // Integer to Roman numerals
        {
            System.out.println("\n=== Integer to Roman numeral ===");
            int[] values = { 1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1 };
            String[] symbols = { "M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I" };
            int remaining = inputNum;
            String roman = "";
            for (int i = 0; i < values.length; i++) {
                while (remaining >= values[i]) {
                    roman = roman + symbols[i];
                    remaining = remaining - values[i];
                }
            }
            System.out.println(inputNum + " ---> " + roman);
        }

        // Palindrome number
        {
            System.out.println("\n=== Palindrome number check ===");
            int n = 121, pal = n, r, rev = 0;
            while (n > 0) {
                r = n % 10;
                rev = rev * 10 + r;
                n = n / 10;
            }
            if (rev == pal) {
                System.out.println("The given number " + pal + " is a palindrome");
            } else {
                System.out.println("The given number " + pal + " is not a palindrome");
            }
        }

        // Palindrome numbers up to N
        {
            System.out.println("\n=== Palindrome numbers from 1 to 50 ===");
            int limit = 50;
            for (int i = 1; i <= limit; i++) {
                int n = i, b, rev = 0;
                while (n > 0) {
                    b = n % 10;
                    rev = rev * 10 + b;
                    n = n / 10;
                }
                if (rev == i) {
                    System.out.print(i + " ");
                }
            }
            System.out.println();
        }

        // Prime numbers from 1 to 100, with their sum and average
        {
            System.out.println("\n=== Prime numbers from 1 to 100 ===");
            int sum = 0, count = 0;
            for (int i = 1; i <= 100; i++) {
                int counter = 0;
                for (int num = i; num >= 1; num--) {
                    if (i % num == 0) {
                        counter++;
                    }
                }
                if (counter == 2) {
                    System.out.print(i + " ");
                    sum = sum + i;
                    count++;
                }
            }
            System.out.println();
            System.out.println("Sum of the prime numbers: " + sum);
            System.out.println("Average of the prime numbers: " + (double) sum / count);
        }

        // HCF and LCM
        {
            System.out.println("\n=== HCF and LCM ===");
            int x = 6, y = 10, a = x, b = y, t;
            while (b != 0) {
                t = b;
                b = a % b;
                a = t;
            }
            int hcf = a;
            int lcm = (x * y) / hcf;
            System.out.println("HCF and LCM of " + x + " and " + y + " is:");
            System.out.println("HCF = " + hcf);
            System.out.println("LCM = " + lcm);
        }

        // Volume of a cube
        {
            System.out.println("\n=== Volume of a cube ===");
            int side = 5;
            float volume = side * side * side;
            System.out.println("Volume of cube: " + volume);
        }

        // Reverse of a given number
        {
            System.out.println("\n=== Reverse of a number ===");
            int num = 1234, no = num, rev = 0;
            while (num > 0) {
                int rem = num % 10;
                rev = rem + (rev * 10);
                num = num / 10;
            }
            System.out.println("Number = " + no);
            System.out.println("Reverse = " + rev);
        }

        // ============================================================
        //  PATTERNS (all use the pattern size entered at the start)
        // ============================================================

        // Right triangle of stars
        {
            System.out.println("\n=== Star pattern 1: right triangle ===");
            for (int i = 1; i <= rows; i++) {
                for (int j = 1; j <= i; j++) {
                    System.out.print("* ");
                }
                System.out.println();
            }
        }

        // Centered star pyramid
        {
            System.out.println("\n=== Star pattern 2: centered pyramid ===");
            for (int i = 1; i <= rows; i++) {
                for (int s = 1; s <= (rows - i) * 2; s++) {
                    System.out.print(" ");
                }
                for (int j = 1; j <= i; j++) {
                    System.out.print("* ");
                }
                System.out.println();
            }
        }

        // Different pattern 1 (stars with a gap in the middle)
        {
            System.out.println("\n=== Star pattern 3: split triangles ===");
            for (int i = rows; i >= 1; i--) {
                for (int j = 1; j <= i; j++) {
                    System.out.print("*");
                }
                if (i != rows) {
                    for (int k = 1; k <= 2 * (rows - i) - 1; k++) {
                        System.out.print(" ");
                    }
                }
                int rightStars = (i == rows) ? i - 1 : i;
                for (int l = 1; l <= rightStars; l++) {
                    System.out.print("*");
                }
                System.out.println();
            }
            for (int i = 1; i <= rows; i++) {
                for (int j = 1; j <= i; j++) {
                    System.out.print("*");
                }
                if (i != rows) {
                    for (int k = 1; k <= 2 * (rows - i) - 1; k++) {
                        System.out.print(" ");
                    }
                }
                int rightStars = (i == rows) ? i - 1 : i;
                for (int l = 1; l <= rightStars; l++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        }

        // Floyd's triangle
        {
            System.out.println("\n=== Floyd's triangle ===");
            int count = 1;
            for (int i = 1; i <= rows; i++) {
                for (int j = 1; j <= i; j++) {
                    System.out.print(count + " ");
                    count++;
                }
                System.out.println();
            }
        }

        // Numbers in a sequence
        {
            System.out.println("\n=== Number sequence ===");
            int a = 3, b = 4;
            for (int i = 1; i <= rows; i++) {
                int c = a + b;
                System.out.println(a + " " + b + " " + c);
                a = c;
                b = b + 1;
            }
        }

        // Number pyramid: 1, 121, 12321, ...
        {
            System.out.println("\n=== Number pattern: 1, 121, 12321 ===");
            for (int i = 1; i <= rows; i++) {
                for (int j = 1; j <= i; j++) {
                    System.out.print(j);
                }
                for (int j = i - 1; j >= 1; j--) {
                    System.out.print(j);
                }
                System.out.println();
            }
        }

        // Continuous numbers in a triangle
        {
            System.out.println("\n=== Number pattern: continuous numbers ===");
            int count = 1;
            for (int i = 1; i <= rows; i++) {
                for (int j = 1; j <= i; j++) {
                    System.out.print(count + " ");
                    count++;
                }
                System.out.println();
            }
        }

        // Number triangle: 1, 1 2, 1 2 3, ...
        {
            System.out.println("\n=== Number pattern: 1, 1 2, 1 2 3 ===");
            for (int i = 1; i <= rows; i++) {
                for (int j = 1; j <= i; j++) {
                    System.out.print(j + " ");
                }
                System.out.println();
            }
        }

        // Number arrow
        {
            System.out.println("\n=== Number pattern: arrow ===");
            for (int i = 1; i <= rows; i++) {
                for (int j = 1; j <= i; j++) {
                    System.out.print(j + " ");
                }
                System.out.println();
            }
            for (int i = rows - 1; i >= 1; i--) {
                for (int j = 1; j <= i; j++) {
                    System.out.print(j + " ");
                }
                System.out.println();
            }
        }

        // Number pyramid: 1, 212, 32123, ...
        {
            System.out.println("\n=== Number pattern: 1, 212, 32123 ===");
            for (int i = 1; i <= rows; i++) {
                for (int s = 1; s <= rows - i; s++) {
                    System.out.print(" ");
                }
                for (int k = i; k >= 1; k--) {
                    System.out.print(k);
                }
                for (int l = 2; l <= i; l++) {
                    System.out.print(l);
                }
                System.out.println();
            }
        }

        // Inverted star triangle
        {
            System.out.println("\n=== Star pattern 4: inverted triangle ===");
            for (int i = rows; i >= 1; i--) {
                for (int j = 1; j <= i; j++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        }

        // Stars with a gap, growing
        {
            System.out.println("\n=== Star pattern 5: growing with a gap ===");
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j <= i; j++) {
                    System.out.print("*");
                }
                for (int s = 1; s <= rows - i - 1; s++) {
                    System.out.print(" ");
                }
                for (int k = 0; k <= i; k++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        }

        // Diamond of stars
        {
            System.out.println("\n=== Star pattern 6: diamond ===");
            for (int i = 1; i <= rows; i++) {
                for (int s = 1; s <= rows - i; s++) {
                    System.out.print(" ");
                }
                for (int k = 1; k <= 2 * i - 1; k++) {
                    System.out.print("*");
                }
                System.out.println();
            }
            for (int i = rows - 1; i >= 1; i--) {
                for (int s = 1; s <= rows - i; s++) {
                    System.out.print(" ");
                }
                for (int k = 1; k <= 2 * i - 1; k++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        }

        // ============================================================
        //  ARRAY PROGRAMS (use the array entered at the start)
        // ============================================================
        System.out.print("\nThe given array is: ");
        for (int i = 0; i < arrSize; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        // Largest number in the array
        {
            System.out.println("\n=== Largest number ===");
            int max = arr[0];
            for (int i = 1; i < arrSize; i++) {
                if (arr[i] > max) {
                    max = arr[i];
                }
            }
            System.out.println("Largest number: " + max);
        }

        // Second largest number in the array
        {
            System.out.println("\n=== Second largest number ===");
            int largest = arr[0];
            int second = 0;
            boolean hasSecond = false;
            for (int i = 1; i < arrSize; i++) {
                if (arr[i] > largest) {
                    second = largest;
                    hasSecond = true;
                    largest = arr[i];
                } else if (arr[i] < largest && (!hasSecond || arr[i] > second)) {
                    second = arr[i];
                    hasSecond = true;
                }
            }
            if (hasSecond) {
                System.out.println("Second largest number: " + second);
            } else {
                System.out.println("There is no second largest number (all values are the same).");
            }
        }

        // Largest and smallest number
        {
            System.out.println("\n=== Largest and smallest number ===");
            int min = arr[0];
            int max = arr[0];
            for (int i = 1; i < arrSize; i++) {
                if (arr[i] > max) {
                    max = arr[i];
                }
                if (arr[i] < min) {
                    min = arr[i];
                }
            }
            System.out.println("Largest number: " + max);
            System.out.println("Smallest number: " + min);
            System.out.println("Difference between largest and smallest: " + (max - min));
        }

        // Index of the largest number
        {
            System.out.println("\n=== Index of the largest number ===");
            int max = arr[0];
            int index = 0;
            for (int i = 1; i < arrSize; i++) {
                if (arr[i] > max) {
                    max = arr[i];
                    index = i;
                }
            }
            System.out.println("Index position of the largest value: " + index);
        }

        // Index of the smallest number
        {
            System.out.println("\n=== Index of the smallest number ===");
            int min = arr[0];
            int index = 0;
            for (int i = 1; i < arrSize; i++) {
                if (arr[i] < min) {
                    min = arr[i];
                    index = i;
                }
            }
            System.out.println("Index position of the smallest value: " + index);
        }

        // Remove duplicate elements (uses the sorted copy)
        {
            System.out.println("\n=== Remove duplicate elements ===");
            int[] unique = new int[arrSize];
            int uCount = 0;
            for (int i = 0; i < arrSize; i++) {
                if (i == 0 || sorted[i] != sorted[i - 1]) {
                    unique[uCount] = sorted[i];
                    uCount++;
                }
            }
            System.out.print("Without duplicates: ");
            for (int i = 0; i < uCount; i++) {
                System.out.print(unique[i] + " ");
            }
            System.out.println();
        }

        // Odd and even numbers (uses the sorted copy)
        {
            System.out.println("\n=== Odd and even numbers ===");
            System.out.print("Sorted numbers:");
            for (int i = 0; i < arrSize; i++) {
                System.out.print(" " + sorted[i]);
            }
            System.out.print("\nOdd numbers:");
            for (int i = 0; i < arrSize; i++) {
                if (sorted[i] % 2 != 0) {
                    System.out.print(" " + sorted[i]);
                }
            }
            System.out.print("\nEven numbers:");
            for (int i = 0; i < arrSize; i++) {
                if (sorted[i] % 2 == 0) {
                    System.out.print(" " + sorted[i]);
                }
            }
            System.out.println();
        }

        // Linear search
        {
            System.out.println("\n=== Linear search ===");
            boolean found = false;
            for (int i = 0; i < arrSize; i++) {
                if (arr[i] == searchVal) {
                    System.out.println(searchVal + " is present at location " + (i + 1));
                    found = true;
                    break;
                }
            }
            if (!found) {
                System.out.println(searchVal + " does not exist in the array.");
            }
        }

        // Binary search (on the sorted copy)
        {
            System.out.println("\n=== Binary search (sorted array) ===");
            int first = 0;
            int last = arrSize - 1;
            boolean found = false;
            while (first <= last) {
                int middle = (first + last) / 2;
                if (sorted[middle] == searchVal) {
                    System.out.println(searchVal + " found at location " + (middle + 1) + " of the sorted array.");
                    found = true;
                    break;
                } else if (sorted[middle] < searchVal) {
                    first = middle + 1;
                } else {
                    last = middle - 1;
                }
            }
            if (!found) {
                System.out.println(searchVal + " is not found.");
            }
        }

        // ============================================================
        //  MATRIX PROGRAMS
        // ============================================================

        // Add two matrices
        {
            System.out.println("\n=== Matrix addition ===");
            int[][] a = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
            int[][] b = { { 10, 11, 12 }, { 13, 14, 15 }, { 16, 17, 18 } };
            int[][] c = new int[3][3];

            if (a.length == b.length && a[0].length == b[0].length) {
                for (int i = 0; i < a.length; i++) {
                    for (int j = 0; j < a[i].length; j++) {
                        c[i][j] = a[i][j] + b[i][j];
                    }
                }

                System.out.println("Matrix A:");
                for (int i = 0; i < a.length; i++) {
                    for (int j = 0; j < a[i].length; j++) {
                        System.out.print(a[i][j] + " ");
                    }
                    System.out.println();
                }
                System.out.println("Matrix B:");
                for (int i = 0; i < b.length; i++) {
                    for (int j = 0; j < b[i].length; j++) {
                        System.out.print(b[i][j] + " ");
                    }
                    System.out.println();
                }
                System.out.println("A + B:");
                for (int i = 0; i < c.length; i++) {
                    for (int j = 0; j < c[i].length; j++) {
                        System.out.print(c[i][j] + " ");
                    }
                    System.out.println();
                }
            } else {
                System.out.println("Matrix A and B are not the same size");
            }
        }

        // Null matrix check
        {
            System.out.println("\n=== Null matrix check ===");
            int[][] a = { { 0, 0, 0 }, { 0, 0, 1 }, { 0, 0, 0 } };
            boolean isNull = true;
            outer:
            for (int i = 0; i < a.length; i++) {
                for (int j = 0; j < a[i].length; j++) {
                    if (a[i][j] != 0) {
                        isNull = false;
                        break outer;
                    }
                }
            }
            System.out.println("The given matrix:");
            for (int i = 0; i < a.length; i++) {
                for (int j = 0; j < a[i].length; j++) {
                    System.out.print(a[i][j] + " ");
                }
                System.out.println();
            }
            if (isNull) {
                System.out.println("The given matrix is a null matrix");
            } else {
                System.out.println("The given matrix is not a null matrix");
            }
        }

        // Diagonal matrix check
        {
            System.out.println("\n=== Diagonal matrix check ===");
            int[][] a = { { 1, 0, 1 }, { 0, 3, 0 }, { 0, 0, 3 } };
            boolean isDiagonal = true;
            outer:
            for (int i = 0; i < a.length; i++) {
                for (int j = 0; j < a[i].length; j++) {
                    if (i == j) {
                        if (a[i][j] == 0) {
                            isDiagonal = false;
                            break outer;
                        }
                    } else if (a[i][j] != 0) {
                        isDiagonal = false;
                        break outer;
                    }
                }
            }
            System.out.println("The given matrix:");
            for (int i = 0; i < a.length; i++) {
                for (int j = 0; j < a[i].length; j++) {
                    System.out.print(a[i][j] + " ");
                }
                System.out.println();
            }
            if (isDiagonal) {
                System.out.println("The given matrix is a diagonal matrix");
            } else {
                System.out.println("The given matrix is not a diagonal matrix");
            }
        }

        // ============================================================
        //  STRING PROGRAMS
        // ============================================================

        // Count the number of words
        {
            System.out.println("\n=== Count the words in a string ===");
            String s = "welcome to candid java tutorial";
            int count = s.trim().split("\\s+").length;
            System.out.println("Number of words in the string = " + count);
        }

        // Count each word, total words, and remove duplicate words
        {
            System.out.println("\n=== Count each word and remove duplicate words ===");
            String input = "Welcome to Java Session Java Session Session Java";
            String[] words = input.split(" ");
            System.out.println("Total words: " + words.length);
            System.out.println("Words and their count:");
            for (int i = 0; i < words.length; i++) {
                if (words[i] != null) {
                    int wordCount = 1;
                    for (int j = i + 1; j < words.length; j++) {
                        if (words[i].equals(words[j])) {
                            wordCount++;
                            words[j] = null;   // mark the duplicate
                        }
                    }
                    System.out.println(words[i] + " -- " + wordCount);
                }
            }
            System.out.print("After removing duplicates: ");
            for (int i = 0; i < words.length; i++) {
                if (words[i] != null) {
                    System.out.print(words[i] + " ");
                }
            }
            System.out.println();
        }

        // Reverse a string and check if it is a palindrome
        {
            System.out.println("\n=== Palindrome string check ===");
            String inpStr = "AMMA";
            char[] inpArray = inpStr.toCharArray();
            char[] revArray = new char[inpArray.length];
            int j = 0;
            for (int i = inpArray.length - 1; i >= 0; i--) {
                revArray[j] = inpArray[i];
                j++;
            }
            String revStr = String.valueOf(revArray);
            System.out.println("Original: " + inpStr + "  Reversed: " + revStr);
            if (inpStr.equals(revStr)) {
                System.out.println("The given string is a palindrome");
            } else {
                System.out.println("The given string is not a palindrome");
            }
        }

        // Delete vowels and replace vowels with a star
        {
            System.out.println("\n=== Delete vowels / replace vowels with * ===");
            String str = "Welcome to Candid Java Programming";
            System.out.println("Input string: " + str);
            System.out.println("Without vowels: " + str.replaceAll("[AaEeIiOoUu]", ""));
            System.out.println("Vowels replaced: " + str.replaceAll("[AaEeIiOoUu]", "*"));
        }

        // Capitalize the first letter of each word
        {
            System.out.println("\n=== Capitalize each word ===");
            String str = "welcome to candid java program";
            String[] words = str.split(" ");
            String result = "";
            for (int i = 0; i < words.length; i++) {
                if (words[i].length() > 0) {
                    result = result + Character.toUpperCase(words[i].charAt(0)) + words[i].substring(1);
                }
                if (i < words.length - 1) {
                    result = result + " ";
                }
            }
            System.out.println(result);
        }

        // Split a comma-separated string
        {
            System.out.println("\n=== Split a comma-separated string ===");
            String input = "Welcome,to,Java,Session";
            String[] words = input.split(",");
            for (int i = 0; i < words.length; i++) {
                System.out.println(words[i]);
            }
        }

        // ASCII value to character
        {
            System.out.println("\n=== ASCII value to character ===");
            for (int i = 65; i <= 90; i++) {
                char c = (char) i;
                System.out.print(i + " = " + c + "   ");
                if ((i - 64) % 7 == 0) {
                    System.out.println();
                }
            }
            System.out.println();
        }

        // Position of each character in a string
        {
            System.out.println("\n=== Character positions ===");
            String s = "CANDIDJAVA";
            char[] a = s.toCharArray();
            int position = 1;
            for (char output : a) {
                System.out.print(output + " " + position + "  ");
                position++;
            }
            System.out.println();
        }

        // Reverse a line word by word
        {
            System.out.println("\n=== Reverse the words of a line ===");
            String input = "Welcome to Java Session";
            String[] words = input.split(" ");
            System.out.println("Original: " + input);
            System.out.print("Reversed: ");
            for (int i = words.length - 1; i >= 0; i--) {
                System.out.print(words[i] + " ");
            }
            System.out.println();
        }

        // Count the occurrences of each character
        {
            System.out.println("\n=== Occurrences of each character ===");
            String str = "geeksforgeeks";
            for (int i = 0; i < str.length(); i++) {
                char ch = str.charAt(i);
                if (str.indexOf(ch) == i) {          // first time we see this character
                    int count = 0;
                    for (int j = 0; j < str.length(); j++) {
                        if (str.charAt(j) == ch) {
                            count++;
                        }
                    }
                    System.out.println("Number of occurrences of " + ch + " is: " + count);
                }
            }
        }
    }
}