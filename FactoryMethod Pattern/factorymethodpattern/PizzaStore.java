package factorymethodpattern;

public class PizzaStore {

    public static void main(String[] args) {

        FactoryMethodPizzaFactory factory = new MargheritaPizzaFactory();

        Pizza pizza = factory.createPizza();

        pizza.prepare();
        pizza.bake();
        pizza.cut();
        pizza.box();
    }
}
