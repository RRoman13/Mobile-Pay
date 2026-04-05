package ru.stepup.learning.practics_oop;

import ru.stepup.learning.names.Student;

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
public class IncapsulTask3 {
    public static void main(String[] args) {
        Student st1 = new Student("Иван", new int[]{5, 2, 4});
        st1.setGrades(2);
        st1.setGrades(new int[]{2, 5, 3});

        System.out.println(st1);
        System.out.println(Arrays.toString(st1.getGrades()));
    }
}
