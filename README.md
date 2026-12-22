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

Standalone programs in [`examples/`](examples/):

| Program | Concepts practiced |
| --- | --- |
| `HelloWorld` | Java application entry point and console output |
| `EvenOdd` | User input, conditionals, and remainder operator |
| `Factorial` | Loops, validation, and numeric types |
| `MultiplicationTable` | Loops and arithmetic |
| `SimpleCalculator` | User input, `switch`, arithmetic, and edge cases |

## Run a program

Install a JDK, then compile and run a program from the repository root:

```sh
javac examples/HelloWorld.java
java -cp examples HelloWorld
```

Replace `HelloWorld` with another class name, such as `EvenOdd`. Input-based examples prompt in the terminal.

## How I practice

1. Understand the problem and write a small solution.
2. Test normal cases, boundary cases, and invalid input.
3. Refactor for clarity and explain the key idea in the code or commit.
4. Add tests and documentation as each project grows.

This repository will evolve as I learn. The focus is consistent progress, solid fundamentals, and code I can confidently explain—not just checking off topics.