package slip10;


interface FlyBehavior {
    void fly();
}

class FlyWithWings implements FlyBehavior {
    public void fly() { System.out.println("I'm flying!!"); }
}

class FlyNoWay implements FlyBehavior {
    public void fly() { System.out.println("I can't fly"); }
}

class FlyRocketPowered implements FlyBehavior {
    public void fly() { System.out.println("I'm flying with a rocket!"); }
}

interface QuackBehavior {
    void quack();
}

class Quack implements QuackBehavior {
    public void quack() { System.out.println("Quack"); }
}

class Squeak implements QuackBehavior {
    public void quack() { System.out.println("Squeak"); }
}

class MuteQuack implements QuackBehavior {
    public void quack() { System.out.println("<< Silence >>"); }
}

abstract class Duck {
    FlyBehavior flyBehavior;       
    QuackBehavior quackBehavior;   

    abstract void display();

    void performFly()   { flyBehavior.fly(); }
    void performQuack() { quackBehavior.quack(); }

    void swim() { System.out.println("All ducks float"); }

    void setFlyBehavior(FlyBehavior fb)     { flyBehavior = fb; }
    void setQuackBehavior(QuackBehavior qb) { quackBehavior = qb; }
}

class MallardDuck extends Duck {
    MallardDuck() {
        flyBehavior = new FlyWithWings();
        quackBehavior = new Quack();
    }
    void display() { System.out.println("I'm a Mallard Duck"); }
}

class ModelDuck extends Duck {
    ModelDuck() {
        flyBehavior = new FlyNoWay();
        quackBehavior = new Quack();
    }
    void display() { System.out.println("I'm a Model Duck"); }
}

public class Main {
    public static void main(String[] args) {
        Duck mallard = new MallardDuck();
        mallard.display();
        mallard.performFly();
        mallard.performQuack();

        System.out.println();

        Duck model = new ModelDuck();
        model.display();
        model.performFly();
        model.setFlyBehavior(new FlyRocketPowered());   
        model.performFly();
        model.setQuackBehavior(new MuteQuack());
        model.performQuack();
    }
}
