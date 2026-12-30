import java.util.Scanner;

public class StringComparison {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the first string: ");
        String first = scanner.nextLine();
        System.out.print("Enter the second string: ");
        String second = scanner.nextLine();

        System.out.println("Exactly equal: " + first.equals(second));
        System.out.println("Equal ignoring case: " + first.equalsIgnoreCase(second));

        int comparison = first.compareToIgnoreCase(second);
        if (comparison < 0) {
            System.out.println("The first string comes before the second.");
        } else if (comparison > 0) {
            System.out.println("The first string comes after the second.");
        } else {
            System.out.println("The strings are equal ignoring case.");
        }

        scanner.close();
    }
}
