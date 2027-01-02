# Java Engineering Journey

I’m using this repository to grow from Java fundamentals into a confident, well-rounded Java developer. It’s a practical learning log: each concept should lead to readable code, deliberate practice, and projects that become more challenging over time.

> **Goal:** Build strong Java fundamentals, understand how applications work under the hood, and develop the habits needed to create reliable, maintainable software.

## Learning roadmap

- [x] **Getting started** — program structure, console output, variables, and basic input
- [x] **Control flow** — conditions, loops, and simple calculations
- [ ] **Object-oriented programming** — classes, objects, encapsulation, inheritance, interfaces, and composition
- [ ] **Core Java** — collections, generics, exceptions, enums, and the Java type system
- [ ] **Modern Java** — lambdas, streams, records, and the `java.time` API
- [ ] **Building applications** — file I/O, HTTP, JSON, and database access
- [ ] **Quality engineering** — unit testing, debugging, logging, and clean code
- [ ] **Professional tooling** — Git, Maven or Gradle, CI, and documentation
- [ ] **Advanced topics** — concurrency, JVM fundamentals, performance, and design patterns
- [ ] **Real-world projects** — design, build, test, and document complete applications

## Current examples

Standalone beginner programs in [`examples/`](examples/):

| Program | Concepts practiced |
| --- | --- |
| `HelloWorld` | Java entry point and console output |
| `EvenOdd` | User input, conditionals, and the remainder operator |
| `Factorial` | Loops, validation, and numeric types |
| `MultiplicationTable` | Loops and arithmetic |
| `SimpleCalculator` | User input, `switch`, arithmetic, and edge cases |
| `LeapYear` | Boolean logic and calendar rules |
| `PrimeNumber` | Loops, conditionals, divisors, and early exit |
| `Fibonacci` | Sequence generation and loop state |
| `ReverseString` | String input and `StringBuilder` |
| `ArrayAverage` | Arrays, loops, totals, and averages |
| `LargestNumber` | Comparisons and finding a maximum |
| `NumberGuessingGame` | Random numbers, loops, and user feedback |
| `PalindromeChecker` | String manipulation and equality checks |
| `ArmstrongNumber` | Digit extraction, loops, and exponentiation |
| `DigitSum` | Integer parsing, loops, modulo, and arithmetic |
| `VowelCounter` | String traversal, character checks, and counters |
| `GcdLcm` | Euclidean algorithm, modulo, and arithmetic |
| `WordCounter` | String trimming, regular expressions, and arrays |
| `SumOfNaturalNumbers` | Input validation and arithmetic formulas |
| `StudentConstructor` | Parameterized constructors, fields, and instance methods |
| `ConstructorOverloading` | No-argument and overloaded constructors, plus constructor chaining |
| `CopyConstructor` | Copy constructors and creating a separate object from an existing one |
| `StringMethodsDemo` | Common `String` methods, including `length`, `substring`, and `indexOf` |
| `StringComparison` | String equality, case-insensitive comparison, and ordering |
| `AnagramChecker` | String normalization and character-array sorting |

## Legacy applet examples

The [`examples/applets/`](examples/applets/) directory contains three AWT applets that demonstrate applet lifecycle methods, event handling, and mouse interaction. Java applets are obsolete: modern browsers do not run them, and JDK 11 and later do not include `appletviewer`. These examples are for learning the legacy API and require JDK 8 to run.

## Polymorphism examples

The [`examples/polymorphism/`](examples/polymorphism/) directory demonstrates runtime polymorphism through inheritance and interfaces, plus compile-time polymorphism through method overloading. See its README for concepts and run commands.

## Method overriding examples

The [`examples/overriding/`](examples/overriding/) directory contains focused programs for basic method overriding, extending a parent implementation with `super`, and covariant return types. See its README for overriding rules and run commands.

## Run a program

Install a JDK, then compile and run a program from the repository root:

```sh
javac examples/HelloWorld.java
java -cp examples HelloWorld
```

Replace `HelloWorld` with another class name, such as `LeapYear`. Input-based examples prompt in the terminal.

To run an applet example, use JDK 8:

```sh
cd examples/applets
javac *.java
appletviewer welcome.html
```

See [`examples/applets/README.md`](examples/applets/README.md) for all examples and launch pages.

## Practice suggestions

- Refactor the examples to handle invalid input gracefully.
- Add test cases for boundary values and unusual inputs.
- Modify the calculator to support repeated operations.
- Replace arrays with collections in the array average example.
- Turn the guessing game into a reusable class with a method-based design.

This repository will evolve as I learn. The focus is consistent progress, solid fundamentals, and code I can confidently explain—not just checking off topics.
