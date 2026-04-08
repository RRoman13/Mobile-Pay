package ru.stepup.learning.geometry;
// Задание 1 - Создайте класс Точка, расположенную на двумерной плоскости, которая описывается:
//Координата Х: число
//Координата Y: число
//При создании требует указать обе координаты
//Может возвращать текстовое представление вида “{X;Y}”
// Далее необходимо создать три объекта точки: {1;3} {1;3} {5;8}
// Выведите на экран текстовое представление этих точек и результат сравнения точек между
//собой. Убедитесь, что оба сравнения дали false.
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
