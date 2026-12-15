package ru.demin.geometry;


public class Square2_3_6 implements PolylineSource {
    private Point topLeft;
    private int side;

    Square2_3_6(Point topLeft, int side){
        if(side <= 0){
            throw new IllegalArgumentException("Сторона должна быть > 0");
        }
        this.topLeft = new Point(topLeft.x, topLeft.y);
        this.side = side;
    }

    Square2_3_6(int x, int y, int side){
        this(new Point(x,y),side);
    }

    @Override
    public String toString() {
        return "Квадрат в точке " + topLeft + " со стороной " + side;
    }

    public Polyline getPolyline(){
        Point topRight = new Point(topLeft.x + side,topLeft.y);
        Point bottomLeft = new Point(topLeft.x, topLeft.y + side);
        Point bottomRight = new Point(topRight.x,topRight.y + side);
        Point[] points = {topLeft, topRight, bottomRight, bottomLeft};
        return new ClosedPolyline(points);
    }

    public int getSide() {
        return side;
    }

    public Point getTopLeft() {
        return new Point(topLeft.x, topLeft.y);
    }

    public void setSide(int side) {
        if(side <= 0){
            throw new IllegalArgumentException("Сторона должна быть > 0");
        }
        this.side = side;
    }
}
