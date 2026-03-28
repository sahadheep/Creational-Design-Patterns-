# Prototype Pattern - Registry Style

This folder demonstrates the Prototype Pattern using a prototype registry.

## Why Registry?

Instead of directly cloning concrete prototypes in client code, the client asks a registry for a clone by key.

Example idea:

- Register once: black, white
- Request many clones by key

## Components in This Folder

- Sheep.java: Prototype interface
- BlackSheep.java: Concrete prototype
- WhiteSheep.java: Concrete prototype
- SheepRegistry.java: Stores prototypes and returns clones
- SheepFarm.java: Client demo

## Execution Flow

1. Client creates SheepRegistry.
2. Client registers prototypes with keys.
3. Client asks registry for clones using keys.
4. Registry returns cloned object.
5. Client customizes cloned objects.

## Benefits

- Centralized prototype management.
- Easy extension by adding new prototype types/keys.
- Keeps client code cleaner when many prototype types exist.

## Limitations

- Extra registry layer.
- Memory overhead for stored prototypes.
- Clone correctness still depends on concrete clone logic.

## Run

- javac \*.java
- java SheepFarm
