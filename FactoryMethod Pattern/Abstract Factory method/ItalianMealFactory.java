class ItalianMealFactory implements MealFactory {

    public Pizza createPizza() {
        return new ItalianPizza();
    }

    public GarlicBread createGarlicBread() {
        return new ItalianGarlicBread();
    }

    public Drink createDrink() {
        return new ItalianDrink();
    }
}