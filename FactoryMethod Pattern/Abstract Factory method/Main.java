public class Main {
    public static void main(String[] args) {

        MealFactory factory = new ItalianMealFactory();

        Pizza pizza = factory.createPizza();
        GarlicBread bread = factory.createGarlicBread();
        Drink drink = factory.createDrink();

        pizza.prepare();
        bread.serve();
        drink.pour();
    }
}