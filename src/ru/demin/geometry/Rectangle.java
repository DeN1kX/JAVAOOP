package ru.demin.geometry;

public class Rectangle extends Figure {
    private final double width;
    private final double height;

    public Rectangle(double width, double height){
        if(width <= 0 || height <= 0){
            throw new IllegalArgumentException();
        }
        this.height= height;
        this.width = width;
    }

    @Override
    public double area() {
        return height * width;
    }
}
