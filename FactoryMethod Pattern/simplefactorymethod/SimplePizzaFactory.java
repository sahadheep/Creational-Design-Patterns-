package simplefactorymethod;

class SimplePizzaFactory {

    public static Pizza createPizza(String type) {

        if (type.equalsIgnoreCase("margherita")) {
            return new MargheritaPizza();
        }
        else if (type.equalsIgnoreCase("pepperoni")) {
            return new PepperoniPizza();
        }
        else {
            throw new IllegalArgumentException("Invalid pizza type");
        }
    }
}
