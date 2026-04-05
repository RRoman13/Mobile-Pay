package ru.stepup.learning.practics_based_java;


import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Random;

public class Massiv {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        int[] ins = {11, 22, 33, 44};
        int[] arr1 = {10, 20, 30, 40, 50};
        int[] arr2 = {60, 70, 80, 90, 100};
        int x = 111;
        int pos = 3;

        System.out.println("Задание 2 - индекс последнего вхождения x в массив arr = " + findLast(arr, x));
        System.out.println("Задание 3 - Максимальное значение = " + maxAbs(arr));
        System.out.println("Задание 4 - Кол-во положит. элементов массива = " + countPositive(arr));
        System.out.println("Задание 5 - Массив палиндром? - " + palindrom(arr));
        System.out.println();

        System.out.println("Задание 6 - исх. массив до метода: " + Arrays.toString(arr));
        System.out.print("Задание 6 - Вызов метода реверса: ");
        reverse(arr)        ;
        System.out.println("Задание 6 - исх. массив после метода: " + Arrays.toString(arr));
        System.out.println();

        System.out.print("Задание 7 - Возвратный реверс: " + Arrays.toString(reverseBack(arr)));
        System.out.println();
        System.out.println("Задание 8 - Объединение: " + Arrays.toString(concat(arr1, arr2)));
        System.out.println("Задание 9 - Все вхождения: " + Arrays.toString(findAll(arr, x)));
        System.out.println("Задание 10 - Удалить негатив: " + Arrays.toString(deleteNegative(arr)));
        System.out.println("Задание 11 - Добавление в массив: " + Arrays.toString(add(arr, x, pos)));
        System.out.println("Задание 12 - Добавление массива в массив: " + Arrays.toString(add(arr, ins, pos)));
    }

    // Задание 1 - Поиск первого значения:
    // Необходимо реализовать метод таким образом, чтобы он возвращал индекс первого вхождения числа x в
    // массив arr. Если число не входит в массив – возвращается -1.
    public static int findFirst(int[] arr, int x) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                return i;
            }
        }
        return -1;
    }

    // Задание 2 - Поиск последнего значения:
    // Необходимо реализовать метод таким образом, чтобы он возвращал индекс последнего вхождения числа x в
    //массив arr. Если число не входит в массив – возвращается -1.
    public static int findLast(int[] arr, int x) {
        for (int i = arr.length - 1; i >= 0; i--) {
            if (arr[i] == x) {
                return i;
            }
        }
        return -1;
    }

    // Задание 3 - Поиск максимального:
    // Необходимо реализовать метод таким образом,
    // чтобы он возвращал наибольшее по модулю (то есть без учета знака) значение массива arr.
    public static int maxAbs(int[] arr) {
        int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (Math.abs(arr[i]) >= Math.abs(max)) {
                max = arr[i];
            }
        }
        return max;
    }

    //Задание 4 - Подсчет позитива:
    // Необходимо реализовать метод таким образом, чтобы
    //он возвращал количество положительных элементов массива arr.
    public static int countPositive(int[] arr) {
        int countPositive = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                countPositive++;
            }
        }
        return countPositive;
    }

    // Задание 5 - Палиндром:
    // Необходимо реализовать метод таким образом, чтобы
    //он возвращал true, если массив arr является палиндромом,
    // то есть справа-налево и наоборот читается одинаково

    public static boolean palindrom(int[] arr) {
        boolean pal = false;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == arr[arr.length - 1 - i]) {
                pal = true;
            } else {
                return false;
            }
        }
        return pal;
    }

    // Задание 6 - Реверс:
    // Необходимо реализовать метод таким образом, чтобы он изменял массив arr.
    // После проведенных изменений массив должен быть записан задом-наперед
    public static void reverse(int[] arr) {
        for (int i = 0; i < arr.length/2; i++) {
            int auxil = arr[i];                 // Вспомогат. переменная для сохранения первого элемента итерации
            arr[i] = arr[arr.length - 1 - i];   // Присваивааем 1-му эл-ту значение последнего
            arr[arr.length - 1 - i] = auxil;    // Присваиваем последнему эл-ту значение вспом. переменной = 1-му эл-ту
        }
        System.out.println(Arrays.toString(arr));
    }

    //Задание 7 - Возвратный реверс:
    // Необходимо реализовать метод таким образом, чтобы
    //он возвращал новый массив, в котором значения массива arr записаны задом наперед.
    public static int[] reverseBack(int[] arr) {
        int[] arrRevBack = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            arrRevBack[i] = arr[arr.length - 1 - i];
        }
        return arrRevBack;
    }

    // Задание 8 - Объединение:
    // Необходимо реализовать метод таким образом, чтобы
    // он возвращал новый массив, в котором сначала идут элементы первого массива (arr1), а затем второго (arr2).
    public static int[] concat(int[] arr1, int[] arr2) {
        int[] arrRes = new int[arr1.length + arr2.length];
        for (int i = 0; i < arr1.length + arr2.length; i++) { // Цикл массива arrRes, с кол-вом элементов из arr1+arr2
            if (i < arr1.length) {  // Заполнение первой половины массива arrRes
                arrRes[i] = arr1[i];
            } else {                   // Заполнение второй половины массива arrRes
                arrRes[i] = arr2[i - arr1.length]; // Элементы 2-го массива идут с 0 (поэтому надо вычесть первый)
            }
        }
        return arrRes;
    }

    // Задание 9 - Все вхождения: Необходимо реализовать метод таким образом, чтобы
    //он возвращал новый массив, в котором записаны индексы всех вхождений числа x в массив arr.
    // Пример: arr=[1,2,3,8,2,2,9]  x=2
    // результат: [1,4,5]
    public static int[] findAll(int[] arr, int x) {
        int countX = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                countX++; // Выясняем кол-во элементов итогового массива - ArrX
            }
        }
        int[] arrX = new int[countX]; //Инициализируем итоговый массив и теперь известным кол-вом элементов
        int indexArrX = 0; // Начинаем с 0-го элемента результирующего массива
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                arrX[indexArrX] = i; // Если условие верно, то в результирующий массив записываем индекс исходного
                indexArrX++;
            }
        }
        return arrX;
    }

    // Задание 10 - Удалить негатив:
    // Необходимо реализовать метод таким образом, чтобы
    // он возвращал новый массив, в котором записаны все элементы массива arr кроме отрицательных.
    public static int[] deleteNegative(int[] arr) {
        int countNegative = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0) {
                countNegative++;
            }
        }
        int[] arrNoNegative = new int[arr.length - countNegative];
        int NoNegativeIndex = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] >= 0) {
                arrNoNegative[NoNegativeIndex] = arr[i];
                NoNegativeIndex++;
            }
        }
        return arrNoNegative;
    }

    // Задание 11 - Добавление в массив: Необходимо реализовать метод таким образом, чтобы
    // он возвращал новый массив, который будет содержать все элементы массива arr,
    // однако в позицию pos будет вставлено значение x.
    // Пример: arr=[1,2,3,4,5];
    //x=9; pos=3
    //результат: [1,2,3,9,4,5] - 9 встало в элементы с индексом = pos = 3
    public static int[] add(int[] arr, int x, int pos) {
        int lenRes = arr.length + 1;
        if (pos > arr.length || pos < 0) { // обработка кейса когда pos выходит за пределы исходного массива
            return arr;
        }
        int[] ResMass = new int[lenRes];
        for (int i = 0; i < lenRes; i++) {
            if (i < pos) {
                ResMass[i] = arr[i];
            } else if (i == pos) {
                ResMass[i] = x;
            } else {
                ResMass[i] = arr[i - 1];
            }
        }
        return ResMass;
    }

    // Задание 12 - Добавление массива в массив:
    // Необходимо реализовать метод таким образом, чтобы
    // он возвращал новый массив, который будет содержать все элементы массива arr,
    // однако в позицию pos будут вставлены значения массива ins.
    // 1 Пример: arr=[1,2,3,4,5]; ins=[7,8,9]; pos=3
    // результат: [1,2,3,7,8,9,4,5]
    // 2 Пример: arr=[1,2,3,4]; ins=[7,8,9,10,11,12]; pos=2
    // результат: [1,2,7,8,9,10,11,12,3,4]
    public static int[] add(int[] arr, int[] ins, int pos) {
        int lenResMass = arr.length + ins.length; // Определяем кол-во элементов результирующего массива
        int[] ResMass = new int[lenResMass];
        for (int i = 0; i < lenResMass; i++) {
            if (i < pos) {                           // интервал до pos
                ResMass[i] = arr[i];
            } else if (i >= pos && i < (pos + ins.length)) { // интервал от pos до конца массива ins
                ResMass[i] = ins[i - pos];
            } else if (i >= (pos + ins.length)) {     // интервал от конца массива ins до конца массива arr
                ResMass[i] = arr[i - ins.length];
            }
        }
        return ResMass;
    }

}
