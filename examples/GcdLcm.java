import java.util.Scanner;

public class GcdLcm {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the first positive integer: ");
        int first = scanner.nextInt();
        System.out.print("Enter the second positive integer: ");
        int second = scanner.nextInt();

        if (first <= 0 || second <= 0) {
            System.out.println("Please enter positive integers.");
        } else {
            int originalFirst = first;
            int originalSecond = second;

            while (second != 0) {
                int remainder = first % second;
                first = second;
                second = remainder;
            }

            int gcd = first;
            int lcm = (originalFirst / gcd) * originalSecond;
            System.out.println("GCD: " + gcd);
            System.out.println("LCM: " + lcm);
        }

        scanner.close();
    }
}
