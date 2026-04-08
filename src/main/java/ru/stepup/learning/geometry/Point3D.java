package ru.stepup.learning.geometry;

//Создайте такой подкласс (Point3D) класса Point, который будет иметь не две, а три координаты на плоскости:
// X,Y,Z. Вместо класса приведенного в задании можно использовать сделанный ранее самостоятельно класс Точки.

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
