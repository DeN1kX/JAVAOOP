package block_2_1;

public class Main {
    public static void main(String[] args) {
        BidirectionalCity a = new BidirectionalCity("A");
        BidirectionalCity b = new BidirectionalCity("B");
        a.addRoad(b, 100);
        System.out.println("Из А: " + a);
        System.out.println("Из Б: " + b);
        a.removeRoad(b);
        System.out.println("Из А после удаления: " + a);
        System.out.println("Из Б после удаления: " + b);


        Automatic auto = new Automatic();
        auto.reloading(5);
        auto.shoot();

        auto.reloading(30);
        auto.shoot(1);
    }
}
