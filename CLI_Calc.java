import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.InputMismatchException;
import java.util.Scanner;

public class CLI_Calc {
    
    private static final String DB_URL = "jdbc:sqlite:calc_history.db";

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

    public static void saveHistory(String operationText) {
        String SQL = "INSERT INTO history(operation) VALUES(?)";
    
        try (Connection conn = DriverManager.getConnection(DB_URL); PreparedStatement pstmt = conn.prepareStatement(SQL)) {
            pstmt.setString(1, operationText);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error saving history: " + e.getMessage());
        }
    }

    public static void viewHistory() {
        String SQL = "SELECT id, operation FROM history";

        System.out.println("\n--- Calculation History ---");

        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(SQL)) {

            boolean hasHistory = false;

            while (rs.next()) {
                hasHistory = true;
                int id = rs.getInt("id");
                String operation = rs.getString("operation");
                System.out.printf("[%d] %s\n", id, operation);
            }

            if (!hasHistory) {
                System.out.println("No history recorded yet.");
            }

            } catch (SQLException e) {
                System.err.println("Error reading history: " + e.getMessage());
            }
            System.out.println("---------------------------\n");
    }
    
    public static void main(String[] args) {
        
        Scanner userInput = new Scanner(System.in);

        int option = 0;
        double num1, num2, result, prevResult = 0.0;
        boolean isValid = false, usingPrevResult = false;

        try (Connection conn = DriverManager.getConnection(DB_URL); Statement stmt = conn.createStatement()) {

            String createTableSQL = """
                                    CREATE TABLE IF NOT EXISTS history (
                                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                                        operation TEXT NOT NULL
                                    );                                    
                                    """;
            stmt.execute(createTableSQL);
        } catch (SQLException e) {
            System.err.println("Database initialization error: " + e.getMessage());
        }

        do { 

            try {

                if (usingPrevResult == true) {

                } else {

                    System.out.println("""
                            --- CLI Calculator ---
                            1. Add
                            2. Subtract
                            3. Multiply
                            4. Divide
                            5. Use Previous Result
                            6. View History

                            7. Exit
                               """);
                    option = userInput.nextInt();
                    System.out.println();

                }

                switch (option) {
                    case 1:

                        while (!isValid) {

                            try {

                                if (usingPrevResult == true) {

                                    num1 = prevResult;

                                } else {

                                    System.out.println("- - -\n");
                                    System.out.print("Enter the First Value: ");
                                    num1 = userInput.nextDouble();

                                }

                                System.out.print("Enter the Second Value: ");
                                num2 = userInput.nextDouble();

                                result = add(num1, num2);

                                System.out.println();
                                System.out.printf("Sum: %.2f\n", result);
                                System.out.println();

                                String historyStr = String.format("%.2f + %.2f = %.2f", num1, num2, result);
                                saveHistory(historyStr);

                                usingPrevResult = false;
                                prevResult = result;
                                isValid = true;

                            } catch (InputMismatchException e) {
                                
                                System.err.println("\nError: Numbers Only!\n");
                                userInput.next();

                            }

                        }

                        isValid = false;

                        break;

                    case 2:

                        while (!isValid) {

                            try {

                                if (usingPrevResult == true) {

                                    num1 = prevResult;

                                } else {

                                    System.out.println("- - -\n");
                                    System.out.print("Enter the First Value: ");
                                    num1 = userInput.nextDouble();

                                }
                                
                                System.out.print("Enter the Second Value: ");
                                num2 = userInput.nextDouble();

                                result = sub(num1, num2);

                                System.out.println();
                                System.out.printf("Sum: %.2f\n", result);
                                System.out.println();

                                String historyStr = String.format("%.2f + %.2f = %.2f", num1, num2, result);
                                saveHistory(historyStr);

                                usingPrevResult = false;
                                prevResult = result;
                                isValid = true;
                                
                            } catch (InputMismatchException e) {

                                System.err.println("\nError: Numbers Only!\n");
                                userInput.next();

                            }

                        }

                        isValid = false;
                        
                        break;

                    case 3:

                        while (!isValid) {

                            try {

                                if (usingPrevResult == true) {

                                    num1 = prevResult;

                                } else {

                                    System.out.println("- - -\n");
                                    System.out.print("Enter the First Value: ");
                                    num1 = userInput.nextDouble();

                                }
                                
                                System.out.print("Enter the Second Value: ");
                                num2 = userInput.nextDouble();

                                result = multi(num1, num2);

                                System.out.println();
                                System.out.printf("Sum: %.2f\n", result);
                                System.out.println();

                                String historyStr = String.format("%.2f + %.2f = %.2f", num1, num2, result);
                                saveHistory(historyStr);

                                usingPrevResult = false;
                                prevResult = result;
                                isValid = true;
                                
                            } catch (InputMismatchException e) {

                                System.err.println("\nError: Numbers Only!\n");
                                userInput.next();

                            }

                        }

                        isValid = false;

                        break;
                        
                    case 4:

                        while (!isValid) {

                            try {

                                if (usingPrevResult == true) {

                                    num1 = prevResult;

                                } else {

                                    System.out.println("- - -\n");
                                    System.out.print("Enter the First Value: ");
                                    num1 = userInput.nextDouble();

                                }
                                
                                System.out.print("Enter the Second Value: ");
                                num2 = userInput.nextDouble();

                                if (num2 == 0) {
                                    System.out.println("\nERROR! Cannot divide b zero (NaN).\n");
                                } else {
                                    result = div(num1, num2);

                                System.out.println();
                                System.out.printf("Sum: %.2f\n", result);
                                System.out.println();

                                String historyStr = String.format("%.2f + %.2f = %.2f", num1, num2, result);
                                saveHistory(historyStr);

                                usingPrevResult = false;
                                prevResult = result;
                                isValid = true;

                                }
                                
                            } catch (InputMismatchException e) {

                                System.err.println("\nError: Numbers Only!\n");
                                userInput.next();

                            }

                        }

                        isValid = false;

                        break;

                    case 5:
                        System.out.println("""
                                            --- Select an Operation ---
                                            1. Add
                                            2. Subtract
                                            3. Multiply
                                            4. Divide
                                             """);
                            option = userInput.nextInt();
                            System.out.println();

                            usingPrevResult = true;

                            break;

                    case 6:
                        viewHistory();
                        break;
                        
                    default:

                        if ((option < 1) || (option > 8)) {

                            System.out.println("ERROR! Enter a Valid Number from 1-6.\n");

                        } else {

                            System.out.println("Exiting Program...");
                            break;

                        }
    
                }

            } catch (InputMismatchException e) {
                System.err.println("\nError: Numbers Only!\n");
                userInput.next();
            }
            
        
        } while (option != 7);

        userInput.close();
    }
}
