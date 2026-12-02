import java.util.Scanner;

class Week13_Assignment2 {
    public static void main(String[] args){
      Scanner input = new Scanner(System.in);
      int size = 5;
      int[] numbers = new int[size];

      System.out.println("Enter five numbers: ");
      for(int i = 0; i < size; i++){
        numbers[i] = input.nextInt();
      }

      int max = numbers[0];
      for(int i = 0; i < size; i++){
        if(numbers[i] > max){
          max = numbers[i];
        }
      }
      System.out.println("The highest number is: " + max);

      System.out.println("The differences from the highest are: ");
      int result;
      for(int i = 0; i < size; i++){
        result = max - numbers[i];
        System.out.println(max + " " + "-" + " " + numbers[i] + " " + "=" + " " + result);
      }
    }
}
