import java.util.Scanner;

public class VowelCounter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String text = scanner.nextLine();
        int count = 0;

        for (char character : text.toLowerCase().toCharArray()) {
            if (character == 'a' || character == 'e' || character == 'i'
                    || character == 'o' || character == 'u') {
                count++;
            }
        }

        System.out.println("Number of vowels: " + count);
        scanner.close();
    }
}
