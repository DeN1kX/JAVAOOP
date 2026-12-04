package block_1_6;

import java.lang.reflect.Array;
import java.util.Arrays;

public class Student {
    private String name;
    private int[] grades;

    Student(String name){
        this.name = name;
        this.grades = new int[0];
    }
    Student(String name, int...grades){
        for(int i = 0; i < grades.length; i++){
            if(grades[i] < 2 || grades[i] > 5){
                throw new IllegalArgumentException("Оценка должна быть от 2 до 5");
            }
        }
        this.name = name;
        this.grades = Arrays.copyOf(grades,grades.length);
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", grades=" + Arrays.toString(grades) +
                '}';
    }


    public double averageGrade(){
        if (grades == null) {
            grades = new int[0];
        }
        if(grades == null || grades.length == 0) return 0;
        int sum = 0;
        for(int i = 0; i < grades.length; i++) {
            sum += grades[i];
        }

        double average;
        return (double) sum / grades.length;
    }
    public boolean isExcellentStudent(){
        if(grades == null || grades.length == 0){
            return false;
        }for(int i = 0; i < grades.length; i++){
            if(grades[i] != 5) return false;
        }return true;
    }

    public void addGrades(int grade){

        if(grade < 2 || grade > 5){
            throw new IllegalArgumentException("Оценка должна быть от 2 до 5");
        }
        int[] newGrades = new int[grades.length + 1];
        for(int i = 0; i < grades.length; i++){
            newGrades[i] = grades[i];
        }
        newGrades[grades.length] = grade;
        this.grades = newGrades;
    }

    public int[] getGrades() {
        return Arrays.copyOf(grades, grades.length);
    }
}
