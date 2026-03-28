// Singleton with lazy initialization using synchronized lock.
// First check: is instance already made? (fast, no lock needed)
// If not made yet, lock and check again (prevent two threads making two instances)
// volatile: tells Java to always read the true value from memory

public class SingletonSyn {

    // Instance starts as empty (null)
    // volatile: make sure all threads see the latest value
    private static volatile SingletonSyn INSTANCE = null;

    // Nobody can create a new instance
    private SingletonSyn() {}

    // Get the singleton instance (lazy initialization)
    public static SingletonSyn getInstance() {
        // First check: does the instance exist? (no lock, very fast)
        if (INSTANCE == null) {
            // Instance doesn't exist yet, lock the class
            synchronized (SingletonSyn.class) {
                // Check again: maybe another thread created it while we waited for the lock
                if (INSTANCE == null) {
                    // Still empty? Create the instance now
                    INSTANCE = new SingletonSyn();
                }
            }
        }
        // Return the instance (already exists now)
        return INSTANCE;
    }
}