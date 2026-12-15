package ru.demin.geometry;


import java.util.Arrays;

public class Polyline implements Lengthable {
    Point[] points;

    Polyline(){points = new Point[0];}
    Polyline(Point[] points){
        this.points = points;
    }

    @Override
    public String toString() {
        return "Polyline{" +
                "points=" + Arrays.toString(points) +
                '}';
    }
    @Override
    public double length(){
        if(points == null || points.length  < 2){
            return 0;
        }double sum = 0;
        for(int i = 0; i< points.length-1; i++){
            int dx = points[i + 1].x - points[i].x;
            int dy = points[i + 1].y - points[i].y;
            sum += Math.sqrt(dx*dx + dy*dy);
        }
        return sum;
    }

    public void add(Point... point){
        Point[] newPoints = new Point[points.length + point.length];

        for(int i = 0; i < points.length; i++){
            newPoints[i] = points[i];
        }
        for(int i = 0; i < point.length; i++){
            newPoints[points.length + i] = point[i];
        }
        points = newPoints;
    }
}