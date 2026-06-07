import java.util.Scanner;

public class FizzBuzz {

    public static void main(String[] args) {

        Scanner userInput = new Scanner(System.in);

        String input = "";
        int num;

        do {

            System.out.print("Enter a Whole Number or Type \"Exit\": ");
            input = userInput.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Exiting Program...");
                break;
            } else {

                num = Integer.parseInt(input);

                if (num % 3 == 0) {
                    System.out.println("Fizz");
                } else if (num % 5 == 0) {
                    System.out.println("Buzz");
                } else if ((num % 3 == 0) && (num % 5 == 0)) {
                    System.out.println("BruvFizzBuzz");
                } else {
                    System.out.println("Enter another Whole Number.");
                }
            }

        } while (num > 0);
        
        userInput.close();
    }
}