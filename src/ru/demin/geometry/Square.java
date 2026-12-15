package ru.demin.geometry;

public class Square extends Figure {
    private final double side;

    public Square(double side) {
        if (side <= 0) {
            throw new IllegalArgumentException("Сторона должна быть > 0");
        }
        this.side = side;
    }

    @Override
    public double area() {
        return side * side;
    }
}