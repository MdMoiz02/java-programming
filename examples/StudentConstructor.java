public class StudentConstructor {
    private final String name;
    private final int age;

    public StudentConstructor(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {
        StudentConstructor student = new StudentConstructor("Amina", 19);
        student.display();
    }
}
