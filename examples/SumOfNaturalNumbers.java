import java.util.Scanner;

public class SumOfNaturalNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = scanner.nextInt();

        if (number < 1) {
            System.out.println("Please enter a positive integer.");
        } else {
            long sum = (long) number * (number + 1) / 2;
            System.out.println("Sum of natural numbers: " + sum);
        }

        scanner.close();
    }
}
