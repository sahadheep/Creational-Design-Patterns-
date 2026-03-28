// Singleton that creates the instance only when you first ask for it.
// Uses inner class trick: the inner class is loaded only when needed.
// This is thread-safe and efficient.

public class SingletonLazy {

    // Nobody can create a new instance
    private SingletonLazy() {}

    // Inner class that holds the instance (loaded only when needed)
    private static class Holder {
        // Create the instance here
        static final SingletonLazy INSTANCE = new SingletonLazy();
    }

    // Get the singleton instance (lazy initialization)
    public static SingletonLazy getInstance() {
        // First access loads the Holder class and creates the instance
        return Holder.INSTANCE;
    }
}

