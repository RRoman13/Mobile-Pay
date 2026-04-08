package ru.stepup.learning.practics_oop;

import ru.stepup.learning.names.Name;

public class OopPractics1 {

    // Пример задания 4.2 - фамилию.
    // Разработайте метод, который принимает Имя из задачи 4.1., и если у него не задана
    //фамилия, то выставляет её в значение “Иванов”.
    public static void changeName(Name obj) {
        if (obj.surName == null) {
            obj.surName = "Иванов";
        }
    }
}


