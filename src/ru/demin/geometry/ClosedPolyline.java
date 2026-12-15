package ru.demin.geometry;


public class ClosedPolyline extends Polyline {

    public ClosedPolyline(Point[] points){
        super(points);
    }

    @Override
    public double length() {
        double result = super.length();
        Point first = points[0];
        Point last = points[points.length - 1];
        int dx = last.x - first.x;
        int dy = last.y - first.y;
        result += Math.sqrt(dx * dx + dy * dy);
        return result;
    }


}
