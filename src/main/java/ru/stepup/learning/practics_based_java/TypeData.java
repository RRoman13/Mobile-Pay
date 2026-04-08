package ru.stepup.learning.practics_based_java;

public class TypeData {
    public static int myVar = sum(5, 9); // Поле myVar

    // запись метода sum - его можно вызывать сколько угодно раз в коде
    public static int sum(int x, int y) {
        int res = x + y;
        return res;
    }

    public static int difference() {
        int diff = myVar - 10; // ссылка на поле myVar
        return diff;
    }
}
