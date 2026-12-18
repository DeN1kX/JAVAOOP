package ru.demin.math;
import java.util.Objects;

public class Fractions extends Number implements Cloneable{
    private final int numerator;
    private final int denominator;

    public Fractions(int numerator, int denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("Знаменатель != 0");
        }
        if(denominator < 0){
            numerator = -numerator;
            denominator = -denominator;
        }
        this.numerator = numerator;
        this.denominator = denominator;
    }

    public Fractions sum(Fractions other){
        return new Fractions(numerator * other.denominator + other.numerator * denominator, denominator * other.denominator);
    }
    public Fractions sum(int numbers){
        return new Fractions(numerator + numbers * denominator, denominator);
    }
    public Fractions minus(Fractions other){
        return new Fractions(numerator * other.denominator - other.numerator * denominator, denominator * other.denominator);
    }
    public Fractions minus(int number){
        return new Fractions(numerator - number * denominator, denominator);
    }
    public Fractions mul(Fractions other){
        return new Fractions(numerator * other.numerator, denominator * other.denominator);
    }
    public Fractions mul(int number){
        return new Fractions(numerator * number, denominator);
    }
    public  Fractions div(Fractions other){
        if(other.numerator ==0){
            throw new IllegalArgumentException("Делить на 0 нельзя");
        }
        return new Fractions(numerator * other.denominator, denominator * other.numerator);
    }
    public Fractions div(int number){
        if(number ==0){
            throw new IllegalArgumentException("Делить на 0 нельзя");
        }
        return new Fractions(numerator, denominator * number);
    }

    public String toString(){
        return numerator + " / " + denominator;
    }


    @Override
    public int intValue() {
        return (int) numerator / denominator;
    }

    @Override
    public long longValue() {
        return (long) numerator / denominator;
    }

    @Override
    public float floatValue() {
        return (float) numerator / denominator;
    }

    @Override
    public double doubleValue() {
        return (double) numerator / denominator;
    }


    @Override
    public boolean equals(Object obj){
        if(this == obj) return true;
        if(obj == null || getClass()!= obj.getClass()) return false;

        Fractions other = (Fractions) obj;
        return numerator == other.numerator && denominator == other.denominator;
    }
    @Override
    public int hashCode(){
        return Objects.hash(numerator, denominator);
    }

    //5.2.1
    @Override
    public Fractions clone(){
        try {
            return (Fractions) super.clone();
        }catch (CloneNotSupportedException e){
            throw new AssertionError(e);
        }
    }
}
