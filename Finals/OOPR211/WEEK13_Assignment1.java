import java.util.Scanner;

class WEEK13_Assignment1 {
    public static void main(String[] args){
      Scanner input = new Scanner(System.in);
      int size = 10;
      int[] numbers = new int[size];

      System.out.println("Enter ten numbers: ");
      for(int i = 0; i < size; i++){
        numbers[i] = input.nextInt();
      }

      System.out.println("Here is the list of even numbers: ");
      for(int i = 0; i < size; i++){
        if(numbers[i] % 2 == 0){
          System.out.print(numbers[i] + " ");
        }
      }
    }
}
