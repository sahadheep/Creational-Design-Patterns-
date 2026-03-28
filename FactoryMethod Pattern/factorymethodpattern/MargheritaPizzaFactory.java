package factorymethodpattern;

class MargheritaPizzaFactory implements FactoryMethodPizzaFactory {

    public Pizza createPizza() {
        return new MargheritaPizza();
    }
}
