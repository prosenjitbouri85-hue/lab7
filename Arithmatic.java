import java.util.Scanner;

class arithmetic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking input from user
        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        try {
            // Division operation
            int result = a / b;
            System.out.println("Result: " + result);
        }
        catch (ArithmeticException e) {
            System.out.println("ArithmeticException caught: Cannot divide by zero");
        }
        finally {
            System.out.println("Finally block executed");
        }

        sc.close();
    }
}
