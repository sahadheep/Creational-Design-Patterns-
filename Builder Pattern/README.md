# Builder Pattern in Java

A clean, educational set of Builder Pattern examples in Java.

This folder contains three common styles of the Builder Pattern:

1. Classic Builder Pattern (Director + Builder interface + Concrete Builder)
2. Fluent Builder (chained builder API)
3. Immutable Builder Pattern (final object built once)

## Why Builder Pattern?

Use Builder when:

- an object has many optional fields,
- constructor overloading becomes hard to maintain,
- you want readable object creation,
- you want to construct objects step-by-step.

## Folder Structure

- `Classic Builder Pattern/`
  - `ClassicComputer.java`: product class (mutable)
  - `ClassicComputerBuilder.java`: builder contract
  - `ClassicDesktopComputerBuilder.java`: concrete builder implementation
  - `ClassicComputerDirector.java`: defines a standard build flow (`constructGamingDesktop`)
  - `ClassicMain.java`: demo entry point

- `Fluent Builder/`
  - `FluentComputer.java`: product + nested fluent `Builder`
  - `FluentMain.java`: demo entry point

- `Immutable Builder Pattern/`
  - `ImmutableComputer.java`: immutable product (`final` fields) + nested `Builder`
  - `ImmutableMain.java`: demo entry point

## Naming Notes

Naming is now aligned to Java conventions and intent:

- classic builder methods use `setX(...)` names for clarity,
- director method is explicit (`constructGamingDesktop`) rather than generic,
- classes are concise and purpose-driven.

## How to Run

From each subfolder, compile and run `Main.java`.

### Classic Builder Pattern

```powershell
cd "Classic Builder Pattern"
javac *.java
java ClassicMain
```

### Fluent Builder

```powershell
cd "Fluent Builder"
javac *.java
java FluentMain
```

### Immutable Builder Pattern

```powershell
cd "Immutable Builder Pattern"
javac *.java
java ImmutableMain
```

## Expected Output

Each demo prints a built `Computer` object similar to:

```text
Computer [processor=Intel i7, memory=16, storage=512, graphicsCard=NVIDIA GTX 1660]
```

## Key Differences

- Classic Builder Pattern
  - Best when you want construction logic separated (via a Director).
- Fluent Builder
  - Best when readability and chaining are the main goals.
- Immutable Builder Pattern
  - Best when thread-safety and object immutability are important.

## Suggested Next Improvements

- Add package declarations (for larger projects).
- Add validation in builders (for example, disallow negative memory/storage).
- Add unit tests for each variant.

## License

This repository is educational and can be used as a reference for learning design patterns.
