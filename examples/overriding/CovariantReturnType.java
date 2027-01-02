class Animal {
    Animal createCompanion() {
        return new Animal();
    }

    String type() {
        return "Animal";
    }
}

class Dog extends Animal {
    @Override
    Dog createCompanion() {
        return new Dog();
    }

    @Override
    String type() {
        return "Dog";
    }
}

public class CovariantReturnType {
    public static void main(String[] args) {
        Animal pet = new Dog();
        Animal companion = pet.createCompanion();
        Dog dogCompanion = new Dog().createCompanion();

        System.out.println("Pet type: " + pet.type());
        System.out.println("Companion type: " + companion.type());
        System.out.println("Dog companion type: " + dogCompanion.type());
    }
}
