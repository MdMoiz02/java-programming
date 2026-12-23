import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a word: ");
        String text = scanner.nextLine();

        StringBuilder reversed = new StringBuilder(text);
        reversed.reverse();

        System.out.println("Reversed: " + reversed);
        scanner.close();
    }
}
