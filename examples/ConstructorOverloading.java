public class ConstructorOverloading {
    private final double width;
    private final double height;

    public ConstructorOverloading() {
        this(1, 1);
    }

    public ConstructorOverloading(double side) {
        this(side, side);
    }

    public ConstructorOverloading(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double area() {
        return width * height;
    }

    public static void main(String[] args) {
        ConstructorOverloading defaultRectangle = new ConstructorOverloading();
        ConstructorOverloading square = new ConstructorOverloading(4);
        ConstructorOverloading rectangle = new ConstructorOverloading(3, 5);

        System.out.println("Default rectangle area: " + defaultRectangle.area());
        System.out.println("Square area: " + square.area());
        System.out.println("Rectangle area: " + rectangle.area());
    }
}
