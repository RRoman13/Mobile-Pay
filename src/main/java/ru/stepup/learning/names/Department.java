package ru.stepup.learning.names;

public class Department {
    private Employee nameBoss;
    private String department;

    public Department(String department) {
        this.department = department;
        this.nameBoss = null;
    }

    public Employee getNameBoss() {
        return nameBoss;
    }

    public String getDepartment() {
        return department;
    }

    public void setNameBoss(Employee nameBoss) {
        if (nameBoss == null) {
            return;
        } else {
            this.nameBoss = nameBoss;
        }
    }

    @Override
    public String toString() {
        return "Department{" +
                nameBoss + " начальник отдела " + '\'' +
                department + '\'' +
                '}';
    }
}
