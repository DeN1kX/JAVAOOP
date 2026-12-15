package ru.demin.animals;

import java.util.Random;

public class Parrot extends Bird {
    private final String txt;

    Parrot(String txt){
        if(txt == null || txt.isEmpty()){
            throw new NullPointerException();
        }
        this.txt = txt;
    }

    @Override
    public void sing() {
        Random rnd = new Random();
        int x = rnd.nextInt(txt.length()) + 1;
        System.out.println(txt.substring(0,x));
    }
}
