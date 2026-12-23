import java.util.Scanner;

public class ArrayAverage {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("How many numbers? ");
        int count = scanner.nextInt();

        if (count < 1) {
            System.out.println("Please enter at least 1.");
        } else {
            double[] numbers = new double[count];
            double sum = 0;

            for (int i = 0; i < numbers.length; i++) {
                System.out.print("Enter number " + (i + 1) + ": ");
                numbers[i] = scanner.nextDouble();
                sum += numbers[i];
            }

            System.out.println("Average: " + (sum / numbers.length));
        }

        scanner.close();
    }
}
