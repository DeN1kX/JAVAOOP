package block_2_1;



import java.util.Arrays;

public class Polyline {
    Point[] points;

    Polyline(){}
    Polyline(Point[] points){
        this.points = points;
    }

    @Override
    public String toString() {
        return "Polyline{" +
                "points=" + Arrays.toString(points) +
                '}';
    }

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

    public Point getPoint(int index){
        if(index < 0 || index >= points.length){
            throw new IndexOutOfBoundsException();
        }return points[index];
    }protected int size(){
        return points.length;
    }
}