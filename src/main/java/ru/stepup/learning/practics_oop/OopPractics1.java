package ru.stepup.learning.practics_oop;

import ru.stepup.learning.names.Name;

public class OopPractics1 {

    public static void main(String[] args) {

        //Пример задания 4.1
        Name obj1 = new Name("Вася");
        Name obj2 = new Name("Иван", "Петров");
        System.out.println(obj1);
        System.out.println(obj2);

        // Пример задания 4.2
        changeName(obj1);
        System.out.println(obj1);

    }

    // Пример задания 4.2 - фамилию.
    // Разработайте метод, который принимает Имя из задачи 4.1., и если у него не задана
    //фамилия, то выставляет её в значение “Иванов”.
    public static void changeName(Name obj) {
        if (obj.surName == null) {
            obj.surName = "Иванов";
        }
    }
}


