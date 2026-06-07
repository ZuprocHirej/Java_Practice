import java.util.Scanner;

public class FizzBuzz {

    public static void main(String[] args) {

        Scanner userInput = new Scanner(System.in);

        int num;

        do {

            System.out.print("Enter a Whole Number: ");
            num = userInput.nextInt();

            if (num % 3 == 0) {
                System.out.println("Fizz");
            } else if (num % 5 == 0) {
                System.out.println("Buzz");
            } else if ((num % 3 == 0) && (num % 5 == 0)) {
                System.out.println("FizzBuzz");
            }
            
        } while (num > 0);
        
            

        userInput.close();
    }
}