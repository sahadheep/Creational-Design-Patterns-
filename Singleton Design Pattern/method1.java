// Simplest singleton: create the instance right away when the program starts.
// The same instance is always returned.
// Good for simple cases, but wastes memory if you never use it.

class Singleton {

    // The one and only instance
    public static final Singleton INSTANCE = new Singleton();

    // Nobody can create a new instance
    private Singleton() {}

    // Get the singleton instance
    public static Singleton getInstance() {
        return INSTANCE;
    }
}

// Test class to show the singleton works
class SingletonTest {
    public static void main(String[] args) {
        // Get the instance twice
        Singleton object1 = Singleton.getInstance();
        Singleton object2 = Singleton.getInstance();
        
        // Print their hashcodes (unique ID for each object)
        System.out.println("Hashcode of Object 1: " + object1.hashCode());
        System.out.println("Hashcode of Object 2: " + object2.hashCode());
        
        // If the hashcodes are the same, they are the exact same object
    }
} 