import java.util.InputMismatchException;
import java.util.Scanner;

public class CLI_Calc {
    
    public static double add(double num1, double num2) {
        double result = num1 + num2;
        return result;
    }

    public static double sub(double num1, double num2) {
        double result = num1 - num2;
        return result;
    }

    public static double multi(double num1, double num2) {
        double result = num1 * num2;
        return result;
    }

    public static double div(double num1, double num2) {
        double result = num1 / num2;
        return result;
    }
    
    public static void main(String[] args) {
        
        Scanner userInput = new Scanner(System.in);

        int option = 0;
        double num1, num2, result;
        boolean isValid = false;

        do { 

            try {
                System.out.println("""
                            --- CLI Calculator ---
                            1. Add
                            2. Subtract
                            3. Multiply
                            4. Divide
                            5. Exit
                               """);
                option = userInput.nextInt();
                System.out.println();

                switch (option) {
                    case 1:

                        while (!isValid) {

                            try {

                                System.out.println("- - -\n");
                                System.out.print("Enter the First Value: ");
                                num1 = userInput.nextDouble();
                                
                                System.out.print("Enter the Second Value: ");
                                num2 = userInput.nextDouble();

                                result = add(num1, num2);

                                System.out.println();
                                System.out.println("Sum: " + result);
                                System.out.println();
                                isValid = true;

                            } catch (InputMismatchException e) {
                                
                                System.err.println("\nError: Numbers Only!\n");
                                userInput.next();

                            }

                        }

                        break;

                    case 2:

                        while (!isValid) {

                            try {

                                System.out.println("- - -\n");
                                System.out.print("Enter the First Value: ");
                                num1 = userInput.nextDouble();
                                
                                System.out.print("Enter the Second Value: ");
                                num2 = userInput.nextDouble();

                                result = sub(num1, num2);

                                System.out.println();
                                System.out.println("Sum: " + result);
                                System.out.println();
                                isValid = true;
                                
                            } catch (InputMismatchException e) {

                                System.err.println("\nError: Numbers Only!\n");
                                userInput.next();

                            }

                        }

                        break;

                    case 3:

                        while (!isValid) {

                            try {

                                System.out.println("- - -\n");
                                System.out.print("Enter the First Value: ");
                                num1 = userInput.nextDouble();
                                
                                System.out.print("Enter the Second Value: ");
                                num2 = userInput.nextDouble();

                                result = multi(num1, num2);

                                System.out.println();
                                System.out.println("Sum: " + result);
                                System.out.println();
                                isValid = true;
                                
                            } catch (InputMismatchException e) {

                                System.err.println("\nError: Numbers Only!\n");
                                userInput.next();

                            }

                        }

                        break;
                        
                    case 4:

                        while (!isValid) {

                            try {

                                System.out.println("- - -\n");
                                System.out.print("Enter the First Value: ");
                                num1 = userInput.nextDouble();
                                
                                System.out.print("Enter the Second Value: ");
                                num2 = userInput.nextDouble();

                                result = div(num1, num2);

                                System.out.println();
                                System.out.println("Sum: " + result);
                                System.out.println();
                                isValid = true;
                                
                            } catch (InputMismatchException e) {

                                System.err.println("\nError: Numbers Only!\n");
                                userInput.next();

                            }

                        }

                        break;
                        
                    default:
                        System.out.println("Exiting Program...");
                        break;
                }

            } catch (InputMismatchException e) {
                System.err.println("\nError: Numbers Only!\n");
                userInput.next();
            }
            

        } while (option != 5);

        userInput.close();
    }
}
