package Reflection;

// Best singleton: use enum!
// Java guarantees exactly one instance.
// Cannot be copied by reflection, cloning, or saving/loading.
// Simplest and safest way.

public enum SingletonEnum {
    // This is the one and only instance
    INSTANCE;

    // Example method
    public void doSomething() {
        System.out.println("Working...");
    }
}