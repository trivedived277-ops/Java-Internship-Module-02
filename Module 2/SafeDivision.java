import java.util.InputMismatchException;
import java.util.Scanner;

public class SafeDivision {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            // 1. Take two integers from the user
            System.out.print("Enter the first number: ");
            int first = sc.nextInt();

            System.out.print("Enter the second number: ");
            int second = sc.nextInt();

            // 2. Divide the first number by the second
            // Integer division by zero throws ArithmeticException
            int result = first / second;

            System.out.println(first + " / " + second + " = " + result);

        } catch (ArithmeticException e) {
            // 3 & 4. Handle division by zero with a friendly message
            System.out.println("Oops! You can't divide a number by zero. Please try again with a non-zero second number.");

        } catch (InputMismatchException e) {
            // Bonus: handle non-integer input such as "hello"
            System.out.println("Invalid input! Please enter whole numbers only, like 10 or 5.");

        } finally {
            // 5. Always runs, whether an exception occurred or not
            System.out.println("Thank you for using SafeDivision!");
            sc.close();
        }
    }
}