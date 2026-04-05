package ru.stepup.payments;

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

class ClosedPolyLine extends PolyLine implements Measurable {

    public ClosedPolyLine(Dot[] polyLine) {
        super(polyLine);
        ensureClosed();
    }

    private Dot getFirstDot() {
        return this.polyLine[0];
    }

    private Dot getLastDot() {
        return this.polyLine[this.polyLine.length - 1];
    }


    // Метод, который проверяет, что если точек меньше 2, то замкнуть невозможно,
    // а также, что координаты ломанной заранее не являются замкнутыми
    // и этот метод замыкает линию
    private void ensureClosed() {
        //проверяет, что точек меньше 2
        if (this.polyLine.length <= 2) {
            throw new IllegalArgumentException("Points must be 2 and more");
        }
        //проверяет, что координаты первой и последней точек разные и
        // в таком случае добавляет в конец массива координаты первой точки
        if (!areDotsEqual(getFirstDot(), getLastDot())) {
            // Новый массив собирается из скопированного исходного, но на 1 элемент длинее
            Dot[] ClosedPolyLine = Arrays.copyOf(this.polyLine, this.polyLine.length + 1);
            // Присваиваем последнему элементу нового массива координаты первой точки исх. массива
            ClosedPolyLine[this.polyLine.length] = new Dot(getFirstDot().getX(), getFirstDot().getY());
            // Перезаписываем исх. массив новым
            this.polyLine = ClosedPolyLine;
        }
    }

    private boolean areDotsEqual(Dot firstDot, Dot lastDot) {
        return getFirstDot().getX() == getLastDot().getX() && getFirstDot().getY() == getLastDot().getY();
    }

    public double getLength() {
        return super.getLength();
    }

    @Override
    public String toString() {
        return "Линия замкнутая" + Arrays.toString(polyLine);
    }

}


