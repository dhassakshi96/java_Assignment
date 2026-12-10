import java.util.Scanner;

public class q23_array_index {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] arr = { 10, 20, 30, 40, 50 };

        try {
            System.out.print("Enter first number (Numerator): ");
            int num = scanner.nextInt();
            System.out.print("Enter second number (Denominator): ");
            int den = scanner.nextInt();

            int a = Integer.parseInt(String.valueOf(num));
            int b = Integer.parseInt(String.valueOf(den));

            int result = a / b;
            System.out.println("Result of division: " + result);

            System.out.print("Enter index to access array: ");
            int index = scanner.nextInt();
            System.out.println("Value at index " + index + ": " + arr[index]);
        } catch (ArithmeticException e) {
            System.out.println("EXCEPTION: Division by zero is not allowed.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("EXCEPTION: Array index is out of bounds.");
        } catch (NumberFormatException e) {
            System.out.println("EXCEPTION: Invalid number format.");
        } catch (Exception e) {
            System.out.println("EXCEPTION: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
