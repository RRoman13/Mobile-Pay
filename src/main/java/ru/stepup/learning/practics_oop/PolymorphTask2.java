package ru.stepup.learning.practics_oop;

import ru.stepup.learning.geometry.ClosedPolyLine;
import ru.stepup.learning.geometry.Dot;
import ru.stepup.learning.geometry.PolyLine;

import java.util.Arrays;

//Создайте такой подкласс класса PolyLine (также вместо него можно использовать Ломаную сделанную в более ранних задачах),
//который будет представлять собой замкнутую ломанную линию (ClosedPolyLine), то есть последовательность точек,
// начинающихся и заканчивающихся на одной и той же точке (см. рисунок 1).
// Данная сущность во всех отношениях совпадает с обычной Ломаной, кроме расчета длины (она, очевидно, длиннее).
// Учтите, что не следует просто копировать код метода length из PolyLine, вместо этого следует переиспользовать его.
public class PolymorphTask2 {
    public static void main(String[] args) {
        Dot[] polyline = {new Dot(1, 2), new Dot(5, 3), new Dot(6, 7)};
        PolyLine polyLineNoClose = new PolyLine(polyline);
        ClosedPolyLine closedPolyLine = new ClosedPolyLine(polyline);

        System.out.println("PolyLine");
        System.out.println(polyLineNoClose);
        System.out.println("ClosedPolyLine");
        System.out.println(closedPolyLine);

        System.out.println("Длина PolyLine");
        System.out.println(polyLineNoClose.getLength());
        System.out.println("Длина closedPolyLine");
        System.out.println(closedPolyLine.getLength());

        System.out.println("Линии PolyLine");
        System.out.println(Arrays.toString(polyLineNoClose.getLines()));
        System.out.println("Линии closedPolyLine");
        System.out.println(Arrays.toString(closedPolyLine.getLines()));


    }
}


