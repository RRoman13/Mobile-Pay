package ru.stepup.payments;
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

    public static void main(String[] args) {
        Dot dot1 = new Dot(2,5);
        Dot dot2 = new Dot(3,6);
        Dot dot3 = new Dot(4,7);
        Dot [] lines = {dot1,dot2,dot3};
        Line line = new Line(dot1,dot2);
        PolyLine polyLine = new PolyLine(lines);
        ClosedPolyLine closedPolyLine = new ClosedPolyLine(lines);
        Measurable[] objects = {line,polyLine,closedPolyLine};


        System.out.print("line - ");
        printLength(line);
        System.out.print("polyLine - ");
        printLength(polyLine);
        System.out.print("closedPolyLine - ");
        printLength(closedPolyLine);
        System.out.print("massive objects - ");
        printLength(objects);

    }
}


interface Measurable{
    public double getLength();
}