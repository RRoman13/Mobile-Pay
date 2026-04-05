package ru.stepup.learning.lections;

class A {
    A(int i) {
        this(); //this();, то вы говорите Java: «Используй конструктор A()
        System.out.println("initiating " + i);
    }

    A() {
        System.out.println("initiating A");
    }
}

class B extends A {
    B(int i) {
        super(i); //Если вы пишете super(i);, то вы говорите Java: «Используй конструктор A(int i)».
                    // Если же будет super();, вы скажете: «Используй конструктор A()».
    }

    B() {
        System.out.println("initiating B");
    }
}
