public class SheepFarm {
    public static void main(String[] args) {

        // Step 1: Create prototype
        Sheep blackPrototype = new BlackSheep("Baa Baa");

        // Step 2: Clone it
        Sheep clone1 = blackPrototype.clone();
        Sheep clone2 = blackPrototype.clone();

        // Step 3: Customize
        clone1.setName("Midnight");
        clone2.setName("Shadow");

        System.out.println(clone1.getName());
        System.out.println(clone2.getName());
    }
}