public class WhiteSheep implements Sheep {

    private String name;

    public WhiteSheep(String name) {
        this.name = name;
    }

    public WhiteSheep(WhiteSheep other) {
        this.name = other.name;
    }

    public Sheep clone() {
        return new WhiteSheep(this);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}