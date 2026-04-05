package ru.stepup.learning.mathematics;

public class Fraction extends Number {
    //Числитель
    private final int numerator;
    //Знаменатель
    private final int denominator;

    //Конструктор для нач значений +запрет на ввод знаменателя <= 0
    public Fraction(int numerator, int denominator) {//Дробь может быть создана с указанием числителя и знаменателя
        if (denominator <= 0) {
            throw new IllegalArgumentException("denominator must be > 0");
        }
        this.numerator = numerator;
        this.denominator = denominator;
    }

    //Может выполнять операции сложения c целым числом
    public Fraction sum(int number) {
        int newNumerator = this.numerator + this.denominator * (number - 1);
        return new Fraction(newNumerator, this.denominator);
    }

    //Может выполнять операции сложения с другой Дробью.
    public Fraction sum(Fraction f) {
        int newNumerator = this.numerator * f.denominator + f.numerator * this.denominator;
        int newDenumerator = this.denominator * f.denominator;
        return new Fraction(newNumerator,newDenumerator);
    }

    //Может выполнять операции вычитания с целым числом.
    public Fraction minus(int number) {
        int newNumerator = this.numerator - this.denominator * (number - 1);
        return new Fraction(newNumerator, this.denominator);
    }

    //Может выполнять операции вычитания с другой Дробью
    public Fraction minus(Fraction f) {
        int newNumerator = this.numerator * f.denominator - f.numerator * this.denominator;
        int newDenumerator = this.denominator * f.denominator;
        return new Fraction(newNumerator,newDenumerator);
    }

    //Может вернуть строковое представление вида “числитель/знаменатель” (toString)
    @Override
    public String toString() {
        return "числитель/знаменатель = " + this.numerator + "/" + this.denominator;
    }

    @Override
    public int intValue() {
        return this.numerator/this.denominator;
    }

    @Override
    public long longValue() {
        return this.numerator/this.denominator;
    }

    @Override
    public float floatValue() {
        return (float) this.numerator /this.denominator;
    }

    @Override
    public double doubleValue() {
        return (double) this.numerator /this.denominator;
    }
}
