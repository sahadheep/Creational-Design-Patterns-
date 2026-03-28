public class ClassicComputerDirector {

    private final ClassicComputerBuilder builder;

    public ClassicComputerDirector(ClassicComputerBuilder builder) {
        this.builder = builder;
    }

    public ClassicComputer constructGamingDesktop() {
        return builder
                .setProcessor("Intel i7")
                .setMemory(16)
                .setStorage(512)
                .setGraphicsCard("NVIDIA GTX 1660")
                .build();
    }
}
