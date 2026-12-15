package block_2_1;

public class ClosedPolyline extends Polyline{

    @Override
    public double length() {
        double result = super.length();
        Point first = getPoint(0);
        Point last = getPoint(points.length - 1);
        int dx = last.x - first.x;
        int dy = last.y - first.y;
        result += Math.sqrt(dx * dx + dy * dy);
        return result;
    }


}
