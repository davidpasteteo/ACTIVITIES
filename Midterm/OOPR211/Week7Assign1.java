import java.util.Scanner;
public class Week7Assign1 {
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);
        int data1;

        System.out.print("Enter a number: ");
        data1 = input.nextInt();

        if(data1 % 2 == 0){
            System.out.println("It's an EVEN number");
        }
        else if(data1 % 2 != 0){
            System.out.println("It's an ODD number");
        }
    }
}
