package ru.demin.animals;

public class Cat implements Meowing {
    String name;


    Cat(String name){
        this.name = name;
    }

    @Override
    public String toString() {
        return "Cat{" +
                "name='" + name + '\'' +
                '}';
    }

    public void Meow1(){
        System.out.println(name + " МЯУ");
    }

    @Override
    public void meow() {
        System.out.println(name + " МЯУ");
    }

    public void Meow(int n){
        System.out.print(name);
        for(int i = 0; i < n; i++ ){
            System.out.print(" Мяу");
        }
        System.out.println("!");
    }

}
