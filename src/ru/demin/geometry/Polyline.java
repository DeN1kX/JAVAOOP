package ru.demin.geometry;


import java.util.Arrays;
import java.util.Objects;

public class Polyline implements Lengthable {
    Point[] points;

    Polyline(){points = new Point[0];}
    public Polyline(Point[] points){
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




    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Polyline)) return false;

        Polyline other = (Polyline) obj;

        int count1 = points.length - 1;
        int count2 = other.points.length - 1;


        if (this instanceof ClosedPolyline && !points[0].equals(points[points.length - 1])) {
            count1++;
        }

        if (other instanceof ClosedPolyline && !other.points[0].equals(other.points[other.points.length - 1])) {
            count2++;
        }


        if (count1 != count2) return false;

        for (int i = 0; i < count1; i++) {

            Point a1 = getPoint(i);
            Point a2 = getPoint(i + 1);

            boolean found = false;

            for (int j = 0; j < count2; j++) {

                Point b1 = other.getPoint(j);
                Point b2 = other.getPoint(j + 1);

                if ((a1.equals(b1) && a2.equals(b2)) || (a1.equals(b2) && a2.equals(b1))) {
                    found = true;
                    break;
                }
            }

            if (!found) return false;
        }

        return true;
    }
    private Point getPoint(int index) {

        if (index == points.length) {
            return points[0];
        }

        return points[index];
    }


    @Override
    public int hashCode() {

        int result = 0;
        for (int i = 0; i < points.length - 1; i++) {

            result += points[i].hashCode() + points[i + 1].hashCode();
        }

        if (this instanceof ClosedPolyline && !points[0].equals(points[points.length - 1])) {
            result += points[points.length - 1].hashCode() + points[0].hashCode();
        }
        return result;
    }


}