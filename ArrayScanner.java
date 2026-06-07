import java.util.Scanner;

public class ArrayScanner {
    
    public static void main(String[] args) {
        
        Scanner userInput = new Scanner(System.in);

        System.out.print("Enter Array Size: ");
        int userArraySize = userInput.nextInt();

        int[] numbers = new int[userArraySize];

        for (int i = 0; i < userArraySize; i++) {
            System.out.println("Enter Whole Number for Array #" + (i + 1));
            numbers[i] = userInput.nextInt();
            System.out.println();
        } 

        int min = numbers[0], max = numbers[0];
        int sum = 0;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            } 

            if (numbers[i] < min) {
                min = numbers[i];
            }

            sum += numbers[i];
        }

        System.out.printf("Total Summation of the Array: %d", sum);

        /*

        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        } 
        
        */

        userInput.close();
    }
}
