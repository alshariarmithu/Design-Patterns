
public class Main {

    public static void main(String[] args) {
        Duck mallard = new MallardDuck();
        mallard.display();
        mallard.performFly();
        mallard.performQuack();

        System.out.println("------");

        Duck rubber = new RubberDuck();
        rubber.display();
        rubber.performFly();
        rubber.performQuack();

        System.out.println("------ Changing behavior at runtime ------");

        rubber.setFlyBehavior(new FlyWithWings());
        rubber.performFly();
    }
}
