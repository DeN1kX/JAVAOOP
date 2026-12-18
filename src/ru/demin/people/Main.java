package ru.demin.people;

import ru.demin.exceptions.InvalidGradeException;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();

        students.add(new Student("Алексей"));
        students.add(new Student("Иван"));
        students.add(new Student("Пётр"));

        System.out.println(addRandomGrades(students));

        for (Student student : students) {
            System.out.println(student);
        }
    }
    public static String addRandomGrades(List<Student> students) {
        Random random = new Random();
        List<Student> updatedStudents = new ArrayList<>();

        try {
            for (Student student : students) {
                int grade = random.nextInt(10) + 1;

                student.addGrades(grade);
                updatedStudents.add(student);
            }

            return "Оценки успешно добавлены всем студентам";

        } catch (InvalidGradeException e) {
            for (Student student : updatedStudents) {
                student.removeLastGrade();
            }

            return "Ошибка: " + e.getMessage();
        }
    }
}
