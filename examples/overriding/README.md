# Java Method Overriding Examples

These standalone programs focus on method overriding: a subclass provides a new implementation of an inherited instance method with the same method signature.

| Program | Concept |
| --- | --- |
| `MethodOverridingBasics` | Override behavior and runtime dispatch through a superclass reference |
| `SuperMethodCall` | Extend a superclass method by calling it with `super` |
| `CovariantReturnType` | Override a method with a return type that is a subtype of the original return type |

## Important rules

- Use `@Override` so the compiler checks that the method really overrides an inherited method.
- An overriding method cannot reduce the visibility of the inherited method.
- The return type must match or be covariant (a subtype of the original return type).
- `static` methods are hidden rather than overridden; `private` and `final` methods cannot be overridden.

Compile and run an example from the repository root:

```sh
javac examples/overriding/MethodOverridingBasics.java
java -cp examples/overriding MethodOverridingBasics
```

Replace `MethodOverridingBasics` with `SuperMethodCall` or `CovariantReturnType` to run the other examples.
