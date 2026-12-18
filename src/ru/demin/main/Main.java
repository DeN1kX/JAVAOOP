package ru.demin.main;
import ru.demin.cities.BidirectionalCity;
import ru.demin.cities.City;
import ru.demin.geometry.ClosedPolyline;
import ru.demin.geometry.Line;
import ru.demin.geometry.Polyline;
import ru.demin.math.Calculator;
import ru.demin.math.Fractions;
import java.math.BigInteger;
import java.nio.channels.Pipe;
import java.util.List;

import ru.demin.math.PowerCalculator;
import ru.demin.geometry.Point;
import ru.demin.exceptions.*;
import ru.demin.people.Student;
import ru.demin.task_4_2.ConnectionReader;
import ru.demin.task_4_2.ExampleConnector;
import ru.demin.task_4_2.StringCalculator;

public class Main {
    public static void main(String[] args) {
        System.out.println("Готово");

        double result = Calculator.sum(7, new Fractions(11,3),3.21, new BigInteger("12345678912345678912"));
        System.out.println(result);

        double result2 = PowerCalculator.power("2", "3");
        System.out.println(result2);


        Point point1 = new Point(10,20);

        java.awt.Point point2 = new java.awt.Point(30,40);

        System.out.println(point1);
        System.out.println(point2);

        //4.1.
        Connection connection = new Connection("192.168.0.1");

        System.out.println("Подключение открыто: " + connection.isOpen());

        try {
            System.out.println(connection.nextString());
        } catch (ConnectionLostException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        connection.close();

        System.out.println("Подключение открыто: " + connection.isOpen());

        try {
            System.out.println(connection.nextString());
        } catch (AlreadyClosedException e) {
            System.out.println("Ресурс уже закрыт!");
        } catch (ConnectionLostException e) {
            System.out.println("Потеря соединения!");
        }

        //4.2.1
        try {
            ConnectionReader.readData();
        }catch (ConnectionLostException e){
            System.out.println("Потеря связи " + e.getMessage());
        }

        //4.2.2
        List<String> value = List.of("100", "abc", "2","5");
        System.out.println(StringCalculator.divide(value));

        //4.2.4
        ExampleConnector connector = new ExampleConnector();
        Connection connection1 = new Connection("demin.edu");
        try {
            connector.makeConnect(connection1);
        }catch (ConnectionLostException e){
            System.out.println("Потери соединения");
            connector.unregister();
        }catch (RuntimeException e){
            System.out.println("игнорируется");
        }

        //5.1.1

        Fractions f1 = new Fractions(1,2);
        Fractions f2 = new Fractions(1,2);
        Fractions f3 = new Fractions(2,1);
        System.out.println(f1.equals(f2));
        System.out.println(f3.equals(f2));
        System.out.println(f1.hashCode()== f2.hashCode());

        //5.1.2
        Point p1 = new Point(1,2);
        Point p2 = new Point(1,2);
        System.out.println(p1.equals(p2));

        //5.1.3
        Line l1 = new Line(1,2,3,4);
        Line l2 = new Line(3,4,1,2);
        Line l3 = new Line(5,6,7,8);
        System.out.println(l1.equals(l2));
        System.out.println(l1.equals(l3));
        System.out.println(l1.hashCode() == l2.hashCode());

        //5.1.4
        Point a = new Point(1, 2);
        Point b = new Point(3, 4);
        Point c = new Point(7, 8);

        Polyline poly1 = new Polyline(new Point[]{a, b, c});

        ClosedPolyline poly2 = new ClosedPolyline(new Point[]{a, b, c});

        Polyline poly3 = new Polyline(new Point[]{a, b, c, a});

        Polyline poly4 = new Polyline(new Point[]{c, b, a, c});

        System.out.println(poly1.equals(poly2));

        System.out.println(poly2.equals(poly3));

        System.out.println(poly2.equals(poly4));

        System.out.println((poly2.hashCode() == poly3.hashCode()));

        //5.1.5
        City destination1 = new City("Москва");
        City destination2 = new City("Казань");

        City city1 = new City("Город 1");
        City city2 = new City("Город 2");

        city1.addRoad(destination1, 100);
        city1.addRoad(destination2, 200);

        city2.addRoad(destination2, 999);
        city2.addRoad(destination1, 500);

        System.out.println("Одинаковые направления: " + city1.equals(city2));

        System.out.println("Одинаковый hashCode: " + (city1.hashCode() == city2.hashCode()));

        City city3 = new City("Обычный");
        BidirectionalCity city4 = new BidirectionalCity("Двусторонний");

        city3.addRoad(destination1, 10);
        city4.addRoad(destination1, 500);

        System.out.println("City и BidirectionalCity: " + city3.equals(city4));

        //5.1.6
        Student s1 = new Student("Иван", 5, 4, 3);
        Student s2 = new Student("Иван", 4, 4, 4);
        Student s3 = new Student("Пётр", 4, 4, 4);

        System.out.println("Одинаковое имя и средний балл: " + s1.equals(s2));

        System.out.println("Разные имена: " + s1.equals(s3));

        System.out.println(s1.hashCode() == s2.hashCode());


        // 5.2.1 Дробь
        Fractions fr1 = new Fractions(3, 5);
        Fractions fr2 = f1.clone();
        System.out.println(f1.equals(f2));


        // 5.2.2 Точка
        Point po1 = new Point(10, 20);
        Point po2 = p1.clone();

        System.out.println(p1 != p2);
        System.out.println(p1.equals(p2));


        // 5.2.3 Линия
        Line li1 = new Line(new Point(0, 0), new Point(10, 10));
        Line li2 = l1.clone();

        System.out.println( (l1 != l2));
        System.out.println(l1.equals(l2));

    }

}
