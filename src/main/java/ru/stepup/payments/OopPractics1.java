package ru.stepup.payments;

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


//    Пример задания 4.1
//    Создайте класс Имя, которое описывается:
//          Личное имя: строка; Фамилия: строка
//      При создании требует либо только имя, либо и имя и фамилию
//      Может возвращать текстовое представление вида “Имя Фамилия”, причем
//      если один из параметров не задан – он не выводится
//
//    Далее необходимо создать два объекта:
//      Иван Петров
//      Вася
//    Выведите на экран текстовое представление этих объектов.
class Name {
    String name, surName;

    public Name(String name, String surName) {
        this.name = name;
        this.surName = surName;
    }

    public Name(String name) {
        this(name, null);
    }

    @Override
    public String toString() {
        return name + " " + surName;
    }
}
