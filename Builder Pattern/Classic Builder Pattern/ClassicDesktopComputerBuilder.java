public class ClassicDesktopComputerBuilder implements ClassicComputerBuilder {

    private ClassicComputer computer;

    public ClassicDesktopComputerBuilder() {
        this.computer = new ClassicComputer();
    }

    @Override
    public ClassicComputerBuilder setProcessor(String processor) {
        computer.setProcessor(processor);
        return this;
    }

    @Override
    public ClassicComputerBuilder setMemory(int memory) {
        computer.setMemory(memory);
        return this;
    }

    @Override
    public ClassicComputerBuilder setStorage(int storage) {
        computer.setStorage(storage);
        return this;
    }

    @Override
    public ClassicComputerBuilder setGraphicsCard(String graphicsCard) {
        computer.setGraphicsCard(graphicsCard);
        return this;
    }

    @Override
    public ClassicComputer build() {
        ClassicComputer builtComputer = computer;
        computer = new ClassicComputer();
        return builtComputer;
    }
}
