package block_1_5;

public class Line {
    Point start, end;

    Line(Point start, Point end){
        this.start = start;
        this.end = end;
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


    int length(){
        int catet1 = end.x-start.x;
        int catet2 = end.y- start.y;
        int gipotenuza = (int) Math.sqrt(catet1 * catet1 + catet2 * catet2);
        return gipotenuza;

    }
}
