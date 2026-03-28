package simplefactorymethod;

public class PizzaStore {

    public static void main(String[] args) {

        Pizza pizza = SimplePizzaFactory.createPizza("margherita");

        pizza.prepare();
        pizza.bake();
        pizza.cut();
        pizza.box();
    }
}
