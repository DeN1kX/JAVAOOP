package ru.demin.geometry;

public class Point implements Cloneable{
    int x,y;

    public Point(int x, int y){
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return "Point{" +
                "x=" + x +
                ", y=" + y +
                '}';
    }

    //5.1.2

    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Point other = (Point) obj;

        return x == other.x && y == other.y;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(x, y);
    }

    //5.2.2
    @Override
    public Point clone(){
        try {
            return (Point) super.clone();
        }catch (CloneNotSupportedException e){
            throw new AssertionError(e);
        }
    }
}
