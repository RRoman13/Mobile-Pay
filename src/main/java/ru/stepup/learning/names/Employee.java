package ru.stepup.learning.names;

public class Employee {
    private String nameEmployee;
    private Department department;

    public Employee(String nameEmployee, Department department) {
        this.nameEmployee = nameEmployee;
        this.department = department;
    }


    @Override
    public String toString() {
        if (this.nameEmployee.equals(department.getNameBoss())) {
            return "Employee{" +
                    nameEmployee + " начальник отдела " + '\'' +
                    department.getDepartment() + '\'' +
                    '}';
        } else {
            return "Employee{" +
                    nameEmployee + " работает в отделе " + '\'' +
                    department.getDepartment() + '\'' +
                    ", начальник которого '" + department.getNameBoss() +
                    '}';
        }
    }
}
