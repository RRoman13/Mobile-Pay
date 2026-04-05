package ru.stepup.learning.names;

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
public class Name {
    String name;
    public String surName;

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
