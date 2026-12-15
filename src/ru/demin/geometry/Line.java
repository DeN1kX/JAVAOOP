package ru.demin.geometry;

public class Line implements Lengthable {
    private Point start;
    private Point end;

    Line(Point start, Point end){
        this.start = new Point(start.x, start.y);
        this.end = new Point(end.x, end.y);
    }
    Line(int x1, int y1, int x2, int y2){
        this.start = new Point(x1, y1);
        this.end = new Point(x2, y2);
    }

    @Override
    public String toString() {
        return "Line{" +
                "start=" + start +
                ", end=" + end +
                '}';
    }


    public double length(){
        double catet1 = end.x-start.x;
        double catet2 = end.y- start.y;
        double gipotenuza = (double) Math.sqrt(catet1 * catet1 + catet2 * catet2);
        return gipotenuza;

    }

    public Point getStart() {
        return new Point(start.x, start.y);
    }

    public Point getEnd() {
        return new Point(end.x, end.y);
    }

    public void setStart(Point start) {
        this.start = new Point(start.x, start.y);
    }

    public void setEnd(Point end) {
        this.end = new Point(end.x, end.y);
    }
}
