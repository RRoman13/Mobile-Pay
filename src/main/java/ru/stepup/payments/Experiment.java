package ru.stepup.payments;

import java.util.Arrays;

public class Experiment {

    public static void main(String[] args) {

// В основной программе:
        Passport myPassport = new Passport("Иван");
        System.out.println(myPassport.name); // Выведет null
    }

}


class Passport {
    String name; // Поле (графа в паспорте)

    public Passport(String name) { // Аргумент (данные, которые принес человек)
        name = name; // Вы взяли данные человека и... просто проговорили их вслух,
        // не записав в бумажный паспорт.
    }
}


