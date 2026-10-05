import java.util.Scanner;

public class VowelConsonants{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a character: ");
        char data = input.next().charAt(0);

        if(data == 'A' || data == 'a' || data == 'E' || data == 'e' || data == 'I' || data == 'i' || data == 'O' || data == 'o' || data == 'U' || data == 'u'){
            System.out.println("It's a vowel!");
        }
        else {
            System.out.println("It's a consonant!");
        }
    }
}