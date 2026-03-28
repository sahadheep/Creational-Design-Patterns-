public class FluentComputer {

    private String processor;
    private int memory;
    private int storage;
    private String graphicsCard;

    private FluentComputer(Builder builder) {
        this.processor = builder.processor;
        this.memory = builder.memory;
        this.storage = builder.storage;
        this.graphicsCard = builder.graphicsCard;
    }

    @Override
    public String toString() {
        return "Computer [processor=" + processor +
                ", memory=" + memory +
                ", storage=" + storage +
                ", graphicsCard=" + graphicsCard + "]";
    }

    public static class Builder {

        private String processor;
        private int memory;
        private int storage;
        private String graphicsCard;

        public Builder setProcessor(String processor) {
            this.processor = processor;
            return this;
        }

        public Builder setMemory(int memory) {
            this.memory = memory;
            return this;
        }

        public Builder setStorage(int storage) {
            this.storage = storage;
            return this;
        }

        public Builder setGraphicsCard(String graphicsCard) {
            this.graphicsCard = graphicsCard;
            return this;
        }

        public FluentComputer build() {
            return new FluentComputer(this);
        }
    }
}
