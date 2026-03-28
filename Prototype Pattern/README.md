# Prototype Pattern (Java)

This repository demonstrates the Prototype Design Pattern in three practical styles using a Sheep Farm example.

## What is Prototype Pattern?

Prototype is a creational design pattern that creates new objects by copying an existing object (prototype) instead of constructing from scratch.

Use it when:

- Object creation is expensive or complex.
- You need many similar objects with small customizations.
- You want to reduce repeated initialization code.

## JVM Context (Simple)

Your Java objects live in the JVM memory while the program runs.
Prototype helps you create additional objects efficiently by cloning existing instances.

## Implementations in This Repository

### 1) Cloneable Interface Style

Folder: Cloneable Interface

- Uses Java Cloneable + super.clone().
- Demonstrates the built-in clone mechanism.

Files:

- Sheep.java
- SheepFarm.java
- Issues with Cloneable Method.txt

Main characteristics:

- Default behavior is shallow copy.
- Needs casting in client code.
- Can throw CloneNotSupportedException.

### 2) Manual Clone (Copy Constructor)

Folder: Manual Clone (Copy Constructor)

- Uses interface-based prototype and explicit copy constructors.
- Preferred in most real code because behavior is explicit.

Files:

- Sheep.java
- BlackSheep.java
- WhiteSheep.java
- SheepFarm.java
- Main.java
- Issues with Manual Clone Method.txt

Main characteristics:

- Better control over copy behavior.
- Easier to implement deep copy correctly.
- More boilerplate as models grow.

### 3) Prototype Registry Style

Folder: Prototype Registry

- Stores prototypes in a registry and returns clones by key.
- Useful when many prototype templates are managed centrally.

Files:

- Sheep.java
- BlackSheep.java
- WhiteSheep.java
- SheepRegistry.java
- SheepFarm.java
- Disadvantages of Prototype Registry.txt

Main characteristics:

- Centralized prototype management.
- Good scalability for many predefined templates.
- Adds an extra abstraction layer.

## Pattern Components Mapping (Sheep Example)

- Prototype: Sheep interface (clone, getName, setName)
- ConcretePrototype: BlackSheep, WhiteSheep
- Client: SheepFarm (requests clones and customizes)
- Registry (optional advanced variant): SheepRegistry

## Step-by-Step Flow

1. Create one or more prototype objects.
2. Clone prototype instead of building from scratch.
3. Customize cloned objects for specific needs.
4. Use clones independently.

## Deep Copy vs Shallow Copy

- Shallow copy: nested object references are shared.
- Deep copy: nested mutable objects are copied too.

If your class contains mutable nested fields (List, Map, custom objects), make sure clone/copy logic performs deep copy where needed.

## Common Issues and How to Think About Them

1. Cloneable style is easy to start but has design quirks.
2. Copy constructor style is clear but needs maintenance when fields change.
3. Registry style helps scale templates but still depends on correct clone logic.

## Which style should you use?

- Learning Java clone internals: Cloneable Interface
- Practical and interview-friendly: Manual Clone (Copy Constructor)
- Large catalog of reusable templates: Prototype Registry

## Suggested File Naming for GitHub

Current folder names are now cleaned and consistent.

Optional text file name improvements:

- Issues with Cloneable Method.txt -> cloneable-limitations.md
- Issues with Manual Clone Method.txt -> manual-clone-limitations.md
- Disadvantages of Prototype Registry.txt -> prototype-registry-limitations.md

## Suggested Package Improvement (Optional)

Currently examples use default package. For cleaner Java structure, you can move files into packages like:

- prototype.cloneable
- prototype.manual
- prototype.registry

This avoids cross-folder class-name collisions in IDEs.

## How to Run

From each folder, compile and run locally.

Example (PowerShell):

For Cloneable Interface:

- javac \*.java
- java SheepFarm

For Manual Clone (Copy Constructor):

- javac \*.java
- java SheepFarm

For Prototype Registry:

- javac \*.java
- java SheepFarm

## Interview One-Liner

Prototype Pattern creates new objects by cloning existing instances, which improves performance and reduces repeated initialization when object setup is costly.
