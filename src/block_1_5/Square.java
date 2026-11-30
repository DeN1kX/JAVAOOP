package block_1_5;

public class Square {
    Point topLeft;
    int side;

    Square(Point topLeft, int side){
        this.topLeft = topLeft;
        this.side = side;
    }

    Square(int x, int y, int side){
        this(new Point(x,y),side);
    }

    @Override
    public String toString() {
        return "Квадрат в точке " + topLeft + " со стороной " + side;
    }

    public Polyline toPolyline(){
        Point topRight = new Point(topLeft.x + side,topLeft.y);
        Point bottomLeft = new Point(topLeft.x, topLeft.y + side);
        Point bottomRight = new Point(topRight.x,topRight.y + side);
        Point[] points = {topLeft, topRight, bottomRight, bottomLeft,new Point(topLeft.x,topLeft.y)};
        return new Polyline(points);
    }


}
