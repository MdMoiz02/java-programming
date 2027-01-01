abstract class Animal {
    abstract String makeSound();
}

class Dog extends Animal {
    @Override
    String makeSound() {
        return "Woof";
    }
}

class Cat extends Animal {
    @Override
    String makeSound() {
        return "Meow";
    }
}

public class AnimalPolymorphism {
    public static void main(String[] args) {
        Animal[] animals = {new Dog(), new Cat(), new Dog()};

        for (Animal animal : animals) {
            System.out.println(animal.getClass().getSimpleName() + ": " + animal.makeSound());
        }
    }
}
