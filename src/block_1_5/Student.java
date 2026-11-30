package block_1_5;

import java.util.Arrays;

public class Student {
    String name;
    int[] grades;

    Student(String name){
        this.name = name;
    }
    Student(String name, int...grades){
        this.name = name;
        this.grades = grades;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", grades=" + Arrays.toString(grades) +
                '}';
    }


    public double averageGrade(){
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
}
