package ru.stepup.learning.geometry;

import ru.stepup.learning.geometry.Measurable;

public class Line implements Measurable {
    public Dot begin;
    public Dot end;

    //Конструктор для объектов с указанием четырех целых чисел (x y начала и x y конца)
    public Line(int x1, int y1, int x2, int y2) {
        this(new Dot(x1, y1), new Dot(x2, y2)); // Конструктор, в котором создаются объекты класса "Точка"
    }

    //Конструктор для объектов с указанием двух Точек
    public Line(Dot begin, Dot end) {
        this.begin = begin;
        this.end = end;
    }

    //Может вернуть длину Линии.
    // Для расчёта длины следует использовать формулу расчёта гипотенузы:
    // корень суммы квадратов катетов. - Для извлечения корня можно использовать Math.sqrt.
    public double getLength() { // метод ничего не принимает
        int dx = this.end.getX() - this.begin.getX(); // а обращение к переменным идет при помощи this
        int dy = this.end.getY() - this.begin.getY();
        return Math.sqrt(dx * dx + dy * dy);
    }

    @Override
    public String toString() {
        return "Линия от " + begin
                + " до " + end;
    }

}
