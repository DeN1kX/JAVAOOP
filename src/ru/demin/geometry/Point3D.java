package ru.demin.geometry;


public final class Point3D extends Point {
    int z;
    Point3D(int x, int y, int z){
        super(x,y);
        this.z = z;
    }


    @Override
    public String toString() {
        return "Point3D{" +
                "z=" + z + ", " +super.toString() +
                '}';
    }
}
