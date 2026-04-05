package ru.stepup.learning.geometry;

public class Point3D extends Point {
    private int z;

    public Point3D(int x, int y, int z) {
        super(x, y);
        this.z = z;
    }

    public Point3D(Point dot, int z) {
        super(dot.getX(), dot.getY());
        this.z = z;
    }

    public int getZ() {
        return z;
    }

    @Override
    public String toString() {
        return "Point3D{" +
                super.toString() +
                ", z=" + z +
                '}';
    }
}
