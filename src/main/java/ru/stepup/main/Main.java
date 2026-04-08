package ru.stepup.main;

import ru.stepup.learning.geometry.*;
import ru.stepup.learning.lections.Name1;
import ru.stepup.learning.lections.Passport;
import ru.stepup.learning.mathematics.Fraction;
import ru.stepup.learning.names.Name;
import ru.stepup.learning.names.Student;

import java.util.Arrays;

//Импорт пакетов для блока 1
import static ru.stepup.learning.practics_based_java.TypeData.*;
import static ru.stepup.learning.practics_based_java.Сonditions.*;
import static ru.stepup.learning.practics_based_java.Cycle.*;
import static ru.stepup.learning.practics_based_java.ClassesAndMetods.*;
import static ru.stepup.learning.practics_based_java.Massiv.*;
import static ru.stepup.learning.practics_oop.OopPractics1.changeName;
import static ru.stepup.learning.practics_oop.PolymarphTask6.*;
import static ru.stepup.learning.practics_oop.PolymorphTask3.*;


public class Main {
    public static void main(String[] args) {

        // Блок 1 - Базовая Java
        System.out.println("Блок 1 - Базовая Java");

        // Переменные для заданий
        int x = 1154;
        int x1 = 3;
        int y = 60;
        int z = 2;
        int res = 5;
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        int[] ins = {11, 22, 33, 44};
        int[] arr1 = {10, 20, 30, 40, 50};
        int[] arr2 = {60, 70, 80, 90, 100};
        int pos = 3;

        //Справка - Методы строк
        String str = "hello world";
        char ch = str.charAt(0);//получить символ в указанной позиции
        boolean b1 = str.contains("lo");//есть ли такая последовательность
        boolean b2 = str.endsWith("ld");//заканчивается ли на такую строку
        boolean b3 = str.startsWith("He");//начинается ли на такую строку
        boolean b4 = str.equals("hello");//равно ли такой строке
        int indx = str.indexOf('w');//первое вхождение такой буквы/строки
        boolean b5 = str.isEmpty();//пустая ли строка
        int len = str.length();//сколько букв в строке
        String str2 = str.replace('o', 'a');//заменить одну букву\строку на другую
        String str3 = str.substring(1, 5);//получить подстроку от одного индекса до другого

        // Базовая Java - Практика 1 - Типы данных (TypeData)
        System.out.println("Базовая Java - Практика 1 - Типы данных (TypeData)");
        System.out.println(myVar);
        System.out.println(difference());
        System.out.println("--------------------------");
        System.out.println();

        // Базовая Java - Практика 2 - Условия (Conditions)
        System.out.println("Базовая Java - Практика 2 - Условия (Conditions)");
        System.out.println("Задание 1 - Модуль числа = " + abs(x));
        System.out.println("Задание 2 - Безопасное деление = " + safeDiv(x, y));
        System.out.println("Задание 3 - Максимум = " + max(x, y));
        System.out.println("Задание 4 - Строка сравнения: " + makeDecision(x, y));
        System.out.println("Задание 5 - Максимум = " + max3(x, y, z));
        System.out.println("Задание 6 - два любых числа можно сложить так, чтобы получить третье? - " + sum3(x, y, z));
        System.out.println("Задание 7 - Двойная сумма = " + sum2(x, y));
        System.out.println("Задание 8 - Тридцать пять = " + is35(x));
        System.out.println("Задание 9 - Волшебная шестерка = " + magic6(x, y));
        System.out.println("Задание 10 - Возраст = " + age(x));
        System.out.println("Задание 11 - День недели = " + day(x));
        System.out.println("Задание 12 - Вывод дней недели:");
        printDays("Суббота");
        System.out.println("--------------------------");
        System.out.println();

        //Базовая Java - Практика 3 - Циклы (Cycle)
        System.out.println("Базовая Java - Практика 3 - Циклы (Cycle)");
        System.out.println("Задание 1 - Числа подряд: " + listNums(x));
        System.out.println("Задание 2 - Числа наоборот: " + reverseListNums(x));
        System.out.println("Задание 3 - Четные числа: " + chet(x));
        System.out.println("Задание 4 - Степень числа: " + x + " в степени " + y + " = " + pow(x, y));
        System.out.println("Задание 5 - Длина числа: " + numLen(x));
        System.out.println("Задание 6 - Знаки одинаковы в числе переменной x? - " + equalNum(x));
        System.out.println("Задание 7 - Квадрат из *");
        square(x1);
        System.out.println();
        System.out.println("Задание 8 - Левый треугольник из *");
        leftTriangle(x1);
        System.out.println();
        System.out.println("Задание 9 - Правый треугольник из *");
        rightTriangle(x1);
        System.out.println();
        System.out.println("Задание 10 - Игра с угадыванием чисел");
        guessGame2(); //Вызов доработанного в 10 задании метода
        System.out.println("--------------------------");
        System.out.println();

        //Базовая Java - Практика 5 - Классы и методы
        System.out.println("Базовая Java - Практика 5 - Классы и методы");
        res = lastNumSum(res, 11); // Перезапись переменной для 10 задания
        res = lastNumSum(res, 123); // Перезапись переменной для 10 задания
        res = lastNumSum(res, 14); // Перезапись переменной для 10 задания
        res = lastNumSum(res, 1); // Перезапись переменной для 10 задания

        System.out.println("Задание 1: Дробная часть от числа = " + fraction(5.3));
        System.out.println("Задание 2: Сумма двух последних цифр числа = " + sumLastNums(4568));
        System.out.println("Задание 3: Символ " + symbol + " в число = " + charToNum(symbol));
        System.out.println("Задание 4: Число положительное - " + isPositive(-3));
        System.out.println("Задание 5: Число " + numb + " Двузначное? - " + is2Digits(numb));
        System.out.println("Задание 6: Буква " + symbol + " Большая? - " + isUpperCase(symbol));
        System.out.println("Задание 7: num в диапазоне между а и b? - " + isInRange(5, 1, 1));
        System.out.println("Задание 8: а или b делятся нацело? - " + isDivisor(3, 6));
        System.out.println("Задание 9: Все 3 числа равны? - " + isEqual(3, 3, 3));
        System.out.println("Задание 10: Многократный вызов lastNumSum = " + res);
        System.out.println("--------------------------");
        System.out.println();


        // Базовая Java - Практика 6 - Массивы (Massiv)
        System.out.println("Базовая Java - Практика 6 - Массивы (Massiv)");
        System.out.println("Задание 2 - индекс последнего вхождения x в массив arr = " + findLast(arr, x));
        System.out.println("Задание 3 - Максимальное значение = " + maxAbs(arr));
        System.out.println("Задание 4 - Кол-во положит. элементов массива = " + countPositive(arr));
        System.out.println("Задание 5 - Массив палиндром? - " + palindrom(arr));
        System.out.println();
        System.out.println("Задание 6 - исх. массив до метода: " + Arrays.toString(arr));
        System.out.print("Задание 6 - Вызов метода реверса: ");
        reverse(arr);
        System.out.println("Задание 6 - исх. массив после метода: " + Arrays.toString(arr));
        System.out.println();
        System.out.print("Задание 7 - Возвратный реверс: " + Arrays.toString(reverseBack(arr)));
        System.out.println();
        System.out.println("Задание 8 - Объединение: " + Arrays.toString(concat(arr1, arr2)));
        System.out.println("Задание 9 - Все вхождения: " + Arrays.toString(findAll(arr, x)));
        System.out.println("Задание 10 - Удалить негатив: " + Arrays.toString(deleteNegative(arr)));
        System.out.println("Задание 11 - Добавление в массив: " + Arrays.toString(add(arr, x, pos)));
        System.out.println("Задание 12 - Добавление массива в массив: " + Arrays.toString(add(arr, ins, pos)));
        System.out.println("===========================================");
        System.out.println();
        System.out.println();

        // Блок 2 - ООП
        System.out.println("Блок 2 - ООП - Объекты и классы");

        //ООП - Практика из лекций 1
        System.out.println("ООП - Практика из лекций 1");
        Passport myPassport = new Passport("Иван");
        System.out.println(myPassport.name); // Выведет null
        System.out.println("--------------------------");
        System.out.println();

        //ООП - Практика из лекций 2
        System.out.println("ООП - Практика из лекций 2");
        System.out.println(Name1.ofPersonalNameFamilyNamePatronomyc(
                "Ваня","Иванов", "Иванович"));

        // ООП-Объекты и классы - Задание 1 - Создайте класс Точка
        System.out.println("ООП-Объекты и классы - Задание 1 - Создайте класс Точка");

        // создать три объекта точки: {1;3} {1;3} {5;8}
        Dot dot1 = new Dot(1, 3);
        Dot dot2 = new Dot(1, 3);
        Dot dot3 = new Dot(5, 8);
        // Вывод на экран текстовое представление этих точек
        System.out.println("dot1: " + dot1);
        System.out.println("dot2: " + dot2);
        System.out.println("dot3: " + dot3);
        System.out.println("результат сравнения точек между собой:");
        System.out.print("dot1 == dot2 - ");
        System.out.println(dot1 == dot2);
        System.out.print("dot2 == dot3 - ");
        System.out.println(dot2 == dot3);
        System.out.print("dot3 == dot1 - ");
        System.out.println(dot3 == dot1);
        System.out.println("--------------------------");
        System.out.println();

        // ООП-Объекты и классы - Задание 2 - Создайте класс Линия
        System.out.println("ООП-Объекты и классы - Задание 2 - Создайте класс Линия");
        //Линия 1 начиналась в Точке {1;3} и кончалась в Точке {5;8}.
        Dot dot4 = new Dot(1, 3);
        Dot dot5 = new Dot(5, 8);
        Line line1 = new Line(dot4, dot5);
        //Линия 2 начиналась в Точке {10;11} и кончалась в Точке {15;19}
        Line line2 = new Line(10, 11, 15, 19);
        //Линия 3 начиналась в Точке конца Линии 1, а кончалась в Точке начала Линии 2
        Line line3 = new Line(line1.end, line2.begin);
        //Выведите текстовое представление Линии 3 на экран
        System.out.println("line3 до изменений: " + line3);
        //Измените координаты точек начала и конца Линии 3 таким образом, чтобы изменились все три объекта Линии
        dot5.setX(6);
        dot5.setY(9);
        line2.begin.setX(11);
        line2.begin.setY(12);
        //Выведите текстовое представление Линии 3 на экран после изменения её состояния
        System.out.println("Вывод линий ПОСЛЕ изменений");
        System.out.println("line3 после изменений: " + line3);
        //Рассчитайте суммарную длину всех трех линий и выведите её на экран
        System.out.print("Длина всех линий = ");
        System.out.println(line1.getLength() + line2.getLength() + line3.getLength());
        System.out.println("--------------------------");
        System.out.println();


        // ООП-Объекты и классы - Задание 3 - Создайте класс Ломанная
        System.out.println("ООП-Объекты и классы - Задание 3 - Создайте класс Ломанная");
        //Создать Ломаную, проходящую через точки {1;5}, {2;8}, {5;3}, {8,9}
        Dot dot6 = new Dot(1, 5);
        Dot dot7 = new Dot(2, 8);
        Dot dot8 = new Dot(5, 3);
        Dot dot9 = new Dot(8, 9);
        Dot[] line = {dot6, dot7, dot8, dot9};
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
        System.out.println("--------------------------");
        System.out.println();

        // ООП-Объекты и классы - Задание 4 - Создайте класс Имя и далее метод для фамилии
        System.out.println("ООП-Объекты и классы - Задание 4 - Создайте класс Имя и далее метод для фамилии");
        //Пример задания 4.1
        Name obj1 = new Name("Вася");
        Name obj2 = new Name("Иван", "Петров");
        System.out.println(obj1);
        System.out.println(obj2);
        // Пример задания 4.2 - метод для фамилии
        changeName(obj1);
        System.out.println(obj1);
        System.out.println("--------------------------");
        System.out.println();

        // ООП-Инкапсуляция - Задание 1 - Создайте класс Дробь (Fraction)
        System.out.println("ООП-Инкапсуляция - Задание 1 - Создайте класс Дробь (Fraction)");
        Fraction f1 = new Fraction(1, 3);
        Fraction f2 = new Fraction(5, 2);
        Fraction f3 = new Fraction(7, 8);
        System.out.println("f1 = " + f1);
        System.out.println("f2 = " + f2);
        System.out.println("f3 = " + f3);
        System.out.println("f1.sum(f2).sum(f3).minus(5) = " + f2.sum(f2).sum(f3).minus(5));
        System.out.println(f2.intValue());
        System.out.println(f2.doubleValue());
        System.out.println(f2.floatValue());
        System.out.println(f2.longValue());
        System.out.println(f2.shortValue());
        System.out.println("--------------------------");
        System.out.println();

        // ООП-Инкапсуляция - Задание 2 - Создайте класс Квадрат (Square).
        System.out.println("ООП-Инкапсуляция - Задание 2 - Создайте класс Квадрат (Square)");
        Square sq1 = new Square(new Dot(5,6),5);
        Dot dot10 = new Dot(8,-9);
        sq1.setSideLength(10);
        sq1.setLeftUpDot(dot10);
        System.out.println(sq1);
        System.out.println("--------------------------");
        System.out.println();

        // ООП-Инкапсуляция - Задание 3 - Создайте класс Студент (Student).
        System.out.println("ООП-Инкапсуляция - Задание 3 - Создайте класс Студент (Student).");
        Student st1 = new Student("Иван", new int[]{5, 2, 4});
        st1.setGrades(2);
        st1.setGrades(new int[]{2, 5, 3});
        System.out.println(st1);
        System.out.println(Arrays.toString(st1.getGrades()));
        System.out.println("--------------------------");
        System.out.println();

        // ООП-Полиморфизм - Задание 1 - Создайте такой подкласс (Point3D) класса Point.
        System.out.println("ООП-Полиморфизм - Задание 1 - Создайте такой подкласс (Point3D) класса Point.");
        Point dot11 = new Point(5, 4);
        Point dot11_2 = new Point3D(dot11, 12);
        Point3D dot12 = new Point3D(9, 7, 1);
        System.out.println(dot11);
        System.out.println(dot11_2);
        System.out.println(dot12);
        System.out.println("--------------------------");
        System.out.println();

        // ООП-Полиморфизм - Задание 2 - Создайте подкласс класса PolyLine - ломанную линию (ClosedPolyLine)
        System.out.println("ООП-Полиморфизм - Задание 2 - Создайте подкласс класса PolyLine - " +
                "ломанную линию (ClosedPolyLine)");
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
        System.out.println("--------------------------");
        System.out.println();

        // ООП-Полиморфизм - Задание 3 - Создайте интерфейс (Measurable) и метод для работы с объектами интерфейса
        System.out.println("ООП-Полиморфизм - Задание 3 - Создайте интерфейс (Measurable)" +
                "и метод для работы с объектами интерфейса");
        Dot dot13 = new Dot(2,5);
        Dot dot14 = new Dot(3,6);
        Dot dot15 = new Dot(4,7);
        Dot [] lines = {dot13,dot14,dot15};
        Line line4 = new Line(dot13,dot14);
        PolyLine polyLine2 = new PolyLine(lines);
        ClosedPolyLine closedPolyLine2 = new ClosedPolyLine(lines);
        Measurable[] objects = {line4,polyLine2,closedPolyLine2};
        System.out.print("line4 - ");
        printLength(line4);
        System.out.print("polyLine2 - ");
        printLength(polyLine);
        System.out.print("closedPolyLine2 - ");
        printLength(closedPolyLine);
        System.out.print("massive objects - ");
        printLength(objects);
        System.out.println("--------------------------");
        System.out.println();


        //ООП-Полиморфизм - Задание 4 - Приведите класс Fraction к Number и создайте метод суммирования дробей с числами
        System.out.println("ООП-Полиморфизм - Задание 4 - Приведите класс Fraction к Number" +
                "и создайте метод суммирования дробей с числами");
        Number[] nums1 = {2,new Fraction(3,5),2.3};
        Number[] nums2 = {3.6,new Fraction(49,12),3,new Fraction(3,2)};
        Number[] nums3 = {new Fraction(1,3),1};
        System.out.println("2 + 3/5 + 2.3 = " + sumAll(nums1));
        System.out.println("3.6 + 49/12 + 3 + 3/2 = " + sumAll(nums2));
        System.out.println("1/3 + 1 = " + sumAll(nums3));
        System.out.println("--------------------------");
        System.out.println();

    }
}
