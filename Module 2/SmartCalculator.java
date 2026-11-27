public class SmartCalculator {

    // 1. Addition of two integers
    static int calculate(int a, int b) {
        return a + b;
    }

    // 2. Addition of three integers
    static int calculate(int a, int b, int c) {
        return a + b + c;
    }

    // 3. Multiplication of two integers (extra char parameter makes the signature unique)
    static int calculate(int a, int b, char operator) {
        switch (operator) {
            case '*':
                return a * b;
            case '+':
                return a + b;
            default:
                System.out.println("Error: Invalid operator. Use * or +.");
                return 0;
        }
    }

    // 4. Addition of two decimal numbers
    static double calculate(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        System.out.println("Addition of 2 numbers: " + calculate(20, 10));
        System.out.println("Addition of 3 numbers: " + calculate(10, 20, 30));
        System.out.println("Multiplication: " + calculate(20, 10, '*'));
        System.out.println("Decimal addition: " + calculate(10.5, 5.0));
    }
}