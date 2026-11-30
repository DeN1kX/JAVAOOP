package block_1_5;


public class Main {
    public static void main(String[] args) {
        //1.5.1
        Gun gun = new Gun(3);
        for(int i = 0; i < 5; i++){
           gun.shoot();
        }

        //1.5.2
        Cat cat = new Cat("Барсик");
        System.out.println(cat);
        cat.Meow1();
        cat.Meow(3);

        //1.5.3
        Point p1 = new Point(1,1);
        Point p2 = new Point(10,15);
        Line l1 = new Line(p1,p2);
        System.out.println(l1.length());

        //1.5.4
        People grandfather = new People(new Name("Иван", "Иванов"));
        People father = new People(grandfather, new Name("Пётр"));
        People son = new People(father, new Name("Алексей", "Петрович",null));
        System.out.println(son);

        //1.5.5
        Fractions f1 = new Fractions(2,2);
        Fractions f2 = new Fractions(3,3);
        Fractions result1 = f1.sum(f2);
        System.out.println(result1);

        Fractions result2 = f2.sum(3);
        System.out.println(result2);

        Fractions result3 = f1.minus(f2);
        System.out.println(result3);

        Fractions result4 = f2.minus(5);
        System.out.println(result4);

        Fractions result5 = f1.mul(f2);
        System.out.println(result5);

        Fractions result6 = f1.mul(5);
        System.out.println(result6);

        Fractions result7 = f1.div(f2);
        System.out.println(result7);

        Fractions result8 = f2.div(5);
        System.out.println(result8);

        Fractions result = f1.sum(f2).div(f1).minus(5);
        System.out.println(result);

        //1.5.6
        Student vasya = new Student("Вася", 3,4,5,4);
        Student petya = new Student("Петя", 5,5,5,5);
        System.out.println(vasya.averageGrade());
        System.out.println(vasya.isExcellentStudent());
        System.out.println(petya.averageGrade());
        System.out.println(petya.isExcellentStudent());

        //1.5.7
        Point point1 = new Point(1, 5);
        Point point2 = new Point(2, 8);
        Point point3 = new Point(5, 3);

        Polyline pl = new Polyline(new Point[]{point1, point2, point3});

        System.out.println(pl.length());

        pl.add(new Point(5, 15), new Point(8, 10));

        System.out.println(pl.length());

        //1.5.8
        Square sq = new Square(5, 3, 23);
        Polyline pln = sq.toPolyline();

        System.out.println(pln.length());

        pln.points[pln.points.length - 1] = new Point(15, 25);
        System.out.println(pln.length());


    }
}
