interface Coffee {
    double getCost();
    String getIngredients();
}

class SimpleCoffee implements Coffee{
    public double getCost() {
        return 5.0;
    }

    public String getIngredients() {
        return "Simple coffee";
    }
}

class CoffeeDecorator implements Coffee {
    protected Coffee decoratedCoffee;

    public CoffeeDecorator(Coffee c) {
        this.decoratedCoffee = c;
    }

    @Override
    public double getCost() {
        return decoratedCoffee.getCost();
    }

    @Override
    public String getIngredients() {
        return decoratedCoffee.getIngredients();
    }
}

class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(Coffee c) {
        super(c);
    }

    @Override
    public double getCost() {
        return super.getCost() + 1.0;
    }

    @Override
    public String getIngredients() {
        return super.getIngredients() + ", Milk";
    }
}

class SugarDecorator extends CoffeeDecorator {
    public SugarDecorator(Coffee c) {
        super(c);
    }

    @Override
    public double getCost() {
        return super.getCost() + 0.5;
    }

    @Override
    public String getIngredients() {
        return super.getIngredients() + ", Sugar";
    }
}

public class DecoratorExample {
    public static void main(String[] args) {
        // Create a basic coffee
        Coffee coffee = new SimpleCoffee();
        System.out.println("Cost: " + coffee.getCost() + "; Ingredients: " + coffee.getIngredients());

        // Decorate with milk
        coffee = new MilkDecorator(coffee);
        System.out.println("Cost: " + coffee.getCost() + "; Ingredients: " + coffee.getIngredients());

        // Decorate with sugar
        coffee = new SugarDecorator(coffee);
        System.out.println("Cost: " + coffee.getCost() + "; Ingredients: " + coffee.getIngredients());
    }
}

