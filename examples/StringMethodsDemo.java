import java.util.Locale;
import java.util.Scanner;

public class StringMethodsDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter some text: ");
        String text = scanner.nextLine();

        System.out.println("Length: " + text.length());
        System.out.println("Uppercase: " + text.toUpperCase(Locale.ROOT));
        System.out.println("Lowercase: " + text.toLowerCase(Locale.ROOT));
        System.out.println("Trimmed: '" + text.trim() + "'");

        if (!text.isEmpty()) {
            System.out.println("First character: " + text.charAt(0));
            int end = Math.min(5, text.length());
            System.out.println("First " + end + " characters: " + text.substring(0, end));
        } else {
            System.out.println("The text is empty.");
        }

        System.out.print("Enter text to search for: ");
        String search = scanner.nextLine();
        System.out.println("Contains search text: " + text.contains(search));
        System.out.println("First match position: " + text.indexOf(search));

        scanner.close();
    }
}
