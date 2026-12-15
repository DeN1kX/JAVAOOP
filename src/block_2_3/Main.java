package block_2_3;

public class Main {
    public static double processNumbers(Number[] number){
        double sum = 0 ;
        for(Number n : number){
            sum += n.doubleValue();
        }
        return sum;
    }

    public static void singAll(Bird[] birds){
        for(Bird bird : birds){
            bird.sing();
        }
    }

    public static double totalArea(Figures... figure){
        double sum = 0;
        for(Figures f : figure){
            sum += f.area();
        }
        return sum;
    }

    public static void meowAll(Meowing... cat){
        for(Meowing m : cat){
            m.meow();
        }
    }

    public static double totalLength(Lengthable... objects){
        double sum = 0;
        for(Lengthable object : objects){
            sum += object.length();
        }
        return sum;
    }

    public static Polyline merge(PolylineSource... sources){
        Polyline result = new Polyline();
        for(PolylineSource source : sources){
            Polyline p = source.getPolyline();

            if(p != null && p.points != null){
                result.add(p.points);
            }
        }
        return result;
    }

    public static void main(String[] args) {


        Number[] set1 = {2, new Fractions(3, 5), 2.3};
        Number[] set2 = {3.6, new Fractions(49, 12), 3, new Fractions(3, 2)};
        Number[] set3 = {new Fractions(1, 3), 1};

        System.out.println(processNumbers(set1));
        System.out.println(processNumbers(set2));
        System.out.println(processNumbers(set3));


        Bird[] birds = {new Sparrow(),new Sparrow(), new Parrot("pa pa pa pa pa pap pa"), new Cuckoo()};
        singAll(birds);


        System.out.println(totalArea(new Circle(2), new Square(3), new Rectangle(3,4),new Square(5)));



        meowAll(new Cat("Barsic"), new Cat("Murka"));



        Line line = new Line(0, 0, 2, 4);
        Polyline polyline = new Polyline();
        polyline.add(new Point(0,0), new Point(3,0), new Point(3,4));
        System.out.println(line.length());
        System.out.println(polyline.length());
        System.out.println(totalLength(line, polyline));;


        Square2_3_6 square = new Square2_3_6(0, 0, 10);

        Polyline polyline1 = square.getPolyline();

        System.out.println("Класс объекта: " + polyline.getClass().getSimpleName());

        System.out.println("Количество точек: " + polyline.points.length);

        System.out.println("Длина: " + polyline.length());


        Square2_3_6 sq1 = new Square2_3_6(0,0,10);
        Square2_3_6 sq2 = new Square2_3_6(20,20,5);
        Polyline merged = merge(sq1, sq2);

        System.out.println(merged);
        System.out.println(merged.points.length);
        System.out.println(merged.length());

        Shooter unarmed = new Shooter("Стрелок");
        unarmed.shoot();

        Shooter pistol = new Shooter("Snake");
        Gun glock = new Gun(8);
        glock.reloading(6);
        pistol.setWeapon(glock);
        pistol.shoot();

        Shooter assault_rifle = new Shooter("Big Boss");
        Gun AK_47 = new Gun(30);
        AK_47.reloading(30);
        assault_rifle.setWeapon(AK_47);
        for(int i = 0; i < AK_47.getBullets(); i++){
            assault_rifle.shoot();
        }



        Student vasya = new Student("Вася", g -> g == 0 || g == 1);
        vasya.addGrades(1);
        vasya.addGrades(0);

        Student petya = new Student("Петя", g -> g % 2 == 0);
        petya.addGrades(2);
        petya.addGrades(4);
        petya.addGrades(10);

        System.out.println(vasya);
        System.out.println(petya);

        Student noRules = new Student("Без правил");
        noRules.addGrades(100);
        noRules.addGrades(-50);
        System.out.println(noRules);

    }


}
