package Reflection;

// Singleton with protection against hackers using reflection.
// When someone tries to create a second instance using reflection tricks,
// the constructor throws an error and stops them.

public class SingletonGuard1 {

    // The one and only instance
    public static final SingletonGuard1 INSTANCE = new SingletonGuard1();

    // Flag to check if we already created an instance
    private static boolean instanceCreated = false;

    // Constructor with guard
    private SingletonGuard1() {
        // If someone already created an instance, throw error
        if (instanceCreated) {
            throw new RuntimeException("No more instances allowed!");
        }
        // Mark instance as created
        instanceCreated = true;
    }
}
