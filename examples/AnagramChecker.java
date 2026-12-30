import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

public class AnagramChecker {
    private static String normalize(String text) {
        return text.replaceAll("\\s+", "").toLowerCase(Locale.ROOT);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the first phrase: ");
        String first = normalize(scanner.nextLine());
        System.out.print("Enter the second phrase: ");
        String second = normalize(scanner.nextLine());

        char[] firstCharacters = first.toCharArray();
        char[] secondCharacters = second.toCharArray();
        Arrays.sort(firstCharacters);
        Arrays.sort(secondCharacters);

        if (Arrays.equals(firstCharacters, secondCharacters)) {
            System.out.println("The phrases are anagrams (ignoring spaces and case).");
        } else {
            System.out.println("The phrases are not anagrams.");
        }

        scanner.close();
    }
}
