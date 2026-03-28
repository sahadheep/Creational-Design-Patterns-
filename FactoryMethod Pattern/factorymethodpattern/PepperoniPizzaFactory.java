package factorymethodpattern;

class PepperoniPizzaFactory implements FactoryMethodPizzaFactory {

    public Pizza createPizza() {
        return new PepperoniPizza();
    }
}
