public class ClassicComputer {

    private String processor;
    private int memory;
    private int storage;
    private String graphicsCard;

    public void setProcessor(String processor) {
        this.processor = processor;
    }

    public void setMemory(int memory) {
        this.memory = memory;
    }

    public void setStorage(int storage) {
        this.storage = storage;
    }

    public void setGraphicsCard(String graphicsCard) {
        this.graphicsCard = graphicsCard;
    }

    @Override
    public String toString() {
        return "ClassicComputer [processor=" + processor +
                ", memory=" + memory +
                ", storage=" + storage +
                ", graphicsCard=" + graphicsCard + "]";
    }
}
