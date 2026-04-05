package ru.stepup.payments;
//Создайте класс Ломаная (PolyLine), которая будет представлять собой ломаную линию (см. пример на рис.1),
// которая описывается: массив Точек, через которые линия проходит
//При создании объекта можно ничего не указывать, или указать начальный набор Точек
//Может быть приведена к строковой форме вида
// “Линия [Т1,T2,…,TN]”, где TN – это результат приведения к строке Точки с номером N
//Может вернуть массив Линий (getLines)
//Может вернуть свою длину (getLength)
//Под Точкой имеется ввиду класс, созданный в задании 1 (точка координат).
//Под Линией имеется ввиду класс, созданный в задании 2 (линия).

//Необходимо выполнить следующие задачи:
//1. Создать Ломаную, проходящую через точки {1;5}, {2;8}, {5;3}, {8,9}
//2. Рассчитать длину Ломаной
//3. Получить у Ломаной массив Линий
//4. Рассчитать длину массива Линий
//5. Сравнить длину Ломаной и массива Линий: они должны совпасть
//6. Изменить координаты Точки {2,8} таким образом, чтобы она стала иметь значение {12,8}.
// Если изменения отразились в данной точке, в Ломаной и в двух Линиях массива (из пункта 3), то задача решена верно
//Подсказка: текстовое представление объекта лучше реализовывать в переопределенном методе toString()

import java.util.Arrays;

public class ObjClassTask3 {
    public static void main(String[] args) {
        //Создать Ломаную, проходящую через точки {1;5}, {2;8}, {5;3}, {8,9}
        Dot dot1 = new Dot(1, 5);
        Dot dot2 = new Dot(2, 8);
        Dot dot3 = new Dot(5, 3);
        Dot dot4 = new Dot(8, 9);
        Dot[] line = {dot1, dot2, dot3, dot4};
        PolyLine polyLine = new PolyLine(line);

        System.out.println("Ломанная - массив точек: " + polyLine);
        System.out.println("Ломанная - Длина массива точек: " + polyLine.polyLine.length);
        System.out.println("Ломанная - массив линий: " + Arrays.toString(polyLine.getLines()));
        System.out.println("Ломанная - Длина массива линий: " + polyLine.getLines().length);
        System.out.println("Длина всех линий в ломаной = " + polyLine.getLength());
        System.out.println();
        System.out.println("Изменились координаты Точки {2,8} таким образом, чтобы она стала иметь значение {12,8}.");
        dot2.setX(12);
        System.out.println("Точка {2,8} после изменения стала = " + dot2);
        System.out.println("Ломанная - массив точек после изменения: " + polyLine);
        System.out.println("Ломанная - массив линий после изменения: " + Arrays.toString(polyLine.getLines()));

    }

}

class PolyLine implements Measurable {
    protected Dot[] polyLine;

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

        for (int i = 0; i < this.polyLine.length-1; i++) { // По аналогии с методом getLines нужно ориентироваться
                                                            // на кол-во линий в ломаной, а не на кол-во точек
            int dx = this.polyLine[i].getX() - this.polyLine[i + 1].getX();
            int dy = this.polyLine[i].getY() - this.polyLine[i + 1].getY();
            double lenLine = Math.sqrt(dx * dx + dy * dy);
            lenPolyLine = lenPolyLine + lenLine;
        }
        return lenPolyLine;
    }
}
