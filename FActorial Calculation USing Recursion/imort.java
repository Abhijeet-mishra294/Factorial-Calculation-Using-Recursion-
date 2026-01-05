import java.util.Scanner;

public class FactorialRecursion {

    // The Recursive Method
    // We use 'long' because factorials grow very fast (e.g., 20! is huge)
    public static long calculateFactorial(int n) {
        // Edge Case 1: Negative Numbers (Factorial is undefined)
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers.");
        }
        
        // Base Case: Factorial of 0 or 1 is 1
        // This stops the recursion from running forever.
        if (n == 0 || n == 1) {
            return 1;
        }

        // Recursive Step: n * factorial(n - 1)
        return n * calculateFactorial(n - 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Recursive Factorial Calculator ---");
        System.out.print("Enter a number to calculate its factorial: ");

        // Robust Input Handling
        if (scanner.hasNextInt()) {
            int number = scanner.nextInt();

            try {
                long result = calculateFactorial(number);
                System.out.println("The factorial of " + number + " is: " + result);
            } catch (IllegalArgumentException e) {
                // Catches the negative number error we threw above
                System.out.println("Error: " + e.getMessage());
            }
        } else {
            System.out.println("Error: Please enter a valid integer (no letters or decimals).");
        }

        scanner.close();
    }
}