public class MethodOverloading {
    private static int add(int first, int second) {
        return first + second;
    }

    private static double add(double first, double second) {
        return first + second;
    }

    private static String add(String first, String second) {
        return first + second;
    }

    public static void main(String[] args) {
        System.out.println("Integers: " + add(4, 7));
        System.out.println("Decimals: " + add(2.5, 3.75));
        System.out.println("Strings: " + add("Hello, ", "Java"));
    }
}
