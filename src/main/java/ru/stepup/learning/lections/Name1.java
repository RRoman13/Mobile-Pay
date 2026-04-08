package ru.stepup.learning.lections;

public class Name1 {
    String personalName ;
    String familyName;
    String patronomyc ;

    public Name1(String personalName, String familyName, String patronomyc) {
        // Конструктор для инициализации значений по-умолчанию
        if (personalName != null)
            this.personalName = personalName;
        if (familyName != null)
            this.familyName = familyName;
        if (patronomyc != null)
            this.patronomyc = patronomyc;
    }


    public static Name1 ofPersonalNameFamilyNamePatronomyc(String personalName, String familyName, String patronomyc){
        return new Name1(personalName,familyName,patronomyc);
        // Метод-инициализатор, т.к. он статический, то его можно вызвать у класса через точку
        // и он сам создаст и вернет объект - return new Name()
    }

    @Override
    public String toString(){ // Приведение к строке для удобства вывода объектов
        return personalName +" "+ familyName +" "+ patronomyc;
    }
}
