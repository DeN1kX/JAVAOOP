package ru.demin.math;
import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;

public class PowerCalculator {
    public static double power(String x, String y){
        int numberX = parseInt(x);
        int numberY = parseInt(y);
        return pow(numberX, numberY);
    }
}
