package ru.stepup.learning.practics_oop;

public class OopColor {
    // В классе задаем поля
    int r, g, b;

    // Введем конструктор, чтоб значения r g b принимались при создании объектов в скобках сразу!, а не через точку
    public OopColor(int r, int g, int b) {
        this.r = r;
        this.g = g;
        this.b = b;
    }

    // Переопределим toString, чтоб объекты успешно выводились в строку
    @Override
    public String toString() {
        return "Color{" +
                "r= " + r +
                ", g= " + g +
                ", b= " + b +
                "}";
    }
}
