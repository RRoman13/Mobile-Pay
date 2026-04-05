package ru.stepup.payments;

public class PolymorphTask1 {
    //Создайте такой подкласс (Point3D) класса Point, который будет иметь не две, а три координаты на плоскости:
// X,Y,Z. Вместо класса приведенного в задании можно использовать сделанный ранее самостоятельно класс Точки.
    public static void main(String[] args) {
        Point dot1 = new Point(5, 4);
        Point dot1_2 = new Point3D(dot1, 12);
        Point3D dot2 = new Point3D(9, 7, 1);

        System.out.println(dot1);
        System.out.println(dot1_2);
        System.out.println(dot2);
    }
}


class Point {
    private int x, y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    @Override
    public String toString() {
        return "Point{" +
                "x=" + x +
                ", y=" + y +
                '}';
    }
}


class Point3D extends Point {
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