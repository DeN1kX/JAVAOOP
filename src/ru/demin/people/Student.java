package ru.demin.people;

import ru.demin.exceptions.InvalidGradeException;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

public class Student {
    private String name;
    private int[] grades;
    private GradeRule rule;

    Student(String name){
        this.name = name;
        this.grades = new int[0];
        this.rule = null;
    }
    Student(String name, GradeRule rule){
        this.name = name;
        this.grades = new int[0];
        this.rule = rule;
    }
    Student(String name, GradeRule rule, int...grades){
        this.name = name;
        this.rule = rule;
        this.grades = new int[0];
        for(int grade : grades){
            addGrades(grade);
        }
    }
    public Student(String name, int... grades) {
        this.name = name;
        this.rule = null; // Правило не задано
        this.grades = new int[0];
        for (int grade : grades) {
            addGrades(grade);
        }
    }
    private boolean isValid(int grade) {
        return rule == null || rule.isValid(grade);
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", grades=" + Arrays.toString(grades) +
                '}';
    }


    public double averageGrade() {
        if (grades == null || grades.length == 0) return 0;
        int sum = 0;
        for (int grade : grades) {
            sum += grade;
        }
        return (double) sum / grades.length;
    }
    public boolean isExcellentStudent() {
        if (grades == null || grades.length == 0) return false;
        for (int grade : grades) {
            if (grade != 5) return false;
        }
        return true;
    }

    public void addGrades(int grade) {
        if (!isValid(grade)) {
            throw new InvalidGradeException("Недопустимая оценка " + grade + " для студента " + name);
        }
        int[] newGrades = new int[grades.length + 1];
        for (int i = 0; i < grades.length; i++) {
            newGrades[i] = grades[i];
        }
        newGrades[grades.length] = grade;
        this.grades = newGrades;
    }

    public int[] getGrades() {
        return Arrays.copyOf(grades, grades.length);
    }



    void removeLastGrade(){
        if(grades.length == 0) return;
        grades = Arrays.copyOf(grades,grades.length - 1);
    }


    //5.1.6
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Student other = (Student) obj;

        return Objects.equals(name, other.name) &&
                Double.compare(averageGrade(), other.averageGrade()) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, averageGrade());
    }
}
