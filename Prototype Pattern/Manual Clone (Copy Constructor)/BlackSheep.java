public class BlackSheep implements Sheep {

    private String name;

    // Normal constructor
    public BlackSheep(String name) {
        this.name = name;
    }
    
    public BlackSheep(BlackSheep other) {
        this.name = other.name;
    }

    // Clone method
    public Sheep clone() {
        return new BlackSheep(this);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}