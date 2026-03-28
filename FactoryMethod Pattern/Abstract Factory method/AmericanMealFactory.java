class AmericanMealFactory implements MealFactory {

    public Pizza createPizza() {
        return new AmericanPizza();
    }

    public GarlicBread createGarlicBread() {
        return new AmericanGarlicBread();
    }

    public Drink createDrink() {
        return new AmericanDrink();
    }
}