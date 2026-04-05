package ru.stepup.learning.geometry;

public class Dot {
    //Координата Х и Y: числа
    private int x, y;

    public Dot(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    //Возвращает текстовое представление вида “{X;Y}”
    @Override
    public String toString() {
        return "Dot{X=" + x
                + ";" +
                "Y=" + y
                + "}";
    }

}
