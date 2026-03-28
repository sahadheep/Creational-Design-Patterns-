package CloneProblem;

// Singleton that prevents cloning.
// If someone tries to copy this object using clone(), it will fail with an error.
// This protects the singleton guarantee.

public class Singleton implements Cloneable {

    // The one and only instance
    public static final Singleton INSTANCE = new Singleton();

    // Nobody can create a new instance
    private Singleton() {}

    // This method is called if someone tries to clone this object.
    // We throw an error to stop them.
    @Override
    protected Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException("Cannot copy singleton!");
    }
}

