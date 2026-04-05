package ru.stepup.learning.practics_oop;

import ru.stepup.learning.geometry.Point;
import ru.stepup.learning.geometry.Point3D;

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


