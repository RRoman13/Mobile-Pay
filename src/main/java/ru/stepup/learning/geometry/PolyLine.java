package ru.stepup.learning.geometry;

import ru.stepup.learning.geometry.Measurable;

import java.util.Arrays;

public class PolyLine implements Measurable {
    public Dot[] polyLine;

    public PolyLine() { //При создании объекта можно ничего не указывать
        this.polyLine = new Dot[0];
    }

    public PolyLine(Dot[] polyLine) { //, или указать начальный набор Точек
        this.polyLine = polyLine;
    }

    // “Линия [Т1,T2,…,TN]”, где TN – это результат приведения к строке Точки с номером N
    @Override
    public String toString() {
        return "Линия " + Arrays.toString(polyLine);
    }

    //Может вернуть массив Линий (getLines)
    public Line[] getLines() {
        int countElemLine = this.polyLine.length - 1; // Кол-во элементов массива линий = кол-во точек ломанной - 1
        Line[] lines = new Line[countElemLine];
        if (this.polyLine.length <= 1) {
            return new Line[0]; // Пустой массив линий, если точек не более 1
        } else {
            for (int i = 0; i < countElemLine; i++) {
                Dot begin = this.polyLine[i]; //Начальная точка каждой линии
                Dot end = this.polyLine[i + 1]; //Конечная точка каждой линии
                lines[i] = new Line(begin, end); //Элемент массива линия состоит из 2 точек (класс Line)
            }
            return lines;
        }
    }

    //Может вернуть свою длину (getLength)
    public double getLength() {
        double lenPolyLine = 0;

        for (int i = 0; i < this.polyLine.length - 1; i++) { // По аналогии с методом getLines нужно ориентироваться
            // на кол-во линий в ломаной, а не на кол-во точек
            int dx = this.polyLine[i].getX() - this.polyLine[i + 1].getX();
            int dy = this.polyLine[i].getY() - this.polyLine[i + 1].getY();
            double lenLine = Math.sqrt(dx * dx + dy * dy);
            lenPolyLine = lenPolyLine + lenLine;
        }
        return lenPolyLine;
    }
}
