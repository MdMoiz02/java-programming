import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("How many Fibonacci terms? ");
        int count = scanner.nextInt();

        if (count < 1) {
            System.out.println("Please enter at least 1.");
        } else {
            long first = 0;
            long second = 1;

            for (int i = 1; i <= count; i++) {
                System.out.print(first);

                if (i < count) {
                    System.out.print(", ");
                }

                long next = first + second;
                first = second;
                second = next;
            }

            System.out.println();
        }

        scanner.close();
    }
}
