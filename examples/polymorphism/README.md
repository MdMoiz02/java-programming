# Java Polymorphism Examples

These standalone programs show different ways Java uses one shared type or method name with different implementations:

| Program | Concept |
| --- | --- |
| `AnimalPolymorphism` | Runtime dispatch to overridden methods through an abstract superclass |
| `ShapePolymorphism` | A common abstract API implemented by different shapes |
| `PaymentPolymorphism` | Interface-based polymorphism with interchangeable payment methods |
| `MethodOverloading` | Compile-time polymorphism: overloaded methods selected by argument types |

Compile and run each example from the repository root:

```sh
javac examples/polymorphism/AnimalPolymorphism.java
java -cp examples/polymorphism AnimalPolymorphism
```

Replace `AnimalPolymorphism` with `ShapePolymorphism`, `PaymentPolymorphism`, or `MethodOverloading` to run the other examples.
