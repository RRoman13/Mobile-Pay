package ru.stepup.learning.geometry;

import ru.stepup.learning.geometry.Dot;

//Создайте класс Квадрат (Square).
// Квадрат описывается следующими характеристиками:
//Координата левого верхнего угла по Х: целое число
//Координата левого верхнего угла по Y: целое число
//Длина стороны: целое число (sideLength)
//Создается путем указания координаты x и y левого верхнего угла и размера стороны
//Может быть приведен к строке вида “Квадрат в точке T со стороной N”,
// где N – длина стороны, а T – результат приведения к строке верхнего левого угла (toString)
//Состояние квадрата можно изменить в любой момент
//Длина стороны обязана быть всегда положительной
//Вместо координат X и Y можно использовать класс Точка из задачи 1 (точка координат).
//Задача считается решенной корректно, если выполняются требования инкапсуляции.
public class Square {

    private Dot leftUpDot;
    private int sideLength;

    public Square(Dot leftUpDot, int sideLength) {
        this.leftUpDot = leftUpDot;
        checksideLength(sideLength);
        this.sideLength = sideLength;
    }

    public void checksideLength(int sideLength){
        if (sideLength <= 0) {
            throw new IllegalArgumentException("sideLength must be > 0");
        }
    }

    public void setLeftUpDot(Dot leftUpDot) {
        this.leftUpDot = leftUpDot;
    }

    public void setSideLength(int sideLength) {
        this.sideLength = sideLength;
        checksideLength(sideLength);
    }

    @Override
    public String toString() {
        return "Square{" +
                "Квадрат в точке" + leftUpDot +
                " со стороной " + sideLength +
                '}';
    }
}
