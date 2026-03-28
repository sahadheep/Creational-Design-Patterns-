public class SheepFarm {
    public static void main(String[] args) {

        SheepRegistry registry = new SheepRegistry();

        // Step 1: Register prototypes
        registry.addSheep("black", new BlackSheep("Baa Baa"));
        registry.addSheep("white", new WhiteSheep("Fleecy"));

        // Step 2: Get clones
        Sheep sheep1 = registry.getSheep("black");
        Sheep sheep2 = registry.getSheep("white");

        // Step 3: Customize
        sheep1.setName("Midnight");
        sheep2.setName("Snowball");

        System.out.println("Black sheep: " + sheep1.getName());
        System.out.println("White sheep: " + sheep2.getName());
    }
}