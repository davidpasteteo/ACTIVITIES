import java.util.Scanner;

public class Week8Assign1 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        String name;
        int test = 5, i = 0, a = 0, b = 0;

        System.out.print("Enter a name: ");
        name = input.nextLine();
        System.out.println("----------------");
        System.out.println("FOR LOOP");

        for(i = 0; i < 5; i++){
            System.out.println(name);
        }

        System.out.println("----------------");
        System.out.println("DO-WHILE LOOP");
        do{
            System.out.println(name);
            a+=1;
        } while(a < test);

        System.out.println("----------------");
        System.out.println("WHILE LOOP");
        while(b < test){
            System.out.println(name);
            b+=1;
        }

    }
}
