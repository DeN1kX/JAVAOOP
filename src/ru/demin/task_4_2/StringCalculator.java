package ru.demin.task_4_2;

import java.util.ArrayList;
import java.util.List;

public class StringCalculator {
    public static double divide(List<String> string){
        List<Double> number = new ArrayList<>();

        for(String str : string){
            try {
                number.add(Double.parseDouble(str));
            }catch (NumberFormatException e){

            }
        }
        if(number.isEmpty()){
            throw new IllegalArgumentException("Нет чисел");
        }
        double result = number.get(0);
        for(int i = 1; i < number.size(); i++){
            result /= number.get(i);
        }
        return result;
    }
}
