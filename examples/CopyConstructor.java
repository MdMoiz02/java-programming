public class CopyConstructor {
    private final String name;
    private final int score;

    public CopyConstructor(String name, int score) {
        this.name = name;
        this.score = score;
    }

    public CopyConstructor(CopyConstructor other) {
        this(other.name, other.score);
    }

    public void display(String label) {
        System.out.println(label + ": " + name + " (score " + score + ")");
    }

    public static void main(String[] args) {
        CopyConstructor original = new CopyConstructor("Sam", 92);
        CopyConstructor copy = new CopyConstructor(original);

        original.display("Original");
        copy.display("Copy");
        System.out.println("Separate objects: " + (original != copy));
    }
}
