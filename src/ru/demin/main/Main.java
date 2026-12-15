package ru.demin.main;
import ru.demin.math.Calculator;
import ru.demin.math.Fractions;
import java.math.BigInteger;
import ru.demin.math.PowerCalculator;
import ru.demin.geometry.Point;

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
    }
}
