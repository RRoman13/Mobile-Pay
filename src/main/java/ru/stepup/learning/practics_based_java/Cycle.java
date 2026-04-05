package ru.stepup.learning.practics_based_java;

public class Cycle {
    public static void main(String[] args) {
        int x = 4;
        int y = 2;

//        System.out.println("Задание 1 - Числа подряд: " + listNums(x));
//        System.out.println("Задание 2 - Числа наоборот: " + reverseListNums(x));
//        System.out.println("Задание 3 - Четные числа: " + chet(x));
//        System.out.println("Задание 4 - Степень числа: " + x + " в степени " + y + " = " + pow(x, y));
//        System.out.println("Задание 5 - Длина числа: " + numLen(x));
//        System.out.println("Задание 6 - Знаки одинаковы в числе переменной x? - " + equalNum(x));
//        square(x);
//        leftTriangle(x);
//        rightTriangle(x);
        guessGame2(); //Вызов доработанного в 10 задании метода
    }

    // Задание 1 - Числа подряд:
    // Необходимо реализовать метод таким образом, чтобы он возвращал строку,
    // в которой будут записаны все числа от 0 до x (включительно).
    // x может принимать значения от 0 и выше.
    public static String listNums(int x) {
        String symbol = "";
        for (int i = 0; i <= x; i++) {
            symbol += i + ",";
        }
        return symbol;
    }

    // Задание 2 - Числа наоборот:
    // Необходимо реализовать метод таким образом, чтобы он возвращал строку,
    // в которой будут записаны все числа от x до 0 (включительно).
    // x может принимать значения от 0 и выше.
    public static String reverseListNums(int x) {
        String symbol = "";
        for (int i = x; i >= 0; i--) {
            symbol += i + ",";
        }
        return symbol;
    }

    // Задание 3 - Четные числа:
    // Необходимо реализовать метод таким образом, чтобы он возвращал строку, в которой будут записаны
    // все четные числа от 0 до x (включительно).
    // Подсказа для обеспечения качества кода: инструкцию if использовать не следует.
    public static String chet(int x) {
        String symbol = "";
        for (int i = 0; i <= x; i += 2) {
            symbol += i + ",";
        }
        return symbol;
    }

    // Задание 4 - Степень числа: Необходимо реализовать метод таким образом,
    // чтобы он возвращал результат возведения x в степень y.
    //Подсказка:
    //для получения степени необходимо умножить единицу на число x, и сделать это y раз, т.е.
    //два в третьей степени это 1*2*2*2
    public static int pow(int x, int y) {
        int deg = 1;
        for (int i = 1; i <= y; i++) {
            deg = deg * x;
        }
        return deg;
    }

    // Задание 5 - Длина числа:
    // Необходимо реализовать метод таким образом, чтобы он возвращал количество знаков в числе x.
    // x может принимать значения от 0 и выше
    // Подсказка: int у=123/10; // у будет иметь значение 12
    public static int numLen(long x) {
        if (x < 10) {
            return 1; // просто возвращаем 1 - т.к. если число < 10, то оно состоит из 1 цифры
        } else {
            int len = 0; // Начало счетчика цифр в числе
            while (x >= 1) {
                x = x / 10; // Переприсваиваем в каждой итерации х и делим его на 10, чтоб откинуть последнюю цифру
                // до тех пор, пока х не станет меньше 1
                len++;      // На каждой итерации прибавляем на 1 счетчик цифр в числе
            }
            return len;
        }
    }

    // Задание 6 - Одинаковость:
    // Необходимо реализовать метод таким образом, чтобы он возвращал true,
    // если все знаки числа одинаковы, и false в ином случае.
    //Подсказки:
    //int x=123%10; // х будет иметь значение 3
    //int у=123/10; у будет иметь значение 12
    public static boolean equalNum(int x) {
        x = Math.abs(x); // На тот случай, если x отрицательный, то мы его берем по модулю
        if (x >= 0 && x < 10) { // Все число, состоящие из 1 знака считаются числами с одинаковыми знаками
            return true;
        }
        while (x >= 10) {
            int lastCymb = x % 10;            // Последняя цифра числа
            int preLastCymb = (x / 10) % 10; // Предпоследняя цифра числа
            if (lastCymb != preLastCymb) {
                return false;
            } else {
                x = x / 10;
            }
        }
        return true;
    }

    // Задание 7 - Квадрат:
    // Необходимо реализовать метод таким образом, чтобы он выводил на экран квадрат из символов ‘*’ размером х,
    // у которого х символов в ряд и х символов в высоту.
    //Подсказка:
    // метод System.out.print выводит без перехода на следующую строку,
    // System.out.println выводит с переходом.
    public static void square(int x) {
        x = Math.abs(x);
        for (int i = 1; i <= x; i++) {
            for (int j = 1; j <= x; j++) {
                System.out.print("*");
            }
            System.out.println(); // Просто переход на след строку
        }
    }

    //Задание 8 - Левый треугольник:
    // Необходимо реализовать метод таким образом, чтобы он выводил на экран треугольник из символов ‘*’
    // у которого х символов в высоту, а количество символов в ряду совпадает с номером строки.
    // Пример 2:
    //x=4 - результат:
    //*
    //**
    //***
    //****
    public static void leftTriangle(int x) {
        x = Math.abs(x);
        for (int i = 1; i <= x; i++) {
            for (int j = 1; j <= i; j++) { // На первой итерации j уже = i и значит после j++ итерация вторая уже не идет
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // Задание 9 - Правый треугольник:
    // Необходимо реализовать метод таким образом, чтобы он выводил на экран треугольник из символов ‘*’
    // у которого х символов в высоту, а количество символов в ряду совпадает с номером строки,
    // при этом треугольник выровнен по правому краю.
    // Подсказка: перед символами ‘*’ следует выводить необходимое количество пробелов.
    // Пример x=4 - результат:
    //   *
    //  **
    // ***
    //****
    public static void rightTriangle(int x) {
        x = Math.abs(x);
        for (int i = 1; i <= x; i++) {
            for (int j = i; j < x; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= i; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // Задание 10 - Угадайка:
    // Данный метод считывает с консоли введенное пользователем число и выводит, угадал ли пользователь то,
    // что было загадано, или нет. Перепишите этот метод таким образом, чтобы он запускался до тех пор,
    // пока пользователь не угадает число.
    // После этого выведите на экран количество попыток, которое потребовалось пользователю, чтобы угадать число.
    //Ответом на задание является измененный метод.
    public static void guessGame() {
        int randomNum = 3;
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.println("What number am I thinking (0 to 9)? :");
        int x = sc.nextInt();
        if (x != randomNum) {
            System.out.println("No, try again");
        } else {
            System.out.println("Yes, it`s " + randomNum);
        }
    }

    public static void guessGame2() {
        int count = 1;
        int randomNum = 3;
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.println("What number am I thinking (0 to 9)? :");
        int x = sc.nextInt();
        while (x != randomNum) {
            System.out.println("No, try again");
            count++;
            x = sc.nextInt();
        }
            System.out.println("Yes, it`s " + randomNum);
            System.out.println("Угадал с " + count + " попытки");
    }

}

