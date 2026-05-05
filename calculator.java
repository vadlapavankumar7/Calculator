import java.util.InputMismatchException;
import java.util.Scanner;

public class AdvancedCalculator {

    public static double add(double a, double b) {
        return a + b;
    }

    public static double subtract(double a, double b) {
        return a - b;
    }

    public static double multiply(double a, double b) {
        return a * b;
    }

    public static double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero!");
        }
        return a / b;
    }

    public static double power(double a, double b) {
        return Math.pow(a, b);
    }

    public static double squareRoot(double a) {
        if (a < 0) {
            throw new ArithmeticException("Cannot find square root of negative number!");
        }
        return Math.sqrt(a);
    }

    public static double modulus(double a, double b) {
        return a % b;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== Advanced Java Calculator ===");

        while (running) {
            try {
                System.out.println("\nChoose operation:");
                System.out.println("1. Add (+)");
                System.out.println("2. Subtract (-)");
                System.out.println("3. Multiply (*)");
                System.out.println("4. Divide (/)");
                System.out.println("5. Power (^)");
                System.out.println("6. Square Root (√)");
                System.out.println("7. Modulus (%)");
                System.out.println("8. Exit");

                System.out.print("Enter choice: ");
                int choice = input.nextInt();

                if (choice == 8) {
                    running = false;
                    System.out.println("Calculator closed.");
                    break;
                }

                double num1 = 0, num2 = 0;

                if (choice == 6) {
                    System.out.print("Enter number: ");
                    num1 = input.nextDouble();
                } else {
                    System.out.print("Enter first number: ");
                    num1 = input.nextDouble();

                    System.out.print("Enter second number: ");
                    num2 = input.nextDouble();
                }

                double result = 0;

                switch (choice) {
                    case 1:
                        result = add(num1, num2);
                        break;
                    case 2:
                        result = subtract(num1, num2);
                        break;
                    case 3:
                        result = multiply(num1, num2);
                        break;
                    case 4:
                        result = divide(num1, num2);
                        break;
                    case 5:
                        result = power(num1, num2);
                        break;
                    case 6:
                        result = squareRoot(num1);
                        break;
                    case 7:
                        result = modulus(num1, num2);
                        break;
                    default:
                        System.out.println("Invalid choice!");
                        continue;
                }

                System.out.println("Result: " + result);

            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter numbers only.");
                input.nextLine(); // clear buffer
            } catch (ArithmeticException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        input.close();
    }
}