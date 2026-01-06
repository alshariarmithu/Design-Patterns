
public class RubberDuck extends Duck {

    public RubberDuck() {
        flyBehavior = new FlyNoWay();
        quackBehavior = new NoQuack();
    }

    @Override
    public void display() {
        System.out.println("Rubber Duck");
    }

}
