public class Main {
    public static void main(String[] args) {
        Sheep original = new BlackSheep("Dolly");
        Sheep clone = original.clone();

        System.out.println("Before change:");
        System.out.println("Original: " + original.getName());
        System.out.println("Clone   : " + clone.getName());

        
        clone.setName("Molly");

        System.out.println("\nAfter changing clone name:");
        System.out.println("Original: " + original.getName());
        System.out.println("Clone   : " + clone.getName());
    }
}
