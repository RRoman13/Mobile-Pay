package ru.stepup.learning.geometry;

import ru.stepup.learning.geometry.Dot;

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
