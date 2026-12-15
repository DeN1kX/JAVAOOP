package ru.demin.geometry;

public class Circle extends Figure {
    private final double radius;

    public Circle(double radius){
        if(radius <= 0){
            throw new IllegalArgumentException();
        }this.radius =radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}
