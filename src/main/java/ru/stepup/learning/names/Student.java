package ru.stepup.learning.names;

import java.util.Arrays;

//Создайте класс Студент (Student), который описывается:
//Имя (name): строка
//Оценки (grades): массив целых чисел
//При создании обязательно указать имя, и опционально набор оценок
//Может возвращать текстовое представление вида “Имя: [оценка1, оценка2,…,оценкаN]” (toString)
//Оценки можно добавлять в любой момент, но нельзя удалять
//Все оценки должны быть в диапазоне от 2 до 5
//Весь набор оценок можно получить в любой момент
//Задача
//считается решенной корректно, если выполняются требования инкапсуляции.

public class Student {

    //Класс Студент (Student) описывается:

    private String name; //Имя (name): строка
    private int[] grades; //Оценки (grades): массив целых чисел


    //При создании обязательно указать имя
    public Student(String name) {
        this.name = name;
        this.grades = new int[0];
    }
    //При создании опционально можно указать набор оценок
    public Student(String name, int[] grades) {
        this.name = name;
        if (grades == null) {
            this.grades = new int[0];
        } else {
            checkGrades(grades);
            this.grades = Arrays.copyOf(grades, grades.length); // создает новый массив, копируя элементы из старого
                                                                // - защитное копирование для инкапсуляции
        }
    }

    //Все оценки должны быть в диапазоне от 2 до 5
    public void checkGrades(int[] grades) {
        for (int i = 0; i < grades.length; i++) {
            if (grades[i] < 2 || grades[i] > 5) {
                throw new IllegalArgumentException("grades must be between 2 and 5");
            }
        }
    }

    //Оценки можно добавлять в любой момент, но нельзя удалять
    public void setGrades(int grade) { // Можно добавить одну оценку
        this.grades = Arrays.copyOf(grades, grades.length + 1);
        this.grades[grades.length - 1] = grade;
        checkGrades(grades);
    }
    public void setGrades(int[] addGrades) { // Можно добавить несколько оценок массивом
        int[] resGrades = Arrays.copyOf(grades, grades.length + addGrades.length);
        for (int i = 0; i < resGrades.length; i++) {
            if (i < grades.length) {
                resGrades[i] = grades[i];
            } else {
                resGrades[i] = addGrades[i - grades.length];
            }
        }
        this.grades = Arrays.copyOf(resGrades,resGrades.length);
        checkGrades(grades);
    }

    //Весь набор оценок можно получить в любой момент
    public int[] getGrades() {
        return Arrays.copyOf(grades, grades.length);
    }

    //Может возвращать текстовое представление вида “Имя: [оценка1, оценка2,…,оценкаN]” (toString)
    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", grades=" + Arrays.toString(grades) +
                '}';
    }
}
