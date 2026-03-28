public interface ClassicComputerBuilder {

    ClassicComputerBuilder setProcessor(String processor);

    ClassicComputerBuilder setMemory(int memory);

    ClassicComputerBuilder setStorage(int storage);

    ClassicComputerBuilder setGraphicsCard(String graphicsCard);

    ClassicComputer build();
}
