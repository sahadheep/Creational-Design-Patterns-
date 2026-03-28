public class ImmutableMain {
    public static void main(String[] args) {

    ImmutableComputer computer = new ImmutableComputer.Builder()
                .setProcessor("Intel i7")
                .setMemory(16)
                .setStorage(512)
                .setGraphicsCard("NVIDIA GTX 1660")
                .build();

        System.out.println(computer);
    }
}