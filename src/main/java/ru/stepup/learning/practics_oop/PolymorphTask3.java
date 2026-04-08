package ru.stepup.learning.practics_oop;

import ru.stepup.learning.geometry.*;

// Имеем два класса: Линия (Line) и Ломаная линия (PolyLine).
// У обоих классов присутствует метод расчёта длины (getLength).
// Обеспечьте обоим классам общий интерфейс (Measurable).
// Разработайте метод, который принимает набор объектов, тип которых совпадает с разработанным интерфейсом.
// Передайте в этот метод одну обычную Ломаную из задачи №2 Ломаная и одну Замкнутую из задачи №3
// и выведите результат на экран.
public class PolymorphTask3 {

    public static void printLength(Measurable obj) {
        double len = obj.getLength();
        System.out.println("Метод подсчета длины с объектами с типом интерфейса классов. Длина = " + len);
    }

    public static void printLength (Measurable[] objects){
        double len = 0;
        for (int i = 0; i < objects.length; i++) {
            len += objects[i].getLength();
        }
        System.out.println("Метод подсчета длины с объектами с типом интерфейса классов. Длина = " + len);
    }
}


