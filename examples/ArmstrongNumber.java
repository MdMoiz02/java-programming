import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a non-negative integer: ");
        int number = scanner.nextInt();

        if (number < 0) {
            System.out.println("Please enter a non-negative integer.");
        } else {
            int original = number;
            int digits = String.valueOf(number).length();
            int sum = 0;

            while (number > 0) {
                int digit = number % 10;
                sum += (int) Math.pow(digit, digits);
                number /= 10;
            }

            if (sum == original) {
                System.out.println(original + " is an Armstrong number.");
            } else {
                System.out.println(original + " is not an Armstrong number.");
            }
        }

        scanner.close();
    }
}
