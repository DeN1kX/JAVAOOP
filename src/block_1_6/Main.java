package block_1_6;

import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        //1.6.1
        House h1 = new House(2);
        System.out.println(h1);
        System.out.println(h1.getFloors());


        //1.6.2
        Name n = new Name("Петр","Данько","Иванович");
        System.out.println(n.getName());
        String fullName = n.getName() + " " + n.getSurname() + " " + n.getPatronymic();
        System.out.println(fullName);

        //1.6.3
        Square sq = new Square(5, 3, 23);
        System.out.println(sq.getSide());
        sq.setSide(10);
        System.out.println(sq.getSide());

        //1.6.4
        System.out.println(new Fractions(1, -3));
        System.out.println(new Fractions(-1, 3));
        System.out.println(new Fractions(1, 3));

        //1.6.5
        Gun g = new Gun(7);
        g.reloading(3);
        for(int i = 0; i < 5; i++){
            g.shoot();
        }
        g.reloading(8);
        for(int i = 0; i < 2; i++){
            g.shoot();
        }
        g.unloading();
        g.shoot();
        //1.6.6
        Point p = new Point(1, 1);
        Line l1 = new Line(p, new Point(5, 5));
        Line l2 = new Line(p, new Point(9, 9));

        p.x = 999;
        System.out.println(l1.getStart());
        System.out.println(l2.getStart());

        l1.getStart().x = 777;
        System.out.println(l1.getStart());

        l2.setStart(new Point(2, 2));
        System.out.println(l2.getStart());
        System.out.println(l1.getStart());

        //1.6.7
        People ded = new People(null, new Name("Иван", "Иванов", "Иванович"));
        People otec = new People(ded, new Name("Пётр", null, "Иванович"));
        People syn = new People(otec, new Name("Сергей", null, "Петрович"));

        System.out.println(syn.getSurname());
        System.out.println(syn.getName());
        System.out.println(syn.getFather());
        System.out.println(syn);

        //1.6.8
        Student s = new Student("Vasa", 3,5,4);
        s.addGrades(2);
        System.out.println(Arrays.toString(s.getGrades()));

        //1.6.9
        City a = new City("A");
        City b = new City("B");

        a.addRoad(b, 5);
        System.out.println(a);

        a.addRoad(b, 10);
        System.out.println(a);
        System.out.println(a.getRoads().size());

        a.removeRoad(b);
        System.out.println(a.getRoads().size());

        ArrayList<Road> init = new ArrayList<>();
        init.add(new Road(a, 15));
        init.add(new Road(b, 20));
        City c = new City("C", init);
        System.out.println(c);


        //1.6.10
        Department it = new Department("IT");
        Department hr = new Department("HR");

        Employee vasya = new Employee("Вася");
        Employee petya = new Employee("Петя");

        it.addEmployee(vasya);
        System.out.println(vasya);

        hr.setBoss(petya);
        System.out.println(petya);

        hr.setBoss(vasya);
        System.out.println(vasya);
        System.out.println(petya);

        it.addEmployee(vasya);
        System.out.println(vasya);
        System.out.println(hr.getBoss());
    }
}
