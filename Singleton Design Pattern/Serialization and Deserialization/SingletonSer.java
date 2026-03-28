package Serialization;

// This is a singleton that can be saved and loaded from files.
// The main issue: when you load a saved object, Java creates a new copy.
// Solution: use readResolve() to return the one true instance.
import java.io.Serializable;

public class SingletonSer implements Serializable {

    // Version number for saving/loading (required for Serializable)
    private static final long serialVersionUID = 1L;

    // The one and only instance
    public static final SingletonSer INSTANCE = new SingletonSer();

    // Store some value in this singleton
    private int value;

    // Nobody can create a new instance from outside
    private SingletonSer() {}

    // Set the value
    public void setValue(int value) {
        this.value = value;
    }

    // Get the value
    public int getValue() {
        return value;
    }

    // When Java loads a saved object, call this method.
    // This method returns the original instance instead of creating a new copy.
    protected Object readResolve() {
        return INSTANCE;
    }
}