public class SheepFarm {
    public static void main(String[] args) throws CloneNotSupportedException {

        Sheep original = new Sheep("Baa Baa");

        Sheep clone1 = (Sheep) original.clone();
        Sheep clone2 = (Sheep) original.clone();

        clone1.setName("Midnight");
        clone2.setName("Shadow");

        System.out.println(clone1.getName());
        System.out.println(clone2.getName());
    }
}