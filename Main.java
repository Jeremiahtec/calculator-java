import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // System.out.println("Hello World!");
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to the Simple Calculator!");
        System.out.println("Please select an operation:");
        System.out.println("1. Addition (+)");
        System.out.println("2. Subtraction (-)");
        System.out.println("3. Multiplication (*)");
        System.out.println("4. Division (/)");
        // System.out.println("5. Exit");
        System.out.print("Enter your choice (1-4): ");
        int UserChoice = sc.nextInt();
        if (UserChoice < 1 || UserChoice > 4 || !sc.hasNextInt()) {
            System.out.println("Invalid choice. Please restart and select a valid option.");
            System.exit(0);
        }
        System.out.println("Enter the first initial number: ");
        double firstNumber = sc.nextDouble();
        System.out.println("Enter the second number: ");
        double secondNumber = sc.nextDouble();

        double result;

        switch (UserChoice) {
            case 1:
                result = firstNumber + secondNumber;
                System.out.println("Answer is " + result);
                break;
            case 2:
                result = firstNumber - secondNumber;
                System.out.println("Answer is: " + result);
                break;
            case 3:
                result = firstNumber * secondNumber;
                System.out.println("Answer is " + result);
                break;
            case 4:
                if (secondNumber != 0) {
                    result = firstNumber / secondNumber;
                    System.out.println("Answer is " + result);
                } else {
                    System.out.println("Division by zero is not allowed.");
                }
                break;
            default:
                System.out.println("Invalid choice. Please restart and select a valid option.");
        }
        sc.close();
    }
}