interface Beverage {
    String getDescription();
    double cost();
}

class Espresso implements Beverage {
    public String getDescription() {
        return "Espresso";
    }

    public double cost() {
        return 900;
    }
}

class Tea implements Beverage {
    public String getDescription() {
        return "Tea";
    }

    public double cost() {
        return 500;
    }
}

class Latte implements Beverage {
    public String getDescription() {
        return "Latte";
    }

    public double cost() {
        return 1200;
    }
}

class Cappuccino implements Beverage {
    public String getDescription() {
        return "Cappuccino";
    }

    public double cost() {
        return 1100;
    }
}

abstract class BeverageDecorator implements Beverage {
    protected Beverage beverage;

    public BeverageDecorator(Beverage beverage) {
        this.beverage = beverage;
    }
}

class Milk extends BeverageDecorator {
    public Milk(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + " + Milk";
    }

    public double cost() {
        return beverage.cost() + 100;
    }
}

class Sugar extends BeverageDecorator {
    public Sugar(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + " + Sugar";
    }

    public double cost() {
        return beverage.cost() + 50;
    }
}

class WhippedCream extends BeverageDecorator {
    public WhippedCream(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + " + WhippedCream";
    }

    public double cost() {
        return beverage.cost() + 150;
    }
}

class Syrup extends BeverageDecorator {
    public Syrup(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + " + Syrup";
    }

    public double cost() {
        return beverage.cost() + 200;
    }
}

public class Decoratorhw {
    public static void main(String[] args) {

        Beverage order1 = new Espresso();
        order1 = new Milk(order1);
        order1 = new Sugar(order1);

        System.out.println(order1.getDescription());
        System.out.println("Price: " + order1.cost());

        System.out.println();

        Beverage order2 = new Cappuccino();
        order2 = new WhippedCream(order2);
        order2 = new Syrup(order2);

        System.out.println(order2.getDescription());
        System.out.println("Price: " + order2.cost());
    }
}